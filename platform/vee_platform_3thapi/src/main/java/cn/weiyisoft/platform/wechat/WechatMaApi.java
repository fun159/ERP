package cn.weiyisoft.platform.wechat;

import cn.binarywang.wx.miniapp.api.*;
import cn.binarywang.wx.miniapp.api.impl.WxMaQrcodeServiceImpl;
import cn.binarywang.wx.miniapp.bean.*;
import cn.binarywang.wx.miniapp.bean.live.WxMaLiveResult;
import cn.binarywang.wx.miniapp.constant.WxMaConstants;
//import cn.binarywang.wx.miniapp.util.json.WxMaGsonBuilder;
import cn.binarywang.wx.miniapp.json.WxMaGsonBuilder;
import cn.weiyisoft.platform.base.constant.AppEnvConst;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.tools.service.OssService;
import cn.weiyisoft.platform.wechat.config.WxMaConfiguration;
import cn.weiyisoft.platform.wechat.dto.GoodsDto;
import cn.weiyisoft.platform.wechat.dto.OpenIdDto;
import cn.weiyisoft.platform.wechat.dto.RoomDto;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.common.util.json.GsonParser;
import me.chanjar.weixin.mp.api.WxMpSubscribeMsgService;
import me.chanjar.weixin.mp.bean.subscribe.WxMpSubscribeMessage;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 微信小程序相关接口
 */
@Slf4j
@Component
public class WechatMaApi {

    @Autowired
    private OssService ossService;

    @Value("${spring.profiles.active}")
    private String env;


    public static String GET_PHONE_NUMBER_URL = "https://api.weixin.qq.com/wxa/business/getuserphonenumber";;



    /**
     * 获取openid
     *
     * @param appId 小程序appId
     * @param code 临时授权码
     * @return
     */
    public OpenIdDto getOpenId(String appId, String code) {
        if (StringUtils.isBlank(code)) {
            throw new BusException("code不能为空");
        }

        final WxMaService wxService = WxMaConfiguration.getWxMaService(appId);
        try {
            WxMaJscode2SessionResult sessionInfo = wxService.getUserService().getSessionInfo(code);
            log.info(">>>>{}", new Gson().toJson(sessionInfo));

            if (Objects.isNull(sessionInfo)) {
                return OpenIdDto.builder().build();
            }
            return OpenIdDto.builder()
                    .openid(sessionInfo.getOpenid())
                    .sessionKey(sessionInfo.getSessionKey())
                    .unionid(sessionInfo.getUnionid())
                    .build();
        } catch (Exception e) {
            log.error("获取openId失败", e);
            return OpenIdDto.builder().build();
        }
    }

    /**
     * 获取手机信息
     *
     * @param sessionKey 通过code获取openid时会带回
     * @param encryptedData 加密数据，前端用户授权后，会带回前端页面
     * @param ivStr 加密向量，前端用户授权后，会带回前端页面
     * @return
     */
    public String getPurePhoneNumber(String appId, String sessionKey, String encryptedData, String ivStr) {

        final WxMaService wxService = WxMaConfiguration.getWxMaService(appId);

        WxMaPhoneNumberInfo phoneNoInfo = wxService.getUserService().getPhoneNoInfo(sessionKey, encryptedData, ivStr);
        if (Objects.isNull(phoneNoInfo)) {
            return "";
        }

        return phoneNoInfo.getPurePhoneNumber();
    }

    /**
     * 获取手机信息
     *
     * @return
     */
    public String getNewPhoneNoInfo(String appId,  String code) throws WxErrorException {
        JsonObject param = new JsonObject();
        param.addProperty("code", code);
        final WxMaService wxService = WxMaConfiguration.getWxMaService(appId);
        String responseContent = wxService.post(GET_PHONE_NUMBER_URL, param.toString());
        JsonObject response = GsonParser.parse(responseContent);
        boolean hasPhoneInfo = response.has("phone_info");
        if (hasPhoneInfo) {
            WxMaPhoneNumberInfo phoneInfo = WxMaGsonBuilder.create().fromJson(response.getAsJsonObject("phone_info"), WxMaPhoneNumberInfo.class);
            log.info(">>>>phone info{}", new Gson().toJson(phoneInfo));
            return phoneInfo.getPhoneNumber();
        } else {
            return null;
        }
    }

    /**
     * 生成二维码
     *
     * @param scene
     * @param pageUrl
     * @param width
     * @param autoColor
     * @param lineColor
     * @param isHyaline
     * @return 返回二维码路径
     */
    public String createWxaCodeUrl(
            String appId,
            String scene, String pageUrl, int width, boolean autoColor,
            WxMaCodeLineColor lineColor, boolean isHyaline) {
        log.info("当前环境>{}", env);



        String envVersion = "trial";
        if (!Objects.equals(env, AppEnvConst.pro.name())) {
//            appId = "wx3ffea94b6da100c2";   // 先用培训的小程序来测试
//            pageUrl = "pages/home/previewDetail/main";
            envVersion = "release";


        }

        final WxMaService wxMaService = WxMaConfiguration.getWxMaService(appId);
        WxMaQrcodeService wxMaQrcodeService = new WxMaQrcodeServiceImpl(wxMaService);

        try {

//            (String scene, String page, boolean checkPath, String envVersion, int width,
//            boolean autoColor, WxMaCodeLineColor lineColor, boolean isHyaline)
            byte[] wxaCodeUnlimit = wxMaQrcodeService.createWxaCodeUnlimitBytes(scene,
                    pageUrl,
                    true,
                    envVersion,
                    width,
                    autoColor,
                    new WxMaCodeLineColor("0", "0", "0"),
                    isHyaline);
            return this.ossService.uploadQrcode(wxaCodeUnlimit);
        } catch (WxErrorException e) {
            log.error("生成二维码失败:", e);
            throw new BusException("生成二维码失败");
        } catch (Exception e) {
            log.error("上传二维码到oss失败", e);
            throw new BusException("上传二维码到oss失败");
        }


    }

    /**
     * 获取直播房间列表
     *
     * @param appId
     * @return
     */
    public List<RoomDto> getLiveRoomList(String appId) {
        final WxMaService wxMaService = WxMaConfiguration.getWxMaService(appId);
        WxMaLiveService liveService = wxMaService.getLiveService();




        try {
            List<WxMaLiveResult.RoomInfo> liveInfos = liveService.getLiveInfos();

            return liveInfos.stream().map(item -> {
                RoomDto roomDto = new RoomDto();
                BeanUtils.copyProperties(item, roomDto);
                roomDto.setRoomid(item.getRoomId());
                roomDto.setGoodsList(item.getGoods().stream().map(goods -> {
                    GoodsDto goodsDto = new GoodsDto();

                    BeanUtils.copyProperties(goods, goodsDto);
                    return goodsDto;
                }).collect(Collectors.toList()));
                return roomDto;
            }).collect(Collectors.toList());

        } catch (WxErrorException e) {
            log.error("获取直播间列表");
            return Collections.emptyList();
        }

    }


    /**
     * 发送订阅消息
     *
     * @param appId
     * @return
     */
    public void sendSubMsg(String appId, String toUserOpenId, String templateId, String page, Map<String, String> parameters) {


        String miniprogramState = WxMaConstants.MiniProgramState.TRIAL;
        if (Objects.equals(env, AppEnvConst.pro.name())) {
            miniprogramState = WxMaConstants.MiniProgramState.FORMAL;

        }


        final WxMaService wxMaService = WxMaConfiguration.getWxMaService(appId);
        WxMaMsgService msgService = wxMaService.getMsgService();


        WxMaSubscribeMessage wxMpSubscribeMessage = new WxMaSubscribeMessage();
        wxMpSubscribeMessage.setToUser(toUserOpenId);
        wxMpSubscribeMessage.setTemplateId(templateId);
        wxMpSubscribeMessage.setPage(page);
        wxMpSubscribeMessage.setMiniprogramState(miniprogramState);
        ArrayList<WxMaSubscribeMessage.MsgData> content = Lists.newArrayList();


        parameters.forEach((key, value) -> content.add(new WxMaSubscribeMessage.MsgData(key, value)));

        wxMpSubscribeMessage.setData(content);


        try {
            msgService.sendSubscribeMsg(wxMpSubscribeMessage);
        } catch (WxErrorException e) {
            log.error("发送订阅消息失败，", e);
            throw new BusException("发送订阅消息失败！");
        }
    }









}
