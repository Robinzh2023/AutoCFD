package me.zhengjie.modules.mnt.rest;

import me.zhengjie.modules.mnt.domain.ServerDeploy;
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

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.LinkedList;
import java.util.List;

/**
 * @description: 通过Java程序调用python接口，运行的时候调用：doGet("http://127.0.0.1:8080/test",resources); 就行
 * @author: danningshen
 * @time: 2023/5/14 23:12
 */

public class demo {
//    通过Java程序调用python接口，运行的时候调用：doGet("http://127.0.0.1:8080/test",resources); 就行
//    resources里面是前端传过来的参数
//    方法有点笨，就是个示例==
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
}
