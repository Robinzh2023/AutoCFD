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
package me.zhengjie.modules.mnt.rest;

import com.mchange.v2.beans.BeansUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import me.zhengjie.annotation.Log;
import me.zhengjie.modules.mnt.domain.ServerDeploy;
import me.zhengjie.modules.mnt.service.ServerDeployService;
import me.zhengjie.modules.mnt.service.dto.ServerDeployDto;
import me.zhengjie.modules.mnt.service.dto.ServerDeployQueryCriteria;
import org.apache.hc.client5.http.ClientProtocolException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.message.BasicNameValuePair;
import org.apache.hc.core5.net.URIBuilder;
import org.apache.hc.core5.util.Timeout;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
* @author zhanghouying
* @date 2019-08-24
*/
@RestController
@Api(tags = "运维：服务器管理")
@RequiredArgsConstructor
@RequestMapping("/api/serverDeploy")
public class ServerDeployController {

    private final ServerDeployService serverDeployService;


    @ApiOperation("导出服务器数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('serverDeploy:list')")
    public void exportServerDeploy(HttpServletResponse response, ServerDeployQueryCriteria criteria) throws IOException {
        serverDeployService.download(serverDeployService.queryAll(criteria), response);
    }

    @ApiOperation(value = "查询服务器")
    @GetMapping
	@PreAuthorize("@el.check('serverDeploy:list')")
    public ResponseEntity<Object> queryServerDeploy(ServerDeployQueryCriteria criteria, Pageable pageable){
//        System.out.println(serverDeployService.queryAll(criteria,pageable));
    	return new ResponseEntity<>(serverDeployService.queryAll(criteria,pageable),HttpStatus.OK);
    }

    @ApiOperation(value = "查询全部服务器")
    @GetMapping(value = "/all")
    @PreAuthorize("@el.check('serverDeploy:list')")
    public ResponseEntity<Object> queryServerDeploy(ServerDeployQueryCriteria criteria){
//        System.out.println(serverDeployService.queryAll(criteria,pageable));
        return new ResponseEntity<>(serverDeployService.queryAll(criteria),HttpStatus.OK);
    }

    @Log("新增服务器")
    @ApiOperation(value = "新增服务器")
    @PostMapping
	@PreAuthorize("@el.check('serverDeploy:add')")
    public ResponseEntity<Object> createServerDeploy(@Validated @RequestBody ServerDeploy resources) throws URISyntaxException {
        ServerDeployQueryCriteria serverDeployQueryCriteria = new ServerDeployQueryCriteria();
        List<ServerDeployDto> serverDeploys = serverDeployService.queryAll(serverDeployQueryCriteria);
        for(ServerDeployDto serverDeployDto:serverDeploys){
//            if(serverDeployDto.getTaskstatus()==1){
//                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//            }
            ServerDeploy serverDeploy = new ServerDeploy();
            BeanUtils.copyProperties(serverDeployDto,serverDeploy);
            serverDeploy.setTaskstatus(2);
            serverDeployService.update(serverDeploy);
        }
        resources.setTaskstatus(1);
        serverDeployService.create(resources);
//        doGet("http://127.0.0.1:5001/test",resources);
        new Thread(()->{
            try {
                doGet("http://10.106.0.205:8080/start",resources);
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
        }).start();


        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @ApiOperation("更新服务器数据")
    @GetMapping(value = "/refresh")
    @PreAuthorize("@el.check('serverDeploy:list')")
    public ResponseEntity<Object> refreshServerDeploy(@Validated @RequestBody ServerDeploy resources) throws IOException, URISyntaxException {
//        serverDeployService.download(serverDeployService.queryAll(criteria), response);

        serverDeployService.update(resources);
        new Thread(()->{
            try {
                doGet("http://10.106.0.205:8080/refresh",resources);
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
        }).start();


        return new ResponseEntity<>(HttpStatus.OK);
    }
    public static String doGet(String url, ServerDeploy resources) throws URISyntaxException {
        URIBuilder uriBuilder = new URIBuilder(url);
        /** 第一种添加参数的形式 */
        /*uriBuilder.addParameter("name", "root");
        uriBuilder.addParameter("password", "123456");*/
        /** 第二种添加参数的形式 */
        List<NameValuePair> list = new LinkedList<>();
        BasicNameValuePair param1 = new BasicNameValuePair("cfl", resources.getCfl().toString());
        BasicNameValuePair param2 = new BasicNameValuePair("maxx", resources.getMaxx().toString());
        BasicNameValuePair param3 = new BasicNameValuePair("maxy", resources.getMaxy().toString());
        BasicNameValuePair param4 = new BasicNameValuePair("minx", resources.getMinx().toString());
        BasicNameValuePair param5 = new BasicNameValuePair("miny", resources.getMiny().toString());
        BasicNameValuePair param6 = new BasicNameValuePair("xnum", resources.getXnum().toString());
        BasicNameValuePair param7 = new BasicNameValuePair("ynum", resources.getYnum().toString());
        BasicNameValuePair param8 = new BasicNameValuePair("startTime", resources.getStartTime().toString());
        BasicNameValuePair param9 = new BasicNameValuePair("endTime", resources.getEndTime().toString());
        BasicNameValuePair param10 = new BasicNameValuePair("initField", resources.getInitField().toString());
        BasicNameValuePair param11 = new BasicNameValuePair("solver", resources.getSolver().toString());
        BasicNameValuePair param12 = new BasicNameValuePair("stepEcho", resources.getStepEcho().toString());
        BasicNameValuePair param13 = new BasicNameValuePair("inflowMa", resources.getInflowMa().toString());
        BasicNameValuePair param14 = new BasicNameValuePair("coordinatesArr", resources.getCoordinatesArr().toString());
        BasicNameValuePair param15 = new BasicNameValuePair("coordinatesLen", resources.getCoordinatesLen().toString());
        list.add(param1);
        list.add(param2);
        list.add(param3);
        list.add(param4);
        list.add(param5);
        list.add(param6);
        list.add(param7);
        list.add(param8);
        list.add(param9);
        list.add(param10);
        list.add(param11);
        list.add(param12);
        list.add(param13);
        list.add(param14);
        list.add(param15);
        uriBuilder.setParameters(list);
//        System.out.println(uriBuilder);
        // 根据带参数的URI对象构建GET请求对象
        HttpGet httpGet = new HttpGet(uriBuilder.build());

        CloseableHttpClient httpClient = null;
        CloseableHttpResponse response = null;
        String result = "";
        try {
            // 通过址默认配置创建一个httpClient实例
            httpClient = HttpClients.createDefault();
            // 设置配置请求参数
            RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(Timeout.ofSeconds(35000))
                    .setConnectionRequestTimeout(Timeout.ofSeconds(35000))// 请求超时时间
                    .build();
            // 为httpGet实例设置配置
            httpGet.setConfig(requestConfig);
            // 执行get请求得到返回对象
            response = httpClient.execute(httpGet);
            // System.out.println(response);
            // 通过返回对象获取返回数据
            HttpEntity entity = response.getEntity();
            // 通过EntityUtils中的toString方法将结果转换为字符串
            result = EntityUtils.toString(entity);

        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            if (null != response) {
                try {
                    response.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (null != httpClient) {
                try {
                    httpClient.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }

    @Log("修改服务器")
    @ApiOperation(value = "修改服务器")
    @PutMapping
	@PreAuthorize("@el.check('serverDeploy:edit')")
    public ResponseEntity<Object> updateServerDeploy(@Validated @RequestBody ServerDeploy resources) throws URISyntaxException {
        serverDeployService.update(resources);
        doGet("http://10.106.0.205:8080/refresh",resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Log("删除服务器")
    @ApiOperation(value = "删除Server")
	@DeleteMapping
	@PreAuthorize("@el.check('serverDeploy:del')")
    public ResponseEntity<Object> deleteServerDeploy(@RequestBody Set<Long> ids){
        serverDeployService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }

//	@Log("测试连接服务器")
//	@ApiOperation(value = "测试连接服务器")
//	@PostMapping("/testConnect")
//	@PreAuthorize("@el.check('serverDeploy:add')")
//	public ResponseEntity<Object> testConnectServerDeploy(@Validated @RequestBody ServerDeploy resources){
//		return new ResponseEntity<>(serverDeployService.testConnect(resources),HttpStatus.CREATED);
//	}
}
