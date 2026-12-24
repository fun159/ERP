package cn.weiyisoft.platform.wechat.config;


import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.api.impl.WxMaServiceImpl;
import cn.binarywang.wx.miniapp.config.impl.WxMaDefaultConfigImpl;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.SpringContextUtils;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
public class WxMaConfiguration {



    // key:appid, value WxMaService
    private static final Map<String, WxMaService> wxMaServiceHashMap = Maps.newHashMap();


    @Autowired
    private ConfigService configService;





    @PostConstruct
    public void init() {
        initConfig();
    }

    private void initConfig() {
        wxMaServiceHashMap.clear();
        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.MA_CONF.name()).build();
        List<ConfigDto> configDtos = this.configService.list(configQueryDto);
        Map<String, WxMaService> maServiceMap = configDtos.stream()
                .map(ConfigDto::getMaConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxMaDefaultConfigImpl config = new WxMaDefaultConfigImpl();
                    config.setAppid(item.getAppId());
                    config.setSecret(item.getSecret());
                    WxMaService service = new WxMaServiceImpl();
                    service.setWxMaConfig(config);
                    return service;
                }).collect(Collectors.toMap(s -> s.getWxMaConfig().getAppid(), a -> a));

        wxMaServiceHashMap.putAll(maServiceMap);
    }


    /**
     * 通过appid获取小程序对应的service
     *
     * @param appid
     * @return
     */
    public static WxMaService getWxMaService(String appid) {
        WxMaService wxMaService = wxMaServiceHashMap.get(appid);
        if (wxMaService == null) {
            throw new BusException(String.format("未找到对应appid=[%s]的配置，请核实！", appid));
        }
        return wxMaService;
    }



    /**
     * 修改了配置参数后，刷新微信配置
     *
     * @return
     */
    public static void refreshConfig() {
        wxMaServiceHashMap.clear();
        ConfigQueryDto configQueryDto = ConfigQueryDto.builder().configKey(ConfigKeyConst.MA_CONF.name()).build();

        ConfigService configService = SpringContextUtils.getBean(ConfigService.class);
        List<ConfigDto> configDtos = configService.list(configQueryDto);
        Map<String, WxMaService> maServiceMap = configDtos.stream()
                .map(ConfigDto::getMaConfigDto)
                .filter(Objects::nonNull)
                .map(item -> {
                    WxMaDefaultConfigImpl config = new WxMaDefaultConfigImpl();
                    config.setAppid(item.getAppId());
                    config.setSecret(item.getSecret());
                    WxMaService service = new WxMaServiceImpl();
                    service.setWxMaConfig(config);
                    return service;
                }).collect(Collectors.toMap(s -> s.getWxMaConfig().getAppid(), a -> a));


        log.debug("刷新了小程序配置");
        wxMaServiceHashMap.putAll(maServiceMap);
    }



}
