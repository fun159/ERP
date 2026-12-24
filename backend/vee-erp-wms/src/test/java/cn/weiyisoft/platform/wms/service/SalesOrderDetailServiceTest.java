package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.*;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderDetailService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
public class SalesOrderDetailServiceTest extends BaseTest {
    @Autowired
    private SalesOrderDetailService salesOrderDetailService;

    @Test
    public void testFindAll() {
        List<SalesOrderDetail> all = this.salesOrderDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        SalesOrderDetailQueryDto salesOrderDetailQueryDto = SalesOrderDetailQueryDto.builder().build();
        List<SalesOrderDetailDto> all = this.salesOrderDetailService.list(salesOrderDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testWaitForOutboundList() {
        List<SalesOutboundDetailDto> salesOutboundDetailDtos = this.salesOrderDetailService.waitForOutboundList(7L, 5L);

        log.info(">>>>{}", new Gson().toJson(salesOutboundDetailDtos));
    }
    @Test
    public void testOutbound() {
        OutboundDetail outboundDetail1 = new OutboundDetail();
        outboundDetail1.setOutboundQuantity(new BigDecimal(1.1));
        outboundDetail1.setSalesDetailId(5L);

        SalesOutboundDto salesOutboundDto = new SalesOutboundDto();
        salesOutboundDto.setOrderId(7L);
        salesOutboundDto.setStorehouseId(5L);
        salesOutboundDto.setOutboundTime(MyDateUtil.currentTimestamp());
        salesOutboundDto.setOutboundDetailList(Arrays.asList(outboundDetail1));

        this.salesOrderDetailService.outbound(salesOutboundDto, 1L, 2L);

    }

}
