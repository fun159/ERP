package cn.weiyisoft.platform.wechat;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.wechat.config.WxPayConfiguration;
import cn.weiyisoft.platform.wechat.dto.EntPayOrderDto;
import com.github.binarywang.wxpay.bean.entpay.EntPayRequest;
import com.github.binarywang.wxpay.bean.entpay.EntPayResult;
import com.github.binarywang.wxpay.bean.notify.WxPayOrderNotifyResult;
import com.github.binarywang.wxpay.bean.notify.WxScanPayNotifyResult;
import com.github.binarywang.wxpay.bean.request.WxPayUnifiedOrderRequest;
import com.github.binarywang.wxpay.bean.transfer.TransferBatchDetailResult;
import com.github.binarywang.wxpay.bean.transfer.TransferBatchesRequest;
import com.github.binarywang.wxpay.bean.transfer.TransferBatchesResult;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.github.binarywang.wxpay.service.WxPayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 微信支付相关接口
 */
@Slf4j
@Component
public class WechatPayApi {


    /**
     * 调用统一下单接口，并组装生成支付所需参数对象.
     *
     * @param request 统一下单请求参数
     * @param <T>     请使用{@link com.github.binarywang.wxpay.bean.order}包下的类
     * @return 返回 {@link com.github.binarywang.wxpay.bean.order}包下的类对象
     */
    public <T> T createOrder(String appId, WxPayUnifiedOrderRequest request) {

        // 切换到不同
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);
        try {
            return wxPayService.createOrder(request);
        } catch (WxPayException e) {
            log.error("微信支付失败", e);

            throw new BusException("微信支付失败");
        }

    }

    public WxPayOrderNotifyResult parseOrderNotifyResult(String appId, String xmlData) {

        // 切换到不同
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);
        try {
            return wxPayService.parseOrderNotifyResult(xmlData);
        } catch (WxPayException e) {
            log.error("解析微信支付回调用参数失败", e);

            throw new BusException("解析微信支付回调用参数失败");
        }

    }

    public WxScanPayNotifyResult parseScanPayNotifyResult(String appId, String xmlData) {

        // 切换到不同
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);
        try {
            return wxPayService.parseScanPayNotifyResult(xmlData);
        } catch (WxPayException e) {
            log.error("解析微信扫码支付回调用参数失败", e);

            throw new BusException("解析微信扫码支付回调用参数失败");
        }

    }

    /**
     * 企业付款到用用户的微信零钱上
     *
     * @param appId
     * @param orderDto
     * @return
     */
    public EntPayResult entPay(String appId, EntPayOrderDto orderDto) {

        // 切换到不同
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);

        EntPayRequest entPayRequest = new EntPayRequest();
        entPayRequest.setAppid(wxPayService.getConfig().getAppId());
        entPayRequest.setMchId(wxPayService.getConfig().getMchId());
        entPayRequest.setPartnerTradeNo(orderDto.getOrderSn());
        entPayRequest.setOpenid(orderDto.getOpenId());
        entPayRequest.setCheckName("NO_CHECK");
        entPayRequest.setAmount(orderDto.getAmount());
        entPayRequest.setDescription(orderDto.getRemark());
        entPayRequest.setSpbillCreateIp(orderDto.getIp());

        try {
            EntPayResult entPayResult = wxPayService.getEntPayService().entPay(entPayRequest);
            if (!Objects.equals(entPayResult.getResultCode(), "SUCCESS")) {
                throw new BusException(entPayResult.getReturnMsg());
            }
            return entPayResult;

        } catch (WxPayException e) {
            log.error("企业付款到零钱失败", e);
            throw new BusException("企业付款失败:" + e.getMessage());
        }


    }



    /**
     * 商家转账到用户的微信零钱上
     *
     * @param appId
     * @param orderDto
     * @return
     */
    public TransferBatchesResult transfer(String appId, EntPayOrderDto orderDto) {

        // 切换到不同
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);


        TransferBatchesRequest transferBatchesRequest = new TransferBatchesRequest();

        transferBatchesRequest.setAppid(appId);
        transferBatchesRequest.setOutBatchNo(orderDto.getOrderSn());
        transferBatchesRequest.setBatchName(orderDto.getOrderSn());
        transferBatchesRequest.setBatchRemark(orderDto.getRemark());
        transferBatchesRequest.setTotalAmount(orderDto.getAmount());
        transferBatchesRequest.setTotalNum(1);


        List<TransferBatchesRequest.TransferDetail> transferDetails = new ArrayList<>();
        TransferBatchesRequest.TransferDetail transferDetail = new TransferBatchesRequest.TransferDetail();
        transferDetail.setOutDetailNo(orderDto.getOrderSn());
        transferDetail.setTransferAmount(orderDto.getAmount());
        transferDetail.setTransferRemark(orderDto.getRemark());
        transferDetail.setOpenid(orderDto.getOpenId());


        transferDetails.add(transferDetail);
        transferBatchesRequest.setTransferDetailList(transferDetails);
        try {
            // 调用支付接口
            return wxPayService.getTransferService().transferBatches(transferBatchesRequest);
        } catch (WxPayException e) {
            log.error("商家转账到用户零钱失败", e);
            throw new BusException("商家转账到用户零钱失败：" + e.getMessage());
        }

    }


    /**
     * 查询转账结果
     *
     * @param outBatchNo
     * @param outDetailNo
     * @return
     */
    public TransferBatchDetailResult transferBatchesOutBatchNoDetail(String appId, String outBatchNo, String outDetailNo) {

        // 切换到不同租户
        WxPayService wxPayService = WxPayConfiguration.getWxPayService(appId);
        try {
            return wxPayService.getTransferService().transferBatchesOutBatchNoDetail(outBatchNo, outDetailNo);
        } catch (WxPayException e) {
            log.error("查询转账结果失败", e);
            throw new BusException("查询失败，请联系管理员" + e.getMessage());
        }

    }

}
