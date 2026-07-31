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

import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.utils.ValidationUtil;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import me.zhengjie.modules.autocfd.repository.CfdResourceRepository;
import me.zhengjie.modules.autocfd.service.CfdResourceService;
import me.zhengjie.modules.autocfd.service.dto.CfdResourceDto;
import me.zhengjie.modules.autocfd.service.dto.CfdResourceQueryCriteria;
import me.zhengjie.modules.autocfd.service.mapstruct.CfdResourceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import me.zhengjie.utils.PageUtil;
import me.zhengjie.utils.QueryHelp;

import java.util.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

/**
* @website https://eladmin.vip
* @description 服务实现
* @author dyj
* @date 2023-06-15
**/
@Service
@RequiredArgsConstructor
public class CfdResourceServiceImpl implements CfdResourceService {

    private final CfdResourceRepository cfdResourceRepository;
    private final CfdResourceMapper cfdResourceMapper;

    @Override
    public Map<String,Object> queryAll(CfdResourceQueryCriteria criteria, Pageable pageable){
        Page<CfdResource> page = cfdResourceRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(cfdResourceMapper::toDto));
    }

    @Override
    public List<CfdResourceDto> queryAll(CfdResourceQueryCriteria criteria){
        return cfdResourceMapper.toDto(cfdResourceRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public CfdResourceDto findById(Integer id) {
        CfdResource cfdResource = cfdResourceRepository.findById(id).orElseGet(CfdResource::new);
        ValidationUtil.isNull(cfdResource.getId(),"CfdResource","id",id);
        return cfdResourceMapper.toDto(cfdResource);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CfdResourceDto create(CfdResource resources) {
        // 生成uuid
        resources.setCfdResourceId(UUID.randomUUID().toString());
        resources.setStatus("0");
        return cfdResourceMapper.toDto(cfdResourceRepository.save(resources));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(CfdResource resources) {
        CfdResource cfdResource = cfdResourceRepository.findById(resources.getId()).orElseGet(CfdResource::new);
        ValidationUtil.isNull(cfdResource.getId(),"CfdResource","id",resources.getId());
        cfdResource.copy(resources);
        cfdResourceRepository.save(cfdResource);
    }

    @Override
    public void deleteAll(Integer[] ids) {
        for (Integer id : ids) {
            cfdResourceRepository.deleteById(id);
        }
    }

    @Override
    public void download(List<CfdResourceDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (CfdResourceDto cfdResource : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put("计算资源唯一标识", cfdResource.getCfdName());
            map.put("正在计算的任务id", cfdResource.getRunningTaskId());
            map.put("0:空闲 1:工作", cfdResource.getStatus());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }
}