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
package me.zhengjie.modules.autocfd.rest;

import lombok.extern.slf4j.Slf4j;
import me.zhengjie.annotation.AnonymousAccess;
import me.zhengjie.annotation.Log;
import me.zhengjie.modules.autocfd.domain.CfdTask;
import me.zhengjie.modules.autocfd.service.CfdTaskService;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskDto;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskQueryCriteria;
import me.zhengjie.modules.autocfd.service.vo.CfdTaskVo;
import org.springframework.data.domain.Pageable;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.annotation.Schedules;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

/**
* @website https://eladmin.vip
* @author dyj
* @date 2023-06-15
**/
@RestController
@RequiredArgsConstructor
@Slf4j
@Validated
@Api(tags = "cfd任务表管理")
@RequestMapping("/api/cfdTask")
public class CfdTaskController {

    private final CfdTaskService cfdTaskService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('cfdTask:list')")
    public void exportCfdTask(HttpServletResponse response, CfdTaskQueryCriteria criteria) throws IOException {
        cfdTaskService.download(cfdTaskService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询cfd任务表")
    @ApiOperation("查询cfd任务表")
    @PreAuthorize("@el.check('cfdTask:list')")
    @AnonymousAccess
    public ResponseEntity<Object> queryCfdTask(CfdTaskQueryCriteria criteria, Pageable pageable){
        return new ResponseEntity<>(cfdTaskService.queryAll(criteria,pageable),HttpStatus.OK);
    }




    @PostMapping
    @Log("新增cfd任务表")
    @ApiOperation("新增cfd任务表")
    @PreAuthorize("@el.check('cfdTask:add')")
    public ResponseEntity<Object> createCfdTask(@Valid @RequestBody CfdTaskVo resources){
        try {
            log.info("开始创建任务");
            CfdTaskDto cfdTaskDto = cfdTaskService.create(resources);
            if(cfdTaskDto==null){
                return new ResponseEntity<>("没有资源，加入等待队列",HttpStatus.EXPECTATION_FAILED);
            }else{
                return new ResponseEntity<>(cfdTaskDto,HttpStatus.OK);
            }

        }catch (Exception e){
            log.error("创建任务失败",e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.EXPECTATION_FAILED);

        }
    }
    @GetMapping("/end")
    @Log("终止任务")
    @ApiOperation("终止任务")
    @PreAuthorize("@el.check('cfdTask:edit')")
    @AnonymousAccess
    public ResponseEntity<Object> endCfdTask(String taskId){
        try {
            cfdTaskService.endCfdTask(taskId);
            return new ResponseEntity<>("操作成功",HttpStatus.OK);
        }catch (Exception e){
            log.error("终止任务失败",e);
            return new ResponseEntity<>(e.getMessage(),HttpStatus.EXPECTATION_FAILED);

        }
    }

    @PutMapping
    @Log("修改cfd任务")
    @ApiOperation("修改cfd任务")
    @PreAuthorize("@el.check('cfdTask:edit')")
    public ResponseEntity<Object> updateCfdTask(@Validated @RequestBody CfdTask resources){

        try {
            cfdTaskService.update(resources);
            return new ResponseEntity<>("图片已更新",HttpStatus.OK);
        }catch (Exception e){
            log.error("更新失败",e);
            return new ResponseEntity<>(e.getMessage(),HttpStatus.EXPECTATION_FAILED);
        }

    }

    @GetMapping("/delete")
    @Log("删除cfd任务")
    @ApiOperation("删除cfd任务")
    @PreAuthorize("@el.check('cfdTask:del')")
    @AnonymousAccess
    public ResponseEntity<Object> deleteCfdTask(String taskId){
        try{
            cfdTaskService.deleteOneTask(taskId);
            return new ResponseEntity<>("删除成功",HttpStatus.OK);
        }catch (Exception e){
            log.error("删除失败",e);
            return new ResponseEntity<>(e.getMessage(),HttpStatus.EXPECTATION_FAILED);
        }

    }

    @DeleteMapping
    @Log("删除cfd任务表")
    @ApiOperation("删除cfd任务表")
    @PreAuthorize("@el.check('cfdTask:del')")
    @AnonymousAccess
    public ResponseEntity<Object> deleteCfdTask(@RequestBody Long[] ids) {
        try{
            cfdTaskService.deleteAll(ids);
            return new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e){
            log.error("删除失败",e);
            return new ResponseEntity<>(e.getMessage(),HttpStatus.EXPECTATION_FAILED);
        }
    }

    // 定时任务：每10分钟一次
    @GetMapping("/scheduledCheckTaskQueue")
    @AnonymousAccess
//    @Scheduled(cron = "0 0/10 * * * ?")
    public void scheduledCheckTaskQueue(){
        cfdTaskService.scheduledCheckTaskQueue();
    }

    // 定时任务:每1分钟一次
    @GetMapping("/scheduledCheckTaskIsOk")
    @AnonymousAccess
    @Scheduled(cron = "0 0/1 * * * ?")
    public void scheduledCheckTaskIsOk(){
        cfdTaskService.scheduledCheckTaskIsOk();
    }

}