package me.zhengjie.modules.autocfd.service.vo;

import lombok.Data;

/**
 * 接受cfd传来的图片信息
 */
@Data
public class CfdImageVo {
    private String taskId;
    private String cfdName;
    private String imageName;
    private String cfdResourcePath;
}
