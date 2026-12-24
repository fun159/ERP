package cn.weiyisoft.platform.wechat;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.wechat.dto.OpenIdDto;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.bean.WxJsapiSignature;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;


/**
 * 微信公众号相关接口
 */
@Slf4j
@Component
public class WechatMpApi {

    @Autowired
    private WxMpService wxMpService;




    /**
     * 获取信息用户信息
     *
     * @param appId 微信公众号id
     * @param code 临时授权码
     * @return
     */
    public WxMpUser getUser(String appId, String code) {

        log.info("获取微信用户信息:{},{}", appId, code);
        try {
            WxOAuth2AccessToken accessToken = wxMpService.getOAuth2Service().getAccessToken(code);
            if (Objects.isNull(accessToken)) {
                throw new BusException("微信公众号授权失败");
            }


            return wxMpService.getUserService().userInfo(accessToken.getOpenId());

//            WxOAuth2UserInfo userInfo = wxMpService.getOAuth2Service().getUserInfo(accessToken, "zh_CN");
//            WxMpUser wxMpUser = new WxMpUser();
//            wxMpUser.setOpenId(userInfo.getOpenid());
//            wxMpUser.setUnionId(userInfo.getUnionId());
//            wxMpUser.setNickname(userInfo.getNickname());
//            wxMpUser.setHeadImgUrl(userInfo.getHeadImgUrl());
        } catch (Exception e) {
            log.error("获取微信用户信息失败:", e);
            throw new BusException("获取用户信息失败");
        }
    }



    /**
     * 获取信息用户信息
     *
     * @param openId OPENID
     * @return
     */
    public WxMpUser getUserByOpenId(String openId) {

        try {
            return  wxMpService.getUserService().userInfo(openId);
        } catch (WxErrorException e) {
            log.error("通过Openid获取用户信息失败", e);
            throw new BusException("获取用户信息失败");
        }


    }



    /**
     * 获取微信openId
     *
     * @param appId 微信公众号id
     * @param code 临时授权码
     * @return
     */
    public OpenIdDto getOpenId(String appId, String code) {

        if (!this.wxMpService.switchover(appId)) {
            throw new BusException(String.format("未找到对应appid=[%s]的配置，请核实！", appId));
        }

        try {

            WxOAuth2AccessToken accessToken = this.wxMpService.getOAuth2Service().getAccessToken(code);

            if (Objects.isNull(accessToken)) {
                throw new BusException("微信公众号授权失败");
            }

            return OpenIdDto.builder().unionid(accessToken.getUnionId()).openid(accessToken.getOpenId()).build();
        } catch (Exception e) {
            log.error("获取微信用户信息失败:", e);
            throw new BusException("获取用户信息失败");
        }

    }


    /**
     * 获取JSSDK签名
     *
     * @param appId
     * @param url
     * @return
     */
    public WxJsapiSignature createJsapiSignature(String appId, String url) {

        if (!this.wxMpService.switchover(appId)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appId));
        }

        try {
            WxJsapiSignature jsapiSignature = this.wxMpService.createJsapiSignature(url);
            return jsapiSignature;
        } catch (Exception e) {
            log.error("获取微信公众号签名失败", e);
            throw new BusException("获取签名失败，请检查配置");
        }

    }




}
