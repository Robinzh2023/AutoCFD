///*
// *  Copyright 2019-2020 Zheng Jie
// *
// *  Licensed under the Apache License, Version 2.0 (the "License");
// *  you may not use this file except in compliance with the License.
// *  You may obtain a copy of the License at
// *
// *  http://www.apache.org/licenses/LICENSE-2.0
// *
// *  Unless required by applicable law or agreed to in writing, software
// *  distributed under the License is distributed on an "AS IS" BASIS,
// *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// *  See the License for the specific language governing permissions and
// *  limitations under the License.
// */
//package me.zhengjie.modules.mnt.service.impl;
//
//import lombok.RequiredArgsConstructor;
//import me.zhengjie.modules.mnt.domain.ServerDeploy;
//import me.zhengjie.modules.mnt.repository.ServerDeployRepository;
//import me.zhengjie.modules.mnt.service.ServerDeployService;
//import me.zhengjie.modules.mnt.service.dto.ServerDeployDto;
//import me.zhengjie.modules.mnt.service.dto.ServerDeployQueryCriteria;
//import me.zhengjie.modules.mnt.service.mapstruct.ServerDeployMapper;
//import me.zhengjie.modules.mnt.util.ExecuteShellUtil;
//import me.zhengjie.utils.FileUtil;
//import me.zhengjie.utils.PageUtil;
//import me.zhengjie.utils.QueryHelp;
//import me.zhengjie.utils.ValidationUtil;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.*;
//
///**
//* @author zhanghouying
//* @date 2019-08-24
//*/
//@Service
//@RequiredArgsConstructor
//public class ServerDeployServiceImpl implements ServerDeployService {
//
//    private final ServerDeployRepository serverDeployRepository;
//    private final ServerDeployMapper serverDeployMapper;
//
//    @Override
//    public Object queryAll(ServerDeployQueryCriteria criteria, Pageable pageable){
//        Page<ServerDeploy> page = serverDeployRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
//
//        return PageUtil.toPage(page.map(serverDeployMapper::toDto));
//    }
//
//    @Override
//    public List<ServerDeployDto> queryAll(ServerDeployQueryCriteria criteria){
//        return serverDeployMapper.toDto(serverDeployRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
//    }
//
//    @Override
//    public ServerDeployDto findById(Long id) {
//        ServerDeploy server = serverDeployRepository.findById(id).orElseGet(ServerDeploy::new);
//        ValidationUtil.isNull(server.getServerId(),"ServerDeploy","serverId",id);
//        return serverDeployMapper.toDto(server);
//    }
//
////    @Override
////    public ServerDeployDto findByIp(String ip) {
////        ServerDeploy deploy = serverDeployRepository.findByServerId(ip);
////        return serverDeployMapper.toDto(deploy);
////    }
//
//    @Override
//    public Boolean testConnect(ServerDeploy resources) {
//        return null;
//    }
//
////	@Override
////	public Boolean testConnect(ServerDeploy resources) {
////		ExecuteShellUtil executeShellUtil = null;
////		try {
////			executeShellUtil = new ExecuteShellUtil(resources.getJobName(), resources.getId(), resources.getStartTime(),resources.getEndTime());
////			return executeShellUtil.execute("ls")==0;
////		} catch (Exception e) {
////			return false;
////		}finally {
////			if (executeShellUtil != null) {
////				executeShellUtil.close();
////			}
////		}
////	}
//
//	@Override
//    @Transactional(rollbackFor = Exception.class)
//    public void create(ServerDeploy resources) {
//		serverDeployRepository.save(resources);
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void update(ServerDeploy resources) {
//        ServerDeploy serverDeploy = serverDeployRepository.findById(resources.getServerId()).orElseGet(ServerDeploy::new);
//        ValidationUtil.isNull( serverDeploy.getServerId(),"ServerDeploy","serverId",resources.getServerId());
//		serverDeploy.copy(resources);
//        serverDeployRepository.save(serverDeploy);
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void delete(Set<Long> ids) {
//        for (Long id : ids) {
//            serverDeployRepository.deleteById(id);
//        }
//    }
//
//    @Override
//    public ServerDeployDto findByIp(String ip) {
//        return null;
//    }
//
//    @Override
//    public void download(List<ServerDeployDto> queryAll, HttpServletResponse response) throws IOException {
//        List<Map<String, Object>> list = new ArrayList<>();
//        for (ServerDeployDto deployDto : queryAll) {
//            Map<String,Object> map = new LinkedHashMap<>();
////            map.put("服务器名称", deployDto.getName());
////            map.put("服务器IP", deployDto.getIp());
////            map.put("端口", deployDto.getPort());
////            map.put("账号", deployDto.getAccount());
//            map.put("创建日期", deployDto.getCreateTime());
//            list.add(map);
//        }
//        FileUtil.downloadExcel(list, response);
//    }
//}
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
//package s.service.impl;
package me.zhengjie.modules.mnt.service.impl;
import me.zhengjie.modules.mnt.repository.ServerDeployRepository;
import me.zhengjie.modules.mnt.service.ServerDeployService;
import me.zhengjie.modules.mnt.domain.ServerDeploy;
//import me.zhengjie.modules.mnt.repository.ServerDeployRepository;
import me.zhengjie.modules.mnt.service.dto.ServerDeployDto;
import me.zhengjie.modules.mnt.service.dto.ServerDeployQueryCriteria;
import me.zhengjie.modules.mnt.service.mapstruct.ServerDeployMapper;
//import me.zhengjie.modules.mnt.service.ServerDeployService;
//import s.domain.MntServer;
import me.zhengjie.utils.*;
import lombok.RequiredArgsConstructor;
//import s.repository.MntServerRepository;
//import s.service.MntServerService;
////import s.service.dto.MntServerDto;
//import s.service.dto.MntServerQueryCriteria;
//import s.service.mapstruct.MntServerMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import javax.swing.text.StringContent;

/**
 * @website https://eladmin.vip
 * @description 服务实现
 * @author s
 * @date 2023-02-21
 **/
@Service
@RequiredArgsConstructor
public class ServerDeployServiceImpl implements ServerDeployService {

    private final ServerDeployRepository mntServerRepository;
    private final ServerDeployMapper mntServerMapper;

    @Override
    public Map<String,Object> queryAll(ServerDeployQueryCriteria criteria, Pageable pageable){
        criteria.setCreateBy(SecurityUtils.getCurrentUsername());
        Page<ServerDeploy> page = mntServerRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(mntServerMapper::toDto));
    }

    @Override
    public List<ServerDeployDto> queryAll(ServerDeployQueryCriteria criteria){
        criteria.setCreateBy(SecurityUtils.getCurrentUsername());
        return mntServerMapper.toDto(mntServerRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional
    public ServerDeployDto findById(Long serverId) {
        ServerDeploy mntServer = mntServerRepository.findById(serverId).orElseGet(ServerDeploy::new);
        ValidationUtil.isNull(mntServer.getServerId(),"ServerDeploy","serverId",serverId);
        return mntServerMapper.toDto(mntServer);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ServerDeployDto create(ServerDeploy resources) {
        return mntServerMapper.toDto(mntServerRepository.save(resources));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ServerDeploy resources) {
        ServerDeploy mntServer = mntServerRepository.findById(resources.getServerId()).orElseGet(ServerDeploy::new);
        ValidationUtil.isNull( mntServer.getServerId(),"ServerDeploy","serverId",resources.getServerId());
        mntServer.copy(resources);
        mntServerRepository.save(mntServer);
    }

    @Override
    public void deleteAll(Set<Long> ids) {
        for (Long serverId : ids) {
            mntServerRepository.deleteById(serverId);
        }
    }

    @Override
    public void download(List<ServerDeployDto> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (ServerDeployDto mntServer : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put(" 名称",  mntServer.getJobName());
            map.put(" 创建时间",  mntServer.getCreateTime());
            map.put(" 修改时间",  mntServer.getUpdateTime());
            map.put(" CFL",  mntServer.getCfl());
            map.put(" initField",  mntServer.getInitField());
            map.put(" MinX",  mntServer.getMinx());
            map.put(" MaxX",  mntServer.getMaxx());
            map.put(" MinY",  mntServer.getMiny());
            map.put(" MaxY",  mntServer.getMaxy());
            map.put(" Solver",  mntServer.getSolver());
            map.put(" startTime",  mntServer.getStartTime());
            map.put(" endTime",  mntServer.getEndTime());
            map.put(" stepEcho",  mntServer.getStepEcho());
            map.put(" XNum",  mntServer.getXnum());
            map.put(" YNum",  mntServer.getYnum());
            map.put(" inflowMa",  mntServer.getInflowMa());
            map.put("完成状态", mntServer.getTaskstatus());
            map.put("原始图片", mntServer.getPicture());
            map.put("处理完成的图片", mntServer.getPictureDone());
            list.add(map);
        }
        FileUtil.downloadExcelCFD(list, response);
    }
}