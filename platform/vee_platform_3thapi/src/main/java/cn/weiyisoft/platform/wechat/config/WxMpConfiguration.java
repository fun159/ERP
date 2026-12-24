package cn.weiyisoft.platform.wechat.config;


import cn.weiyisoft.platform.base.util.SpringContextUtils;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.config.WxMpConfigStorage;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;
import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Configuration
public class WxMpConfiguration {


    @Autowired
    private ConfigService configService;

    @Bean
    public WxMpService wxMpService() {

        // 初始化时，把所有商户的配置填入到 wxMpService

        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.MP_CONF.name()).build();
        List<ConfigDto> mpConfigList = this.configService.list(configQueryDto);

        WxMpService wxMpService = new WxMpServiceImpl();

        Map<String, WxMpConfigStorage> mpConfigMap = mpConfigList.stream()
                .map(ConfigDto::getMpConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {

                    WxMpDefaultConfigImpl configStorage = new WxMpDefaultConfigImpl();
                    configStorage.setAppId(item.getAppId());
                    configStorage.setSecret(item.getSecret());
                    // @todo ?
//                configStorage.setToken(a.getToken());
//                configStorage.setAesKey(a.getAesKey());
                    return configStorage;
                }).collect(Collectors.toMap(WxMpDefaultConfigImpl::getAppId, item -> item,  (v1, v2) -> v2));

        if (MapUtils.isNotEmpty(mpConfigMap)) {
            wxMpService.setMultiConfigStorages(mpConfigMap);
        }



        return wxMpService;
    }


    /**
     * 刷新配置
     */
    public static void refreshConfig() {

        WxMpService wxMpService = SpringContextUtils.getBean(WxMpService.class);
        ConfigService configService = SpringContextUtils.getBean(ConfigService.class);

        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.MP_CONF.name()).build();
        List<ConfigDto> mpConfigList = configService.list(configQueryDto);


        Map<String, WxMpConfigStorage> mpConfigMap = mpConfigList.stream()
                .map(ConfigDto::getMpConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {

                    WxMpDefaultConfigImpl configStorage = new WxMpDefaultConfigImpl();
                    configStorage.setAppId(item.getAppId());
                    configStorage.setSecret(item.getSecret());
                    // @todo ?
//                configStorage.setToken(a.getToken());
//                configStorage.setAesKey(a.getAesKey());
                    return configStorage;
                }).collect(Collectors.toMap(WxMpDefaultConfigImpl::getAppId, item -> item, (v1, v2) -> v2));

        if (MapUtils.isNotEmpty(mpConfigMap)) {
            log.debug("刷新了公众号配置》》");

            wxMpService.setMultiConfigStorages(mpConfigMap);
        }

    }
}
