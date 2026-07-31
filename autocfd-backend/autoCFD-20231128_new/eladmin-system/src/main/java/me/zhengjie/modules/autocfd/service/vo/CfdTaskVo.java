package me.zhengjie.modules.autocfd.service.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class CfdTaskVo extends BaseEntity {

    @ApiModelProperty(value = "account")
    private String account;
    @ApiModelProperty(value = "computeResource")
    private String computeResource;


    @ApiModelProperty(value = "cfl")
    private Double cfl;

    @NotBlank
    @ApiModelProperty(value = "coordinatesArr",required = true)
    private String coordinatesArr;


    @ApiModelProperty(value = "coordinatesLen")
    private Long coordinatesLen;

    @ApiModelProperty(value = "endTime")
    private Double endTime;


    @ApiModelProperty(value = "inflowMa")
    private Double inflowMa;


    @ApiModelProperty(value = "initField")
    private Double initField;


    @ApiModelProperty(value = "ip")
    private String ip;


    @NotBlank
    @ApiModelProperty(value = "jobName",required = true)
    private String jobName;

    @ApiModelProperty(value = "maxx")
    private Double maxx;

    @ApiModelProperty(value = "maxy")
    private Double maxy;


    @ApiModelProperty(value = "minx")
    private Double minx;


    @ApiModelProperty(value = "miny")
    private Double miny;


    @ApiModelProperty(value = "port")
    private Integer port;


    @ApiModelProperty(value = "solver")
    private String solver;


    @ApiModelProperty(value = "startTime")
    private Double startTime;


    @ApiModelProperty(value = "stepEcho")
    private Integer stepEcho;


    @ApiModelProperty(value = "xnum")
    private Integer xnum;


    @ApiModelProperty(value = "ynum")
    private Integer ynum;


    @ApiModelProperty(value = "0:等待计算；1:正在计算；2:计算完成")
    private Integer status;


    @ApiModelProperty(value = "原始图片")
    private String picture;
}
