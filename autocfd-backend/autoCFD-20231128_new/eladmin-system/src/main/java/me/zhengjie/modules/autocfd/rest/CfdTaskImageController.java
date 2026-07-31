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
import me.zhengjie.modules.autocfd.domain.CfdTaskImage;
import me.zhengjie.modules.autocfd.service.CfdTaskImageService;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskImageQueryCriteria;
import org.springframework.data.domain.Pageable;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

/**
* @website https://eladmin.vip
* @author dyj
* @date 2023-06-15
**/
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "任务图片管理")
@RequestMapping("/api/cfdTaskImage")
public class CfdTaskImageController {

    private final CfdTaskImageService cfdTaskImageService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('cfdTaskImage:list')")
    public void exportCfdTaskImage(HttpServletResponse response, CfdTaskImageQueryCriteria criteria) throws IOException {
        cfdTaskImageService.download(cfdTaskImageService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询任务图片")
    @ApiOperation("查询任务图片")
//    @PreAuthorize("@el.check('cfdTaskImage:list')")
    @AnonymousAccess
    public ResponseEntity<Object> queryCfdTaskImage(CfdTaskImageQueryCriteria criteria, Pageable pageable){
        return new ResponseEntity<>(cfdTaskImageService.queryAll(criteria,pageable),HttpStatus.OK);
    }

    @GetMapping("/getLastImgByTaskId")
    @Log("查询最新生成的任务图片")
    @AnonymousAccess
    public ResponseEntity<Object> getLastImgByTaskId(Long taskId,String imageType){
        return new ResponseEntity<>(cfdTaskImageService.getLastImgByTaskId(taskId,imageType),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增任务图片")
    @ApiOperation("新增任务图片")
    @PreAuthorize("@el.check('cfdTaskImage:add')")
    public ResponseEntity<Object> createCfdTaskImage(@Validated @RequestBody CfdTaskImage resources){
        return new ResponseEntity<>(cfdTaskImageService.create(resources),HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改任务图片")
    @ApiOperation("修改任务图片")
    @PreAuthorize("@el.check('cfdTaskImage:edit')")
    public ResponseEntity<Object> updateCfdTaskImage(@Validated @RequestBody CfdTaskImage resources){
        cfdTaskImageService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除任务图片")
    @ApiOperation("删除任务图片")
    @PreAuthorize("@el.check('cfdTaskImage:del')")
    public ResponseEntity<Object> deleteCfdTaskImage(@RequestBody Integer[] ids) {
        cfdTaskImageService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @AnonymousAccess
    @GetMapping("/gengif")
    public ResponseEntity<Object> genGif(String taskId) {
        try{

            return ResponseEntity.ok(cfdTaskImageService.genGif(taskId));
        }catch (Exception e){
            log.error("生成gif失败",e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}