package cn.weiyisoft.platform.domain.sys.dto.config;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel
public class SmsConfigDto {

    @ApiModelProperty(value = "smsRegionId")
    private String smsRegionId ;

    @ApiModelProperty(value = "smsAccessKeyId")
    private String smsAccessKeyId ;

    @ApiModelProperty(value = "smsSecret")
    private String smsSecret ;

    @ApiModelProperty(value = "smsSignName")
    private String smsSignName;

    // 会员注册验证码：验证码：${code}，欢迎注册开通为伊软件，如非本人操作请忽略  SMS_182546579
    @ApiModelProperty(value = "商品注册短信模板", example = "SMS_182546579")
    private String tenantRegTemplateCode;

    // 尊敬客户，您的验证码为${num},请在5分钟内按页面提示提交验证码，切勿将验证码泄露于他人。 SMS_182536446
    @ApiModelProperty(value = "忘记密码短信模板", example = "SMS_182536446")
    private String forgetPassTemplateCode;

}
