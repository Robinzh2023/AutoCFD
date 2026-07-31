package me.zhengjie.modules.autocfd.service;

import me.zhengjie.modules.autocfd.service.vo.CfdImageVo;
import org.springframework.web.multipart.MultipartFile;

public interface CfdImageService {
    void uploadImage(CfdImageVo cfdImageVo, MultipartFile file);

    String  genGif(String taskId);
}
