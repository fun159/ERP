package cn.weiyisoft.platform.rest.common;

import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.constant.SmsTemplate;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.service.SmsService;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Objects;

/**
* @author hong
* @date 2019-11-29
*/
@Slf4j
@Validated
@RestController
@RequestMapping("api/sms")
@Api(value = "SmsController", tags = "SmsController", description = "短信模块")
public class SmsController {



    @Autowired
    private SmsService smsService;

    @Autowired
    private TenantService tenantService;


    @IgnoreAuth
    @ApiOperation("发送短信")
    @GetMapping(value = "/sendSms")
    public Result<String> sendSms(@ApiParam(name = "mobile", value = "手机号", required = true) @NotBlank(message = "手机号不允许为空") @RequestParam String mobile,
                                  @ApiParam(name = "smsTemplate", value = "短信类型", required = true) @NotNull(message = "短信类型不允许为空") @RequestParam SmsTemplate smsTemplate) {

        if (SmsTemplate.tenantReg == smsTemplate) {
            Tenant tenant = this.tenantService.findByMobile(mobile);

            if (Objects.nonNull(tenant)) {
                throw new BusException("手机号码已存在");
            }

            // 商户注册短信
            this.smsService.sendRegisterValidateCode(mobile, smsTemplate);

        }
        return R.success();
    }
}