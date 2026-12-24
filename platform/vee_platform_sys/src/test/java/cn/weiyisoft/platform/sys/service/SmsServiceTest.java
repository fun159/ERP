package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.constant.SmsTemplate;
import cn.weiyisoft.platform.domain.sys.service.SmsService;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.Map;

@Slf4j
public class SmsServiceTest extends BaseTest {
    @Autowired
    private SmsService smsService;

    @Test
    public void testSendForgetPassValidateCode() {
        smsService.sendForgetPassValidateCode("18922463298");
    }

    @Test
    public void testSendForgetPassValidateCode2() {
        smsService.sendForgetPassValidateCode("13202021470");
    }



    @Test
    public void testSendSms() {
        Map<String, String> params = ImmutableMap.of("mobilePhone", "18822463256", "orderSn", "OSXXXX", "amount", "100", "payType", "微信支付");

        smsService.sendSms("18922463298", SmsTemplate.orderNotify, new Gson().toJson(params));

    }

    @Test
    public void testSendSms2() {
        Map<String, String> params = ImmutableMap.of("mobilePhone", "18822463256", "orderSn", "OSXXXX", "amount", "100", "payType", "微信支付");

        smsService.sendSms("E黄金", "18922463298", "SMS_78340016", new Gson().toJson(params));

    }



    @Test
    public void testSendSettingTradePassword() {


        smsService.sendSms("18922463298", SmsTemplate.settingTradePass, Maps.newHashMap());

    }






}
