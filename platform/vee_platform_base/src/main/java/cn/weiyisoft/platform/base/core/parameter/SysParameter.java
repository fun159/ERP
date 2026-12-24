package cn.weiyisoft.platform.base.core.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 封装系统参数
 *
 * Created by LAI on 2017/9/14.
 */
@Setter
@Getter
@ApiModel(value = "SysParameter")
public class SysParameter {

    @Min(1506653819183L)
    @Max(1606653819183L)
    @NotNull(message = "调用时间不允许为空")
    @ApiModelProperty(value = "调用时间，毫秒", required = true)
    private long callTimestamp;

    @NotBlank(message = "签名不允许为空")
    @ApiModelProperty(value = "签名,签名规则：1、将请求参数按ascii码排序，2、拼接为a=value&b=value...这样的字符串（不包含sign）， 3、把拼接出来的字符串+密钥（secret）进行sha1获得签名(sign)", required = true)
    private String sign;

    @NotBlank(message = "token不允许为空")
    @ApiModelProperty(value = "登陆后返回的随机串，标识唯一用户", required = true)
    private String token;


    @NotBlank(message = "终端类型不允许为空")
    @ApiModelProperty(value = "终端端类型:android, iphone", required = true)
    private String terminalType;

    @NotBlank(message = "终端唯一标识不允许为空")
    @ApiModelProperty(value = "终端唯一标识", required = true)
    private String terminalId;




}
