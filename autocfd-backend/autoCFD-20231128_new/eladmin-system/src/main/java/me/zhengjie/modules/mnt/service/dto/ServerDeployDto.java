package me.zhengjie.modules.mnt.service.dto;/*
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
//package s.service.dto;

import lombok.Data;
import java.sql.Timestamp;
import java.io.Serializable;

/**
 * @website https://eladmin.vip
 * @description /
 * @author s
 * @date 2023-02-20
 **/
@Data
public class ServerDeployDto implements Serializable {
	private Long serverId;

	private String createBy;

	private Timestamp createTime;

	private String updateBy;

	private Timestamp updateTime;

	private Double cfl;

	private Double endTime;

	private Double initField;

	private Double maxx;

	private Double maxy;

	private Double minx;

	private Double miny;

	private String solver;

	private Double startTime;

	private Integer stepEcho;

	private Integer xnum;

	private Integer ynum;

	private String account;

	private Double inflowMa;

	private String ip;

	private String jobName;

	private Integer port;

	private String coordinatesArr;

	private Long coordinatesLen;
	/** 0:未开始；1:正在执行；2:已完成 */
	private Integer taskstatus;

	/** 原始图片 */
	private String picture;

	/** 处理完成的图片 */
	private String pictureDone;
}