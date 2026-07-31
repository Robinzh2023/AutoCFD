package me.zhengjie.modules.autocfd.service.dto;

import lombok.Data;

/**
 * cfd程序调用接口返回结果
 */
@Data
public class CfdResDto {
    String code;
    String info;
    boolean result;
}
