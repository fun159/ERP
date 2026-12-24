package cn.weiyisoft.platform.wechat.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class JsapiSignatureDto {
    @ApiModelProperty(value = "appId")
    private String appId;
    @ApiModelProperty(value = "随机字符串")
    private String nonceStr;
    @ApiModelProperty(value = "时间戳")
    private long timestamp;
    @ApiModelProperty(value = "url")
    private String url;
    @ApiModelProperty(value = "签名")
    private String signature;
}
