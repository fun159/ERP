package cn.weiyisoft.platform.wechat;

import cn.binarywang.wx.miniapp.bean.WxMaCodeLineColor;
import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.wechat.dto.EntPayOrderDto;
import cn.weiyisoft.platform.wechat.dto.RoomDto;
import com.github.binarywang.wxpay.bean.entpay.EntPayResult;
import com.github.binarywang.wxpay.bean.transfer.TransferBatchDetailResult;
import com.github.binarywang.wxpay.bean.transfer.TransferBatchesResult;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class WechatPayApiTest extends BaseTest {

    @Autowired
    private WechatPayApi wechatPayApi;

    @Test
    public void testEntPay() {
        EntPayOrderDto entPayOrderDto = new EntPayOrderDto();
        entPayOrderDto.setOrderSn("E01210212103");
        entPayOrderDto.setOpenId("oZsu55SMKCFVy0wQOzQTmWtN4MQc");
//        entPayOrderDto.setOpenId("oZsu55QM__TFGNNABAZT8XufO-6E");
        entPayOrderDto.setAmount(30);
        entPayOrderDto.setRemark("测试");
        entPayOrderDto.setIp("127.0.0.1");

        EntPayResult entPayResult = this.wechatPayApi.entPay("wx912984950d690d69", entPayOrderDto);

        log.info(">>>>>>{}", entPayResult);
    }




    @Test
    public void testTransferPay() {
        EntPayOrderDto entPayOrderDto = new EntPayOrderDto();
        entPayOrderDto.setOrderSn("E01210212108");
        entPayOrderDto.setOpenId("oIzb85WYzSPa7DDGVWSq3ySscc8Y");
//        entPayOrderDto.setOpenId("oZsu55QM__TFGNNABAZT8XufO-6E");
        entPayOrderDto.setAmount(30);
        entPayOrderDto.setRemark("测试");
        entPayOrderDto.setIp("127.0.0.1");

        TransferBatchesResult transferBatchesResult = this.wechatPayApi.transfer("wx5dbcc6980f38deb5", entPayOrderDto);

        log.info(">>>>>>{}", transferBatchesResult);
    }


    @Test
    public void testTransferBatchesOutBatchNoDetail() {


        String orderSn = "E01210212105";

        TransferBatchDetailResult transferBatchesResult = this.wechatPayApi.transferBatchesOutBatchNoDetail("wx5dbcc6980f38deb5", orderSn, orderSn);

        log.info(">>>>>>{}", transferBatchesResult);
    }

}
