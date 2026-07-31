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
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @website https://eladmin.vip
* @description /
* @author dyj
* @date 2023-06-15
**/
@Entity
@Data
@Table(name="cfd_task")

public class CfdTask extends BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`task_id`")
    @ApiModelProperty(value = "taskId")
    private Long taskId;

    @Column(name = "`computeResource`")
    @ApiModelProperty(value = "computeResource")
    private String computeResource;


    @Column(name = "`compute_resource_id`")
    @ApiModelProperty(value = "compute_resource_id")
    private String computeResourceId;

    @Column(name = "`account`")
    @ApiModelProperty(value = "account")
    private String account;

    @Column(name = "`cfl`")
    @ApiModelProperty(value = "cfl")
    private Double cfl;

    @Column(name = "`coordinates_arr`")
    @ApiModelProperty(value = "coordinatesArr")
    private String coordinatesArr;

    @Column(name = "`coordinates_len`")
    @ApiModelProperty(value = "coordinatesLen")
    private Long coordinatesLen;

    @Column(name = "`end_time`")
    @ApiModelProperty(value = "endTime")
    private Double endTime;

    @Column(name = "`inflow_ma`")
    @ApiModelProperty(value = "inflowMa")
    private Double inflowMa;

    @Column(name = "`init_field`")
    @ApiModelProperty(value = "initField")
    private Double initField;

    @Column(name = "`ip`")
    @ApiModelProperty(value = "ip")
    private String ip;

    @Column(name = "`job_name`")
    @ApiModelProperty(value = "jobName")
    private String jobName;

    @Column(name = "`maxx`")
    @ApiModelProperty(value = "maxx")
    private Double maxx;

    @Column(name = "`maxy`")
    @ApiModelProperty(value = "maxy")
    private Double maxy;

    @Column(name = "`minx`")
    @ApiModelProperty(value = "minx")
    private Double minx;

    @Column(name = "`miny`")
    @ApiModelProperty(value = "miny")
    private Double miny;

    @Column(name = "`port`")
    @ApiModelProperty(value = "port")
    private Integer port;

    @Column(name = "`solver`")
    @ApiModelProperty(value = "solver")
    private String solver;

    @Column(name = "`start_time`")
    @ApiModelProperty(value = "startTime")
    private Double startTime;

    @Column(name = "`step_echo`")
    @ApiModelProperty(value = "stepEcho")
    private Integer stepEcho;

    @Column(name = "`xnum`")
    @ApiModelProperty(value = "xnum")
    private Integer xnum;

    @Column(name = "`ynum`")
    @ApiModelProperty(value = "ynum")
    private Integer ynum;

    @Column(name = "`status`",nullable = false)
    @NotNull
    @ApiModelProperty(value = "0:等待计算；1:正在计算；2:计算完成")
    private Integer status;

    @Column(name = "`picture`")
    @ApiModelProperty(value = "原始图片")
    private String picture;

    @Column(name = "`picture_done_url`")
    @ApiModelProperty(value = "处理完成的图片路径")
    private String pictureDoneUrl;

    @Column(name = "`gif_done_url`")
    @ApiModelProperty(value = "处理完成的gif路径")
    private String gifDoneUrl;

    @Column(name = "`task_end_time`")
    @ApiModelProperty(value = "任务结束时间")
    private Timestamp  taskEndTime;



    public void copy(CfdTask source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
