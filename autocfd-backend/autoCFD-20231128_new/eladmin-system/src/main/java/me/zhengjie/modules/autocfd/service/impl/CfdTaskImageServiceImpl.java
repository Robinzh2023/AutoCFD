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

import me.zhengjie.modules.autocfd.domain.CfdTask;
import me.zhengjie.modules.autocfd.domain.CfdTaskImage;
import me.zhengjie.modules.autocfd.repository.CfdResourceRepository;
import me.zhengjie.modules.autocfd.repository.CfdTaskRepository;
import me.zhengjie.modules.autocfd.service.CfdTaskService;
import me.zhengjie.modules.autocfd.utils.GifUtils;
import me.zhengjie.modules.autocfd.utils.MinioUtils;
import me.zhengjie.utils.ValidationUtil;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import me.zhengjie.modules.autocfd.repository.CfdTaskImageRepository;
import me.zhengjie.modules.autocfd.service.CfdTaskImageService;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskImageDto;
import me.zhengjie.modules.autocfd.service.dto.CfdTaskImageQueryCriteria;
import me.zhengjie.modules.autocfd.service.mapstruct.CfdTaskImageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import me.zhengjie.utils.PageUtil;
import me.zhengjie.utils.QueryHelp;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

/**
* @website https://eladmin.vip
* @description 服务实现
* @author dyj
* @date 2023-06-15
**/
@Service
@RequiredArgsConstructor
public class CfdTaskImageServiceImpl implements CfdTaskImageService {
    @Autowired
    private MinioUtils minioUtils;

    @Autowired
    private CfdResourceRepository cfdResourceRepository;

    @Autowired
    private CfdTaskRepository cfdTaskRepository;

    @Value("${minio.endpoint}")
    private String endpoint;

    @Value("${minio.bucket-name}")
    private String bucketName;


    private final CfdTaskImageRepository cfdTaskImageRepository;
    private final CfdTaskImageMapper cfdTaskImageMapper;


    @Override
    public Map<String,Object> queryAll(CfdTaskImageQueryCriteria criteria, Pageable pageable){
        Page<CfdTaskImage> page = cfdTaskImageRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(cfdTaskImageMapper::toDto));
    }

    @Override
    public List<CfdTaskImageDto> queryAll(CfdTaskImageQueryCriteria criteria){
        return cfdTaskImageMapper.toDto(cfdTaskImageRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public CfdTaskImageDto findById(Integer id) {
        CfdTaskImage cfdTaskImage = cfdTaskImageRepository.findById(id).orElseGet(CfdTaskImage::new);
        ValidationUtil.isNull(cfdTaskImage.getId(),"CfdTaskImage","id",id);
        return cfdTaskImageMapper.toDto(cfdTaskImage);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CfdTaskImageDto create(CfdTaskImage resources) {
        return cfdTaskImageMapper.toDto(cfdTaskImageRepository.save(resources));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(CfdTaskImage resources) {
        CfdTaskImage cfdTaskImage = cfdTaskImageRepository.findById(resources.getId()).orElseGet(CfdTaskImage::new);
        ValidationUtil.isNull( cfdTaskImage.getId(),"CfdTaskImage","id",resources.getId());
        cfdTaskImage.copy(resources);
        cfdTaskImageRepository.save(cfdTaskImage);
    }

    @Override
    public void deleteAll(Integer[] ids) {
        for (Integer id : ids) {
            cfdTaskImageRepository.deleteById(id);
        }
    }

    @Override
    public void download(List<CfdTaskImageDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (CfdTaskImageDto cfdTaskImage : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put("任务id", cfdTaskImage.getTaskId());
            map.put("图片地址", cfdTaskImage.getImageUrl());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }

    @Override
    public String genGif(String taskId) throws IOException {
        CfdTaskImageQueryCriteria criteria = new CfdTaskImageQueryCriteria();
        criteria.setTaskId(Integer.valueOf(taskId));
        List<CfdTaskImageDto> cfdTaskImageDtos = queryAll(criteria);
        List<String> imageUrls = cfdTaskImageDtos.stream().map(CfdTaskImageDto::getImageUrl).collect(Collectors.toList());
        File file = GifUtils.convertGif(imageUrls);

        InputStream inputStream = new FileInputStream(file);
        // File 转multipartFile
        MultipartFile multipartFile = new MockMultipartFile(
                file.getName(),
                file.getName(),
                "image/gif",
                inputStream
        );
        CfdTask cfdTask = cfdTaskRepository.getCfdTaskByTaskId(Long.valueOf(taskId));
        String gifUrl = minioUtils.upload(multipartFile);
        cfdTask.setGifDoneUrl(endpoint+"/"+bucketName+"/"+gifUrl);
        cfdTaskRepository.save(cfdTask);
        return gifUrl;


    }

    @Override
    public String getLastImgByTaskId(Long taskId,String imageType) {
        // 查询最新的图片
        CfdTaskImage cfdTaskImageDto = cfdTaskImageRepository.findLastPictureDoneUrlByTaskId(taskId,imageType);
        if(cfdTaskImageDto == null){
            return null;
        }
        return cfdTaskImageDto.getImageUrl();
    }
}