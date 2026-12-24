package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.dao.SalesOrderMapper;
import cn.weiyisoft.platform.domain.wms.dto.report.ReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.SalesReportDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesSummaryDto;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderQueryDto;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderService;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class SalesOrderServiceTest extends BaseTest {
    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private SalesOrderMapper salesOrderMapper;

    @Test
    public void testFindAll() {
        List<SalesOrder> all = this.salesOrderService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        SalesOrderQueryDto salesOrderQueryDto = SalesOrderQueryDto.builder().build();
        List<SalesOrderDto> all = this.salesOrderService.list(salesOrderQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList3() {
        SalesOrderQueryDto salesOrderQueryDto = SalesOrderQueryDto.builder().isBoss(0).currentUserId(2L).currentUserName("xs").build();
        List<SalesOrderDto> all = this.salesOrderService.list(salesOrderQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList2() {
        SalesOrderQueryDto salesOrderQueryDto = SalesOrderQueryDto.builder().searchText("SO0000220200420019").build();
        List<SalesOrderDto> all = this.salesOrderService.list(salesOrderQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }



    @Test
    public void testAudit() {
        this.salesOrderService.audit(14L, "同意", 1, 159L);

    }

    @Test
    public void testTodaySalesAmount() {
        BigDecimal bigDecimal = this.salesOrderService.todaySalesAmount(2L);
        log.info(">>>>{}", bigDecimal);
    }


//    @Test
//    public void testDailyReport() {
//        List<SalesReportDto> salesReportDtos = this.salesOrderMapper.dailyReport(2L);
//
//        log.info(">>>>{}", new Gson().toJson(salesReportDtos));
//    }
//
//
//
//    @Test
//    public void testMonthlyReport() {
//        List<SalesReportDto> salesReportDtos = this.salesOrderMapper.monthlyReport(2L);
//
//        log.info(">>>>{}", new Gson().toJson(salesReportDtos));
//    }
//
//    @Test
//    public void testQuarterReport() {
//        List<SalesReportDto> salesReportDtos = this.salesOrderMapper.quarterReport(2L);
//
//        log.info(">>>>{}", new Gson().toJson(salesReportDtos));
//    }
    @Test
    public void testReceivableReport() {
        List<ReceivableDto> receivableDtos = this.salesOrderMapper.receivableReport(ImmutableMap.of("tenantId", 2L));

        log.info(">>>>{}", new Gson().toJson(receivableDtos));
    }

    @Test
    public void testReceivableReport2() {
        List<ReceivableDto> receivableDtos = this.salesOrderMapper.receivableReport(ImmutableMap.of("tenantId", 2L, "searchTxt", "蒙牛"));

        log.info(">>>>{}", new Gson().toJson(receivableDtos));
    }


    @Test
    public void testSalesSummary() {
        SalesSummaryDto salesSummaryDto = this.salesOrderService.salesSummary(2L);

        log.info(">>>>{}", new Gson().toJson(salesSummaryDto));
    }


}
