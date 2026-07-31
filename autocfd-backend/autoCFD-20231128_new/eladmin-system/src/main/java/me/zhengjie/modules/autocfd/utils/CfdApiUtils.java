package me.zhengjie.modules.autocfd.utils;

import lombok.extern.slf4j.Slf4j;
import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.modules.autocfd.domain.CfdTask;
import me.zhengjie.modules.autocfd.service.dto.CfdResDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 *cfd程序调用接口工具类
 */
@Component
@Slf4j
public class CfdApiUtils {
    /**
     * 调用cfd程序开始接口
     * @param cfdName
     * @param cfdTask
     * @return
     */
    public  void startTask(String cfdName, CfdTask cfdTask){
        RestTemplate restTemplate = new RestTemplate();
        try{
            restTemplate.postForObject(cfdName+"/start", cfdTask, String.class);

        }catch (Exception e){
            log.error("调用开始接口失败",e);
            throw new RuntimeException("调用开始接口失败");
        }

    }

    /**
     *  暂停任务
     */
    public void stopTask(String cfdName){
        RestTemplate restTemplate = new RestTemplate();
        try{
            restTemplate.getForEntity(cfdName+"/stop",String.class);
        }catch (Exception e){
            throw new RuntimeException("调用暂停接口失败");
        }
    }

    /**
     * 终止任务
     */
    public void endTask(CfdResource cfdResource){

        RestTemplate restTemplate = new RestTemplate();
        try{
            restTemplate.postForObject(cfdResource.getCfdName()+"/end", cfdResource, String.class);

        }catch (Exception e){
            log.error("调用开始接口失败",e);
            throw new RuntimeException("调用开始接口失败");
        }

    }

    /**
     * 更新任务
     */
    public void refreshTask(String cfdName,CfdTask cfdTask){
        RestTemplate restTemplate = new RestTemplate();
        try{
            restTemplate.postForObject(cfdName+"/refresh", cfdTask, String.class);
        }catch (Exception e){
            log.error("调用更新接口失败",e);
            throw new RuntimeException("调用更新接口失败");
        }
    }

    /**
     * 继续任务
     */
    public void goonTask(String cfdName){
        RestTemplate restTemplate = new RestTemplate();
        try{
            restTemplate.getForEntity(cfdName+"/goon",String.class);
        }catch (Exception e){
            throw new RuntimeException("调用继续接口失败");
        }

    }





    public static void main(String[] args) {
//        System.out.println(startTask("http://10.106.0.205:8080/start", new CfdTask()));
    }
}
