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
package me.zhengjie.modules.autocfd.service.dto;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import java.io.Serializable;

/**
* @website https://eladmin.vip
* @description /
* @author dyj
* @date 2023-06-15
**/
@Data
public class CfdResourceDto extends BaseEntity implements Serializable {

    private Integer id;

    private String cfdResourceId;
    /** 服务器 */
    private String cfdName;

    /** 正在计算的任务id */
    private String runningTaskId;

    /** 0:空闲 1:工作 */
    private String status;

    private String cfdResourcePath;

}