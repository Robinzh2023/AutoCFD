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
@Table(name="cfd_task_image")
public class CfdTaskImage extends BaseEntity implements Serializable {

    @Column(name = "`task_id`")
    @ApiModelProperty(value = "任务id")
    private Integer taskId;

    @Column(name = "`image_url`")
    @ApiModelProperty(value = "图片地址")
    private String imageUrl;

    @Column(name = "`image_name`")
    @ApiModelProperty(value = "图片名称")
    private String imageName;

    @Column(name = "`image_type`")
    @ApiModelProperty(value = "图片类型")
    private String imageType;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`id`")
    @ApiModelProperty(value = "id")
    private Integer id;

    public void copy(CfdTaskImage source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
