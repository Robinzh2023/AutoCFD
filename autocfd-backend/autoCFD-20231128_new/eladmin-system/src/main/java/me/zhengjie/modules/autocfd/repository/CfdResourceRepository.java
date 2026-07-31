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
package me.zhengjie.modules.autocfd.repository;

import me.zhengjie.modules.autocfd.domain.CfdResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
* @website https://eladmin.vip
* @author dyj
* @date 2023-06-15
**/
public interface CfdResourceRepository extends JpaRepository<CfdResource, Integer>, JpaSpecificationExecutor<CfdResource> {

    /**
     * 查找空闲资源
     * @return
     */
    @Query(value = "select * from cfd_resource where status = '0' order by  update_time desc limit 1",nativeQuery = true)
    CfdResource findFreeResource();

    /**
     * 查询正在计算的资源
     */
    @Query(value = "select * from cfd_resource where status = '1' order by  update_time ",nativeQuery = true)
    List<CfdResource> findRunningResource();


    CfdResource findCfdResourceByCfdNameAndAndRunningTaskId(String cfdName, String runningTaskId);

    CfdResource findCfdResourceByRunningTaskId(String runningTaskId);

    CfdResource findCfdResourceByCfdNameAndStatus(String cfdName,String status);

    // 加锁
    @Query(value = "select * from cfd_resource where cfd_resource_path = ?1 for update",nativeQuery = true)
    CfdResource findCfdResourceByCfdResourcePath(String cfdResourcePath);
}