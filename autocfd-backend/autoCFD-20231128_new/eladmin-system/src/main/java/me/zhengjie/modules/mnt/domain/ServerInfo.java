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

import lombok.Data;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.ApiModelProperty;
import cn.hutool.core.bean.copier.CopyOptions;
import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;

/**
 * @website https://eladmin.vip
 * @description /
 * @author zhangjie
 * @date 2023-03-02
 **/
@Entity
@Data
@Table(name="fuwu_server")
public class ServerInfo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "`id`")
    @ApiModelProperty(value = "id")
    private Long id;

    @Column(name = "`ip`")
    @ApiModelProperty(value = "ip")
    private String ip;

    @Column(name = "`port`")
    @ApiModelProperty(value = "port")
    private Integer port;

    @Column(name = "`server_name`")
    @ApiModelProperty(value = "服务器别名")
    private String serverName;

    @Column(name = "`user`")
    @ApiModelProperty(value = "用户名")
    private String user;

    @Column(name = "`password`")
    @ApiModelProperty(value = "服务器密码")
    private String password;

    public void copy(ServerInfo source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
