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

/**
 * 任务等待表
 */
@Entity
@Data
@Table(name="cfd_task_queue")
public class CfdTaskQueue extends BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`waiting_task_id`")
    @ApiModelProperty(value = "waitingTaskId")
    private Long waitingTaskId;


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

    @Column(name = "`picture`")
    @ApiModelProperty(value = "原始图片")
    private String picture;

    public void copy(CfdTaskQueue source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
