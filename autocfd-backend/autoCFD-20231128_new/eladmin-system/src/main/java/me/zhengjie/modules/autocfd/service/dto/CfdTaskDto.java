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
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @website https://eladmin.vip
* @description /
* @author dyj
* @date 2023-06-15
**/
@Data
public class CfdTaskDto implements Serializable {

    private Long taskId;

    private String createBy;

    private Timestamp createTime;

    private String updateBy;

    private Timestamp updateTime;

    private String account;

    private Double cfl;

    private String coordinatesArr;

    private Long coordinatesLen;

    private Double endTime;

    private Double inflowMa;

    private Double initField;

    private String ip;

    private String jobName;

    private Double maxx;

    private Double maxy;

    private Double minx;

    private Double miny;

    private Integer port;

    private String solver;

    private Double startTime;

    private Integer stepEcho;

    private Integer xnum;

    private Integer ynum;

    /** 0:等待计算；1:正在计算；2:计算完成 */
    private Integer status;

    /** 原始图片 */
    private String picture;

    /** 处理完成的图片路径 */
    private String pictureDoneUrl;

    /** 处理完成的gif路径 */
    private String gifDoneUrl;

    /** 任务结束时间 **/
    private Timestamp  taskEndTime;

    private String computeResource;

    private String computeResourceId;


}