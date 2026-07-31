package me.zhengjie.modules.mnt.service.impl;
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


import me.zhengjie.modules.mnt.domain.ServerInfo;
import me.zhengjie.modules.mnt.repository.ServerInfoRepository;
import me.zhengjie.modules.mnt.service.ServerInfoService;
import me.zhengjie.modules.mnt.service.dto.ServerInfoDto;
import me.zhengjie.modules.mnt.service.dto.ServerInfoQueryCriteria;
import me.zhengjie.modules.mnt.service.mapstruct.ServerInfoMapper;
import me.zhengjie.utils.ValidationUtil;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;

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
 * @author zhangjie
 * @date 2023-03-02
 **/
@Service
@RequiredArgsConstructor
public class ServerInfoServiceImpl implements ServerInfoService {

    private final ServerInfoRepository fuwuServerRepository;
    private final ServerInfoMapper fuwuServerMapper;

    @Override
    public Map<String,Object> queryAll(ServerInfoQueryCriteria criteria, Pageable pageable){
        Page<ServerInfo> page = fuwuServerRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(fuwuServerMapper::toDto));
    }

    @Override
    public List<ServerInfoDto> queryAll(ServerInfoQueryCriteria criteria){
        return fuwuServerMapper.toDto(fuwuServerRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public ServerInfoDto findById(Long id) {
        ServerInfo fuwuServer = fuwuServerRepository.findById(id).orElseGet(ServerInfo::new);
        ValidationUtil.isNull(fuwuServer.getId(),"ServerInfo","id",id);
        return fuwuServerMapper.toDto(fuwuServer);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ServerInfoDto create(ServerInfo resources) {
        return fuwuServerMapper.toDto(fuwuServerRepository.save(resources));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ServerInfo resources) {
        ServerInfo fuwuServer = fuwuServerRepository.findById(resources.getId()).orElseGet(ServerInfo::new);
        ValidationUtil.isNull( fuwuServer.getId(),"ServerInfo","id",resources.getId());
        fuwuServer.copy(resources);
        fuwuServerRepository.save(fuwuServer);
    }

    @Override
    public void deleteAll(Long[] ids) {
        for (Long id : ids) {
            fuwuServerRepository.deleteById(id);
        }
    }

    @Override
    public void download(List<ServerInfoDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (ServerInfoDto fuwuServer : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put(" ip",  fuwuServer.getIp());
            map.put(" port",  fuwuServer.getPort());
            map.put("服务器别名", fuwuServer.getServerName());
            map.put("用户名", fuwuServer.getUser());
            map.put("服务器密码", fuwuServer.getPassword());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }
}