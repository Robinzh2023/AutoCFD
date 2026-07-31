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
package me.zhengjie.modules.autocfd.domain;

import lombok.Data;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.ApiModelProperty;
import cn.hutool.core.bean.copier.CopyOptions;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;

/**
* @website https://eladmin.vip
* @description /
* @author dyj
* @date 2023-06-15
**/
@Entity
@Data
@Table(name="cfd_resource")
public class CfdResource extends BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`id`")
    @ApiModelProperty(value = "id")
    private Integer id;


    @Column(name = "`cfd_resource_id`")
    @ApiModelProperty(value = "计算资源唯一标识")
    private String cfdResourceId;


    @Column(name = "`cfd_name`")
    @ApiModelProperty(value = "服务器")
    private String cfdName;

    @Column(name="`cfd_resource_path`")
    @ApiModelProperty(value = "计算资源位置")
    private String cfdResourcePath;



    @Column(name = "`running_task_id`")
    @ApiModelProperty(value = "正在计算的任务id")
    private String runningTaskId;

    @Column(name = "`status`")
    @ApiModelProperty(value = "0:空闲 1:工作")
    private String status;


    public void copy(CfdResource source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
