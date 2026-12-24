package cn.weiyisoft.platform.domain.sys.service;

import cn.hutool.core.util.RandomUtil;
import cn.weiyisoft.platform.base.constant.SmsTemplate;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.RegisterSmsDto;
import com.aliyuncs.CommonRequest;
import com.aliyuncs.CommonResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;


@Slf4j
@Service
@Transactional(readOnly = true)
public class SmsService {

    @Value("${SMS_REGION_ID}")
    private String smsRegionId;
    @Value("${SMS_ACCESS_KEY_ID}")
    private String smsAccessKeyId;
    @Value("${SMS_SECRET}")
    private String smsSecret;
    @Value("${SMS_SIGN_NAME}")
    private String smsSignName;


    @Autowired
    private RedisService redisService;


    public void sendSms(String mobile, SmsTemplate template, String content) {

        // 短信模板的内容
        DefaultProfile profile = DefaultProfile.getProfile(smsRegionId, smsAccessKeyId, smsSecret);

        IAcsClient client = new DefaultAcsClient(profile);

        CommonRequest request = new CommonRequest();
        //request.setProtocol(ProtocolType.HTTPS);
        request.setMethod(MethodType.POST);
        request.setDomain("dysmsapi.aliyuncs.com");
        request.setVersion("2017-05-25");
        request.setAction("SendSms");
        request.putQueryParameter("RegionId", smsRegionId);
        request.putQueryParameter("PhoneNumbers", mobile);
        request.putQueryParameter("SignName", smsSignName);
        request.putQueryParameter("TemplateCode", template.getSmsTplCode());
        request.putQueryParameter("TemplateParam", content);
        try {
            CommonResponse response = client.getCommonResponse(request);
            log.info(new Gson().toJson(response));
        } catch (ClientException e) {
            log.error("发送短信失败", e);
            throw new RuntimeException("发送短信失败");
        }


    }

    public void sendSms(String signName, String mobile, String templateCode, String content) {

        // 短信模板的内容
        DefaultProfile profile = DefaultProfile.getProfile(smsRegionId, smsAccessKeyId, smsSecret);

        IAcsClient client = new DefaultAcsClient(profile);

        CommonRequest request = new CommonRequest();
        //request.setProtocol(ProtocolType.HTTPS);
        request.setMethod(MethodType.POST);
        request.setDomain("dysmsapi.aliyuncs.com");
        request.setVersion("2017-05-25");
        request.setAction("SendSms");
        request.putQueryParameter("RegionId", smsRegionId);
        request.putQueryParameter("PhoneNumbers", mobile);
        request.putQueryParameter("SignName", signName);
        request.putQueryParameter("TemplateCode", templateCode);
        request.putQueryParameter("TemplateParam", content);
        try {
            CommonResponse response = client.getCommonResponse(request);
            log.info(new Gson().toJson(response));
        } catch (ClientException e) {
            log.error("发送短信失败", e);
            throw new RuntimeException("发送短信失败");
        }


    }


    public void sendSms(String mobile, SmsTemplate smsTemplate, Map<String, String> content) {


        String code = RandomUtil.randomNumbers(4);

        this.redisService.setSmsCode(mobile, code, smsTemplate);
        content.put("code", code);
        this.sendSms(mobile, smsTemplate, new Gson().toJson(content));
    }


    /**
     * 发送注册验证码短信
     *
     * @param mobile
     * @param smsTemplate
     */
    public void sendRegisterValidateCode(String mobile, SmsTemplate smsTemplate) {


        String code = RandomUtil.randomNumbers(4);

        this.redisService.setSmsCode(mobile, code, smsTemplate);

        RegisterSmsDto registerSmsDto = new RegisterSmsDto();
        registerSmsDto.setCode(code);

        this.sendSms(mobile, smsTemplate, new Gson().toJson(registerSmsDto));
    }


    /**
     * 忘记密码发送验证短信
     *
     * @param mobile
     */
    public void sendForgetPassValidateCode(String mobile) {
        String code = RandomUtil.randomNumbers(4);

        this.redisService.setSmsCode(mobile, code, SmsTemplate.forgetPass);

        Map<String, String> content = Maps.newHashMap();
        content.put("num", code);

        this.sendSms(mobile, SmsTemplate.forgetPass, new Gson().toJson(content));
    }
}
