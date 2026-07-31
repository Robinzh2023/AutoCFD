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
package me.zhengjie.modules.mnt.service.dto;
import lombok.Data;
import java.io.Serializable;

/**
 * @website https://eladmin.vip
 * @description /
 * @author zhangjie
 * @date 2023-03-02
 **/
@Data
public class ServerInfoDto implements Serializable {

    private Long id;

    private String ip;

    private Integer port;

    /** 服务器别名 */
    private String serverName;

    /** 用户名 */
    private String user;

    /** 服务器密码 */
    private String password;
}