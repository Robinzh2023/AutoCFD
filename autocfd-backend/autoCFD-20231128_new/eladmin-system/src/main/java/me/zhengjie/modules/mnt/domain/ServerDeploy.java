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
package me.zhengjie.modules.mnt.domain;

import io.swagger.annotations.ApiModelProperty;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import lombok.Getter;
import lombok.Setter;
import me.zhengjie.base.BaseEntity;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Objects;

/**
* @author zhanghouying
* @date 2019-08-24
*/
@Entity
@Getter
@Setter
@Table(name="mnt_server")
public class ServerDeploy extends BaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`server_id`")
    @ApiModelProperty(value = "serverId")
    private Long serverId;

//    @Column(name = "`create_by`")
//    @ApiModelProperty(value = "createBy")
//    private String createBy;
//
//    @Column(name = "`create_time`")
//    @ApiModelProperty(value = "createTime")
//    private Timestamp createTime;
//
//    @Column(name = "`update_by`")
//    @ApiModelProperty(value = "updateBy")
//    private String updateBy;
//
//    @Column(name = "`update_time`")
//    @ApiModelProperty(value = "updateTime")
//    private Timestamp updateTime;

    @Column(name = "`cfl`")
    @ApiModelProperty(value = "cfl")
    private Double cfl;

    @Column(name = "`end_time`")
    @ApiModelProperty(value = "endTime")
    private Double endTime;

    @Column(name = "`init_field`")
    @ApiModelProperty(value = "initField")
    private Double initField;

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

    @Column(name = "`account`")
    @ApiModelProperty(value = "account")
    private String account;

    @Column(name = "`inflow_ma`")
    @ApiModelProperty(value = "inflowMa")
    private Double inflowMa;

    @Column(name = "`ip`")
    @ApiModelProperty(value = "ip")
    private String ip;

    @Column(name = "`job_name`")
    @ApiModelProperty(value = "jobName")
    private String jobName;

    //原数据库的name字段改为coordinatesLen
    @Column(name = "`coordinates_len`")
    @ApiModelProperty(value = "coordinatesLen")
    private Long coordinatesLen;

    //原数据库的password字段改为coordinatesArr
    @Column(name = "`coordinates_arr`")
    @ApiModelProperty(value = "coordinatesArr")
    private String coordinatesArr;

    @Column(name = "`port`")
    @ApiModelProperty(value = "port")
    private Integer port;

    @Column(name = "`taskstatus`")
    @ApiModelProperty(value = "0:未开始；1:正在执行；2:已完成")
    private Integer taskstatus;

    @Column(name = "`picture`")
    @ApiModelProperty(value = "原始图片")
    private String picture;

    @Column(name = "`picture_done`")
    @ApiModelProperty(value = "处理完成的图片")
    private String pictureDone;

    public void copy(ServerDeploy source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
