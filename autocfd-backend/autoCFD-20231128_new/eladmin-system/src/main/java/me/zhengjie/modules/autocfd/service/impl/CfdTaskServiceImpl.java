/*
*  Copyright 2019-2020 Zheng Jie
*
*  Licensed under the Apache License, Version 2.0 (the "License");
*  you may not use this file except in compliance with the License.
*  You may obtain a copy of the License at
*
*  http://www.apache.org/licenses/LICENSE-2.0
*
*  Unless required by applicable law or agreed to in writing, software
*  distributed under the License is distributed on an "AS IS" BASIS,
*  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
*  See the License for the specific language governing permissions and
*  limitations under the License.
*/
package me.zhengjie.modules.autocfd.service.impl;

import lombok.extern.slf4j.Slf4j;
import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.modules.autocfd.domain.CfdTask;
import me.zhengjie.modules.autocfd.domain.CfdTaskImage;
import me.zhengjie.modules.autocfd.domain.CfdTaskQueue;
import me.zhengjie.modules.autocfd.repository.CfdResourceRepository;
import me.zhengjie.modules.autocfd.repository.CfdTaskImageRepository;
import me.zhengjie.modules.autocfd.repository.CfdTaskQueueRepository;
import me.zhengjie.modules.autocfd.service.vo.CfdTaskVo;
import me.zhengjie.modules.autocfd.utils.CfdApiUtils;
import me.zhengjie.utils.*;
import lombok.RequiredArgsConstructor;
import me.zhengjie.modules.autocfd.repository.CfdTaskRepository;
import me.zhengjie.modules.autocfd.service.CfdTaskService;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskDto;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskQueryCriteria;
import me.zhengjie.modules.autocfd.service.mapstruct.CfdTaskMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.sql.Timestamp;
import java.util.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.locks.ReentrantLock;

/**
* @website https://eladmin.vip
* @description 服务实现
* @author dyj
* @date 2023-06-15
**/
@Service
@RequiredArgsConstructor
@Slf4j
public class CfdTaskServiceImpl implements CfdTaskService {

    private final CfdTaskRepository cfdTaskRepository;
    private final CfdTaskMapper cfdTaskMapper;

    private final CfdResourceRepository cfdResourceRepository;
    private final CfdTaskQueueRepository cfdTaskQueueRepository;
    private final CfdTaskImageRepository cfdTaskImageRepository;



    private final CfdApiUtils cfdApiUtils;
    private final ReentrantLock freeResourceLock = new ReentrantLock();

    @Override
    public Map<String,Object>  queryAll(CfdTaskQueryCriteria criteria, Pageable pageable){
        criteria.setCreateBy(SecurityUtils.getCurrentUsername());
        Page<CfdTask> page = cfdTaskRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(cfdTaskMapper::toDto));
    }

    @Override
    public List<CfdTaskDto> queryAll(CfdTaskQueryCriteria criteria){
        return cfdTaskMapper.toDto(cfdTaskRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public CfdTaskDto findById(Long taskId) {
        CfdTask cfdTask = cfdTaskRepository.findById(taskId).orElseGet(CfdTask::new);
        ValidationUtil.isNull(cfdTask.getTaskId(),"CfdTask","taskId",taskId);
        return cfdTaskMapper.toDto(cfdTask);
    }

    /**
     * 创建cfd任务
     * @param resources /
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CfdTaskDto create(CfdTaskVo resources) {
        // 查找空闲资源
        freeResourceLock.lock();
        try{
            CfdResource cfdResource = cfdResourceRepository.findFreeResource();
            log.info("空闲资源：{}",cfdResource.getCfdResourcePath());
            if(cfdResource==null){ // 没有空闲资源
                CfdTaskQueue cfdTaskQueue = new CfdTaskQueue();
                BeanUtils.copyProperties(resources,cfdTaskQueue);
                cfdTaskQueueRepository.save(cfdTaskQueue);
                log.info("没有可用资源分配给任务{}",resources.getJobName());
                return null;

            }else {
                resources.setStatus(1);// 正在计算
                CfdTask cfdTask = new CfdTask();
                BeanUtils.copyProperties(resources,cfdTask);
                cfdTask.setComputeResource(cfdResource.getCfdResourcePath());
                cfdTask.setComputeResourceId(cfdResource.getCfdResourceId());
                CfdTask savecfdTask = cfdTaskRepository.save(cfdTask);
                cfdResource.setStatus("1");// 正在工作
                cfdResource.setRunningTaskId(String.valueOf(savecfdTask.getTaskId()));// 正在完成的任务
                cfdResourceRepository.save(cfdResource);

                // todo 调用接口占用空闲计算资源
                // 如果调用接口失败，需要回滚
                cfdApiUtils.startTask(cfdResource.getCfdName(),savecfdTask);
                return cfdTaskMapper.toDto(savecfdTask);
            }
        }catch (Exception e){
            if("没有空闲资源,已加入队列".equals(e.getMessage())){
                throw new RuntimeException(e.getMessage());
            }else{
                throw new RuntimeException("操作异常");
            }
        }finally {
            freeResourceLock.unlock();
        }
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(CfdTask resources) {
        CfdResource cfdResource = cfdResourceRepository.findCfdResourceByRunningTaskId(String.valueOf(resources.getTaskId()));
        CfdTask cfdTask = cfdTaskRepository.getCfdTaskByTaskId(resources.getTaskId());
        if(cfdTask==null) {
            throw new RuntimeException("操作异常");
        }else {
            // 更新task
            cfdTask.setPicture(resources.getPicture());
            cfdTaskRepository.save(cfdTask);
            // 请求更新
            log.info("请求更新{}任务图片",cfdTask.getTaskId());
            // 异步更新
            CompletableFuture.runAsync(() -> {
                // 在这里执行异步操作的代码
                cfdApiUtils.refreshTask(cfdResource.getCfdName(), cfdTask);
            });
            log.info("请求更新{}任务图片完成",cfdTask.getTaskId());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAll(Long[] ids) {
        for (Long taskId : ids) {
            try{
                deleteOneTask(String.valueOf(taskId));
            }catch (Exception e){
                throw new RuntimeException("选中的任务中有正在计算的任务，不能删除");
            }

        }
    }


    @Override
    public void download(List<CfdTaskDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (CfdTaskDto cfdTask : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put(" createBy",  cfdTask.getCreateBy());
            map.put(" createTime",  cfdTask.getCreateTime());
            map.put(" updateBy",  cfdTask.getUpdateBy());
            map.put(" updateTime",  cfdTask.getUpdateTime());
            map.put(" account",  cfdTask.getAccount());
            map.put(" cfl",  cfdTask.getCfl());
            map.put(" coordinatesArr",  cfdTask.getCoordinatesArr());
            map.put(" coordinatesLen",  cfdTask.getCoordinatesLen());
            map.put(" endTime",  cfdTask.getEndTime());
            map.put(" inflowMa",  cfdTask.getInflowMa());
            map.put(" initField",  cfdTask.getInitField());
            map.put(" ip",  cfdTask.getIp());
            map.put(" jobName",  cfdTask.getJobName());
            map.put(" maxx",  cfdTask.getMaxx());
            map.put(" maxy",  cfdTask.getMaxy());
            map.put(" minx",  cfdTask.getMinx());
            map.put(" miny",  cfdTask.getMiny());
            map.put(" port",  cfdTask.getPort());
            map.put(" solver",  cfdTask.getSolver());
            map.put(" startTime",  cfdTask.getStartTime());
            map.put(" stepEcho",  cfdTask.getStepEcho());
            map.put(" xnum",  cfdTask.getXnum());
            map.put(" ynum",  cfdTask.getYnum());
            map.put("0:等待计算；1:正在计算；2:计算完成", cfdTask.getStatus());
            map.put("原始图片", cfdTask.getPicture());
            map.put("处理完成的图片路径", cfdTask.getPictureDoneUrl());
            map.put("处理完成的gif路径", cfdTask.getGifDoneUrl());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }

    /**
     * 终止任务
     * @param taskId
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void endCfdTask(String taskId) {
        // 根据任务获取正在运行的资源
        CfdResource cfdResource = cfdResourceRepository.findCfdResourceByRunningTaskId(taskId);
        CfdTask cfdTask = cfdTaskRepository.getCfdTaskByTaskId(Long.parseLong(taskId));
        if(cfdResource==null||cfdTask==null){
            throw new RuntimeException("操作异常");
        }else{
            // 修改任务表
            cfdTask.setStatus(2); // 计算完成
            cfdTask.setTaskEndTime(new Timestamp(System.currentTimeMillis()));
            cfdTaskRepository.save(cfdTask);
            // 修改资源表
            cfdResource.setRunningTaskId("");
            cfdResource.setStatus("0"); // 计算资源空闲
            cfdResourceRepository.save(cfdResource);

            // 请求终止任务 有异常回滚
            cfdApiUtils.endTask(cfdResource);
        }

    }

    /**
     * 删除任务
     * @param taskId
     */
    @Override
    public void deleteOneTask(String taskId) {
        CfdTask cfdTask = cfdTaskRepository.getCfdTaskByTaskId(Long.parseLong(taskId));
        CfdResource cfdResource = cfdResourceRepository.findCfdResourceByRunningTaskId(taskId);
        if(cfdTask!=null&&cfdResource!=null&&cfdTask.getStatus()==1){
            throw new RuntimeException("该任务正在计算中，不能删除");
        }else if(cfdTask==null){
            throw new RuntimeException("该任务不存在");
        }else {
            cfdTaskRepository.delete(cfdTask);  // 删除任务
        }

    }

    /**
     * 定时检查任务队列，看是否有可执行的任务
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void scheduledCheckTaskQueue() {
        freeResourceLock.lock();
        try{
            CfdResource cfdResource = cfdResourceRepository.findFreeResource();
            if(null!=cfdResource){
                CfdTaskQueue cfdTaskQueue = cfdTaskQueueRepository.getLongTimeWaitingTask();
                if(null!= cfdTaskQueue){
                    // 抢占资源
                    cfdResource.setStatus("1");
                    CfdTask cfdTask = new CfdTask();
                    BeanUtils.copyProperties(cfdTaskQueue,cfdTask);
                    cfdTask.setStatus(1); // 设置任务状态为正在计算
                    CfdTask savecfdTask = cfdTaskRepository.save(cfdTask); // 保存任务
                    cfdTaskRepository.updateCreateByName(savecfdTask.getTaskId(),cfdTaskQueue.getCreateBy()); // 设置创建人
                    cfdResource.setRunningTaskId(String.valueOf(savecfdTask.getTaskId())); // 设置正在运行的任务
                    cfdResourceRepository.save(cfdResource); // 保存资源的状态
                    cfdTaskQueueRepository.delete(cfdTaskQueue);    // 删除任务队列中的任务
                    cfdApiUtils.startTask(cfdResource.getCfdName(),savecfdTask);

                }
            }else {
                log.info("定时任务：没有空闲资源");
            }
        }catch (Exception e){
           e.printStackTrace();
           throw new RuntimeException("定时任务异常");
        }finally {
            freeResourceLock.unlock();  // 释放锁
        }
    }

    /**
     * 定时检查正在计算的任务
     */
    @Override
    public void scheduledCheckTaskIsOk() {
        log.info("定时任务：检查正在计算的任务");
        List<CfdResource> cfdResources = cfdResourceRepository.findRunningResource();
        for (CfdResource cfdResource : cfdResources) {
            String taskId = cfdResource.getRunningTaskId();
            if (StringUtils.isNotBlank(taskId)) {
                CfdTask cfdTask = cfdTaskRepository.getCfdTaskByTaskId(Long.parseLong(taskId));
                if (cfdTask != null && cfdTask.getStatus() == 1) {
                    // 查询最近生成的图片
                   CfdTaskImage cfdTaskImage = cfdTaskImageRepository.findLastPictureDoneUrlByTaskId(Long.parseLong(taskId),"RHO");

                    long time = System.currentTimeMillis();
                    if(cfdTaskImage==null&&(cfdTask.getCreateTime().getTime()+60000<time)){          // 如果在任务创建1分钟后还未生成图片
                        cfdTask.setStatus(3); // 计算失败
                        log.error("任务id为"+taskId+"的任务计算失败");
                    }else if(cfdTaskImage!=null && (cfdTaskImage.getCreateTime().getTime()+60000)<time){
                        cfdTask.setStatus(2); // 计算完成
                        log.info("任务id为"+taskId+"的任务计算完成");
                    }else{
                        log.info("任务id为"+taskId+"的 任务正在计算中");
                        continue;
                    }
                    cfdTaskRepository.save(cfdTask);
                    // 修改资源状态
                    cfdResource.setRunningTaskId("");
                    cfdResource.setStatus("0"); // 计算资源空闲
                    cfdResourceRepository.save(cfdResource);
                    // 请求终止任务
                    cfdApiUtils.endTask(cfdResource);
                }
            }
        }

    }
}