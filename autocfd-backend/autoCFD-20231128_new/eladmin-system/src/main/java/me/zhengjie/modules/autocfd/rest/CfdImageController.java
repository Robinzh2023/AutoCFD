package me.zhengjie.modules.autocfd.rest;

import lombok.extern.slf4j.Slf4j;
import me.zhengjie.annotation.AnonymousAccess;
import me.zhengjie.modules.autocfd.service.CfdImageService;
import me.zhengjie.modules.autocfd.service.vo.CfdImageVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
@RequestMapping("/image")
public class CfdImageController {

    @Autowired
    private CfdImageService cfdImageService;

    @AnonymousAccess
    @PostMapping("/upload")
    public ResponseEntity<Object> upload(CfdImageVo cfdImageVo, MultipartFile file) {
        try{
            cfdImageService.uploadImage(cfdImageVo,file);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            log.error("上传图片失败",e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



}
