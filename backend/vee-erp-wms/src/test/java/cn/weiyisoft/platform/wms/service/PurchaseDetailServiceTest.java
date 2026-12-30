package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.*;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import cn.weiyisoft.platform.domain.wms.service.PurchaseDetailService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
public class PurchaseDetailServiceTest extends BaseTest {
    @Autowired
    private PurchaseDetailService purchaseDetailService;

    @Test
    public void testFindAll() {
        List<PurchaseDetail> all = this.purchaseDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        PurchaseDetailQueryDto purchaseDetailQueryDto = PurchaseDetailQueryDto.builder().build();
        List<PurchaseDetailDto> all = this.purchaseDetailService.list(purchaseDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testWaitForInboundList() {
        List<PurchaseInboundDetailDto> purchaseInboundDetailDtos = this.purchaseDetailService.waitForInboundList(2L, 1L);
        log.info(">>>>{}", new Gson().toJson(purchaseInboundDetailDtos));
    }
    @Test
    public void testInbound() {

        InboundDetail inboundDetail1 = InboundDetail.builder().inboundQuantity(BigDecimal.ONE).purchaseDetailId(6L).build();
        InboundDetail inboundDetail3 = InboundDetail.builder().inboundQuantity(BigDecimal.ONE).purchaseDetailId(7L).build();
        InboundDetail inboundDetail2 = InboundDetail.builder().inboundQuantity(BigDecimal.ZERO).purchaseDetailId(8L).build();
        PurchaseInboundDto inboundDto = PurchaseInboundDto.builder()
                .inboundTime(MyDateUtil.currentTimestamp())
                .orderId(3L)
                .storehouseId(1L)
                .inboundDetailList(Arrays.asList(inboundDetail1, inboundDetail2))
                .build();


        this.purchaseDetailService.inbound(inboundDto, 1L, 1L);
    }

}
