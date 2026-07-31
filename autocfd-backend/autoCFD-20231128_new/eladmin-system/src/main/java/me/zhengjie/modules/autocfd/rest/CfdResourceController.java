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

import me.zhengjie.annotation.AnonymousAccess;
import me.zhengjie.annotation.Log;
import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.modules.autocfd.service.CfdResourceService;
import me.zhengjie.modules.autocfd.service.dto.CfdResourceQueryCriteria;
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
@RestController
@RequiredArgsConstructor
@Api(tags = "cfd计算资源管理")
@RequestMapping("/api/cfdResource")
public class CfdResourceController {

    private final CfdResourceService cfdResourceService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('cfdResource:list')")
    public void exportCfdResource(HttpServletResponse response, CfdResourceQueryCriteria criteria) throws IOException {
        cfdResourceService.download(cfdResourceService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询cfd计算资源")
    @ApiOperation("查询cfd计算资源")
    @PreAuthorize("@el.check('cfdResource:list')")
    @AnonymousAccess
    public ResponseEntity<Object> queryCfdResource(CfdResourceQueryCriteria criteria, Pageable pageable){
        return new ResponseEntity<>(cfdResourceService.queryAll(criteria,pageable),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增cfd计算资源")
    @ApiOperation("新增cfd计算资源")
    @PreAuthorize("@el.check('cfdResource:add')")
    public ResponseEntity<Object> createCfdResource(@Validated @RequestBody CfdResource resources){
        return new ResponseEntity<>(cfdResourceService.create(resources),HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改cfd计算资源")
    @ApiOperation("修改cfd计算资源")
    @PreAuthorize("@el.check('cfdResource:edit')")
    public ResponseEntity<Object> updateCfdResource(@Validated @RequestBody CfdResource resources){
        cfdResourceService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除cfd计算资源")
    @ApiOperation("删除cfd计算资源")
    @PreAuthorize("@el.check('cfdResource:del')")
    public ResponseEntity<Object> deleteCfdResource(@RequestBody Integer[] ids) {
        cfdResourceService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}