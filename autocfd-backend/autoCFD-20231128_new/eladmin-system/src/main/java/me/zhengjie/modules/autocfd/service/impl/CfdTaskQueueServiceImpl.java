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

import me.zhengjie.modules.autocfd.domain.CfdTaskQueue;
import me.zhengjie.utils.ValidationUtil;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import me.zhengjie.modules.autocfd.repository.CfdTaskQueueRepository;
import me.zhengjie.modules.autocfd.service.CfdTaskQueueService;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskQueueDto;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskQueueQueryCriteria;
import me.zhengjie.modules.autocfd.service.mapstruct.CfdTaskQueueMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import me.zhengjie.utils.PageUtil;
import me.zhengjie.utils.QueryHelp;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
* @website https://eladmin.vip
* @description 服务实现
* @author dyj
* @date 2023-06-15
**/
@Service
@RequiredArgsConstructor
public class CfdTaskQueueServiceImpl implements CfdTaskQueueService {

    private final CfdTaskQueueRepository cfdTaskQueueRepository;
    private final CfdTaskQueueMapper cfdTaskQueueMapper;

    @Override
    public Map<String,Object> queryAll(CfdTaskQueueQueryCriteria criteria, Pageable pageable){
        Page<CfdTaskQueue> page = cfdTaskQueueRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(cfdTaskQueueMapper::toDto));
    }

    @Override
    public List<CfdTaskQueueDto> queryAll(CfdTaskQueueQueryCriteria criteria){
        return cfdTaskQueueMapper.toDto(cfdTaskQueueRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public CfdTaskQueueDto findById(Long waitingTaskId) {
        CfdTaskQueue cfdTaskQueue = cfdTaskQueueRepository.findById(waitingTaskId).orElseGet(CfdTaskQueue::new);
        ValidationUtil.isNull(cfdTaskQueue.getWaitingTaskId(),"CfdTaskQueue","waitingTaskId",waitingTaskId);
        return cfdTaskQueueMapper.toDto(cfdTaskQueue);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CfdTaskQueueDto create(CfdTaskQueue resources) {
        return cfdTaskQueueMapper.toDto(cfdTaskQueueRepository.save(resources));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(CfdTaskQueue resources) {
        CfdTaskQueue cfdTaskQueue = cfdTaskQueueRepository.findById(resources.getWaitingTaskId()).orElseGet(CfdTaskQueue::new);
        ValidationUtil.isNull( cfdTaskQueue.getWaitingTaskId(),"CfdTaskQueue","id",resources.getWaitingTaskId());
        cfdTaskQueue.copy(resources);
        cfdTaskQueueRepository.save(cfdTaskQueue);
    }

    @Override
    public void deleteAll(Long[] ids) {
        for (Long waitingTaskId : ids) {
            cfdTaskQueueRepository.deleteById(waitingTaskId);
        }
    }

    @Override
    public void download(List<CfdTaskQueueDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (CfdTaskQueueDto cfdTaskQueue : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put(" createBy",  cfdTaskQueue.getCreateBy());
            map.put(" createTime",  cfdTaskQueue.getCreateTime());
            map.put(" updateBy",  cfdTaskQueue.getUpdateBy());
            map.put(" updateTime",  cfdTaskQueue.getUpdateTime());
            map.put(" account",  cfdTaskQueue.getAccount());
            map.put(" cfl",  cfdTaskQueue.getCfl());
            map.put(" coordinatesArr",  cfdTaskQueue.getCoordinatesArr());
            map.put(" coordinatesLen",  cfdTaskQueue.getCoordinatesLen());
            map.put(" endTime",  cfdTaskQueue.getEndTime());
            map.put(" inflowMa",  cfdTaskQueue.getInflowMa());
            map.put(" initField",  cfdTaskQueue.getInitField());
            map.put(" ip",  cfdTaskQueue.getIp());
            map.put(" jobName",  cfdTaskQueue.getJobName());
            map.put(" maxx",  cfdTaskQueue.getMaxx());
            map.put(" maxy",  cfdTaskQueue.getMaxy());
            map.put(" minx",  cfdTaskQueue.getMinx());
            map.put(" miny",  cfdTaskQueue.getMiny());
            map.put(" port",  cfdTaskQueue.getPort());
            map.put(" solver",  cfdTaskQueue.getSolver());
            map.put(" startTime",  cfdTaskQueue.getStartTime());
            map.put(" stepEcho",  cfdTaskQueue.getStepEcho());
            map.put(" xnum",  cfdTaskQueue.getXnum());
            map.put(" ynum",  cfdTaskQueue.getYnum());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }
}