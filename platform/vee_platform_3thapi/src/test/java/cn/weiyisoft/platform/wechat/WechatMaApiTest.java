package cn.weiyisoft.platform.wechat;

import cn.binarywang.wx.miniapp.bean.WxMaCodeLineColor;
import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.wechat.dto.RoomDto;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
public class WechatMaApiTest extends BaseTest {

    @Autowired
    private WechatMaApi wechatMaApi;

    @Test
    public void testQrcode() {


        String wxaCodeUrl = this.wechatMaApi.createWxaCodeUrl("wx3ffea94b6da100c2", "1212:2323asd", "pages/home/previewDetail/main", 430, true, new WxMaCodeLineColor("0", "0", "0"), false);
        log.info(">>>>>>>>{}", wxaCodeUrl);

    }

    @Test
    public void testGetLiRveRoomList() {


        List<RoomDto> liveRoomList = this.wechatMaApi.getLiveRoomList("wx912984950d690d69");
        log.info(">>>>>>>>{}", new Gson().toJson(liveRoomList));

    }


    @Test
    public void testSendSubMsg() {
//        WxMaSubscribeMessage wxMpSubscribeMessage = new WxMaSubscribeMessage();
//        wxMpSubscribeMessage.setToUser("oQ3rk5GOT8K1rFdGBCVkWIPMGjAs");
//        wxMpSubscribeMessage.setTemplateId("3FGBiVG9JhBpcsE8bmslnsWWJs6WOpTz2VjTfE_y4HA");
//        wxMpSubscribeMessage.setPage("pages/wait/main");
//        ArrayList<WxMaSubscribeMessage.Data> content = Lists.newArrayList();
//
//        content.add(new WxMaSubscribeMessage.Data("number1", "1212"));
//        content.add(new WxMaSubscribeMessage.Data("thing2", "1212"));
//        content.add(new WxMaSubscribeMessage.Data("date3", "2020-08-01"));
//        content.add(new WxMaSubscribeMessage.Data("thing5", "1212"));
//        content.add(new WxMaSubscribeMessage.Data("name7", "张三"));

        Map<String, String> parameters = ImmutableMap.of("number1", "1212", "thing2", "1212", "date3", "2020-08-01", "thing5", "1212", "name7", "张三");


        this.wechatMaApi.sendSubMsg("wxecd777f59baa698d", "oQ3rk5GOT8K1rFdGBCVkWIPMGjAs", "3FGBiVG9JhBpcsE8bmslnsWWJs6WOpTz2VjTfE_y4HA", "pages/wait/main", parameters);

    }


}
