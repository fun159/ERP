package cn.weiyisoft.platform.wechat.config;


import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.SpringContextUtils;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Configuration
public class WxPayConfiguration {

    // key:appid, value WxPayService
    private static final Map<String, WxPayService> wxPayServiceHashMap = Maps.newHashMap();


    @Autowired
    private ConfigService configService;


    @PostConstruct
    public void init() {
        // 小程序对应的支付参数

        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.WX_MA_PAY_CONF.name()).build();
        List<ConfigDto> configDtos = this.configService.list(configQueryDto);
        Map<String, WxPayService> maServiceMap = configDtos.stream()
                .map(ConfigDto::getWxMaPayConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxPayConfig payConfig = new WxPayConfig();
                    payConfig.setAppId(StringUtils.trimToNull(item.getAppId()));
                    payConfig.setMchId(StringUtils.trimToNull(item.getMchId()));
                    payConfig.setMchKey(StringUtils.trimToNull(item.getMchKey()));
                    payConfig.setSubAppId(StringUtils.trimToNull(item.getSubAppId()));
                    payConfig.setSubMchId(StringUtils.trimToNull(item.getSubMchId()));
                    payConfig.setKeyPath(StringUtils.trimToNull(item.getKeyPath()));
                    payConfig.setApiV3Key(StringUtils.trimToNull(item.getApiV3Key()));
                    payConfig.setPrivateKeyPath(StringUtils.trimToNull(item.getPrivateKeyPath()));
                    payConfig.setPrivateCertPath(StringUtils.trimToNull(item.getPrivateCertPath()));
//                    payConfig.setKeyPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_cert.p12");
//                    payConfig.setApiV3Key("e7708cce7ba694f12340467460e3cfe4");
//                    payConfig.setPrivateKeyPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_key.pem");
//                    payConfig.setPrivateCertPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_cert.pem");

                    WxPayService service = new WxPayServiceImpl();
                    service.setConfig(payConfig);
                    return service;
                }).collect(Collectors.toMap(s -> s.getConfig().getAppId(), a -> a, (v1, v2) -> v2));


        // 公众号
        configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.WX_MP_PAY_CONF.name()).build();
        configDtos = this.configService.list(configQueryDto);
        Map<String, WxPayService> mpServiceMap = configDtos.stream()
                .map(ConfigDto::getWxMpPayConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxPayConfig payConfig = new WxPayConfig();
                    payConfig.setAppId(StringUtils.trimToNull(item.getAppId()));
                    payConfig.setMchId(StringUtils.trimToNull(item.getMchId()));
                    payConfig.setMchKey(StringUtils.trimToNull(item.getMchKey()));
                    payConfig.setSubAppId(StringUtils.trimToNull(item.getSubAppId()));
                    payConfig.setSubMchId(StringUtils.trimToNull(item.getSubMchId()));
                    payConfig.setKeyPath(StringUtils.trimToNull(item.getKeyPath()));
                    payConfig.setApiV3Key(StringUtils.trimToNull(item.getApiV3Key()));
                    payConfig.setPrivateKeyPath(StringUtils.trimToNull(item.getPrivateKeyPath()));
                    payConfig.setPrivateCertPath(StringUtils.trimToNull(item.getPrivateCertPath()));
//                    payConfig.setKeyPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_cert.p12");
//                    payConfig.setApiV3Key("e7708cce7ba694f12340467460e3cfe4");
//                    payConfig.setPrivateKeyPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_key.pem");
//                    payConfig.setPrivateCertPath("/Users/lianglaiyang_1/wechatkey/1612403306_20220905_cert/apiclient_cert.pem");
                    WxPayService service = new WxPayServiceImpl();
                    service.setConfig(payConfig);
                    return service;
                }).collect(Collectors.toMap(s -> s.getConfig().getAppId(), a -> a, (v1, v2) -> v2));


        if (MapUtils.isNotEmpty(maServiceMap)) {
            wxPayServiceHashMap.putAll(maServiceMap);
        }


        if (MapUtils.isNotEmpty(mpServiceMap)) {
            wxPayServiceHashMap.putAll(mpServiceMap);
        }

    }



    /**
     * 通过appid获取微信支付对应的service
     *
     * @param appid
     * @return
     */
    public static WxPayService getWxPayService(String appid) {
        WxPayService wxPayService = wxPayServiceHashMap.get(appid);
        if (wxPayService == null) {
            throw new BusException(String.format("未找到对应appid=[%s]的微信支付配置，请核实！", appid));
        }
        return wxPayService;
    }


    /**
     * 刷新配置
     *
     * @return
     */
    public static void refreshConfig() {
        // 小程序对应的支付参数

        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.WX_MA_PAY_CONF.name()).build();
        ConfigService configService = SpringContextUtils.getBean(ConfigService.class);

        List<ConfigDto> configDtos = configService.list(configQueryDto);
        Map<String, WxPayService> maServiceMap = configDtos.stream()
                .map(ConfigDto::getWxMaPayConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxPayConfig payConfig = new WxPayConfig();
                    payConfig.setAppId(StringUtils.trimToNull(item.getAppId()));
                    payConfig.setMchId(StringUtils.trimToNull(item.getMchId()));
                    payConfig.setMchKey(StringUtils.trimToNull(item.getMchKey()));
                    payConfig.setSubAppId(StringUtils.trimToNull(item.getSubAppId()));
                    payConfig.setSubMchId(StringUtils.trimToNull(item.getSubMchId()));
                    payConfig.setKeyPath(StringUtils.trimToNull(item.getKeyPath()));
                    payConfig.setApiV3Key(StringUtils.trimToNull(item.getApiV3Key()));
                    payConfig.setPrivateKeyPath(StringUtils.trimToNull(item.getPrivateKeyPath()));
                    payConfig.setPrivateCertPath(StringUtils.trimToNull(item.getPrivateCertPath()));
                    WxPayService service = new WxPayServiceImpl();
                    service.setConfig(payConfig);
                    return service;
                }).collect(Collectors.toMap(s -> s.getConfig().getAppId(), a -> a, (v1, v2) -> v2));


        // 公众号
        configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.WX_MP_PAY_CONF.name()).build();

        configDtos = configService.list(configQueryDto);
        Map<String, WxPayService> mpServiceMap = configDtos.stream()
                .map(ConfigDto::getWxMpPayConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxPayConfig payConfig = new WxPayConfig();
                    payConfig.setAppId(StringUtils.trimToNull(item.getAppId()));
                    payConfig.setMchId(StringUtils.trimToNull(item.getMchId()));
                    payConfig.setMchKey(StringUtils.trimToNull(item.getMchKey()));
                    payConfig.setSubAppId(StringUtils.trimToNull(item.getSubAppId()));
                    payConfig.setSubMchId(StringUtils.trimToNull(item.getSubMchId()));
                    payConfig.setKeyPath(StringUtils.trimToNull(item.getKeyPath()));
                    payConfig.setApiV3Key(StringUtils.trimToNull(item.getApiV3Key()));
                    payConfig.setPrivateKeyPath(StringUtils.trimToNull(item.getPrivateKeyPath()));
                    payConfig.setPrivateCertPath(StringUtils.trimToNull(item.getPrivateCertPath()));
                    WxPayService service = new WxPayServiceImpl();
                    service.setConfig(payConfig);
                    return service;
                }).collect(Collectors.toMap(s -> s.getConfig().getAppId(), a -> a, (v1, v2) -> v2));


        if (MapUtils.isNotEmpty(maServiceMap)) {
            log.debug("重新刷新了小程序配置");

            wxPayServiceHashMap.putAll(maServiceMap);
        }


        if (MapUtils.isNotEmpty(mpServiceMap)) {
            log.debug("重新刷新了公众号配置");

            wxPayServiceHashMap.putAll(mpServiceMap);
        }
    }

}
