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
package me.zhengjie.modules.mnt.rest;

import me.zhengjie.annotation.Log;

import me.zhengjie.modules.mnt.domain.ServerInfo;
import me.zhengjie.modules.mnt.service.ServerInfoService;
import me.zhengjie.modules.mnt.service.dto.ServerInfoQueryCriteria;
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
 * @author zhangjie
 * @date 2023-03-02
 **/
@RestController
@RequiredArgsConstructor
@Api(tags = "s管理")
@RequestMapping("/api/fuwuServer")
public class ServerInfoController {

    private final ServerInfoService fuwuServerService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('fuwuServer:list')")
    public void exportFuwuServer(HttpServletResponse response, ServerInfoQueryCriteria criteria) throws IOException {
        fuwuServerService.download(fuwuServerService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询s")
    @ApiOperation("查询s")
    @PreAuthorize("@el.check('fuwuServer:list')")
    public ResponseEntity<Object> queryFuwuServer(ServerInfoQueryCriteria criteria, Pageable pageable){
        return new ResponseEntity<>(fuwuServerService.queryAll(criteria,pageable),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增s")
    @ApiOperation("新增s")
    @PreAuthorize("@el.check('fuwuServer:add')")
    public ResponseEntity<Object> createFuwuServer(@Validated @RequestBody ServerInfo resources){
        return new ResponseEntity<>(fuwuServerService.create(resources),HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改s")
    @ApiOperation("修改s")
    @PreAuthorize("@el.check('fuwuServer:edit')")
    public ResponseEntity<Object> updateFuwuServer(@Validated @RequestBody ServerInfo resources){
        fuwuServerService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除s")
    @ApiOperation("删除s")
    @PreAuthorize("@el.check('fuwuServer:del')")
    public ResponseEntity<Object> deleteFuwuServer(@RequestBody Long[] ids) {
        fuwuServerService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}