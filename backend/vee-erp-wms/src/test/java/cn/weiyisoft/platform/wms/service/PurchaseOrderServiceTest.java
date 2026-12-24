package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierFinanceInfo;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.*;
import cn.weiyisoft.platform.domain.wms.dto.report.PayableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.PurchaseReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReportUnit;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class PurchaseOrderServiceTest extends BaseTest {
    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Test
    public void testFindAll() {
        List<PurchaseOrder> all = this.purchaseOrderService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        PurchaseOrderQueryDto purchaseOrderQueryDto = PurchaseOrderQueryDto.builder().build();
        List<PurchaseOrderDto> all = this.purchaseOrderService.list(purchaseOrderQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testList2() {
        PurchaseOrderQueryDto purchaseOrderQueryDto = PurchaseOrderQueryDto.builder().searchText("004").build();
        List<PurchaseOrderDto> all = this.purchaseOrderService.list(purchaseOrderQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testPay() {
        PaymentReqDto paymentReqDto = new PaymentReqDto();
        paymentReqDto.setAccountId(5L);
        paymentReqDto.setPayAmount(new BigDecimal(8.9));
        paymentReqDto.setPayTime(MyDateUtil.currentTimestamp());
        paymentReqDto.setPurchaseOrderId(5L);
        paymentReqDto.setRemark("采购付款");

        this.purchaseOrderService.pay(paymentReqDto);

    }
//    @Test
//    public void testAudit() {
//        this.purchaseOrderService.audit(9L, "同意", 1, 163L, "PURCHASEORDER_CHECK", PurchaseOrderStatusConst.WAIT_CHECK.getStatus(), "检测");
//
//    }
//
//    @Test
//    public void testCheckMaterial() {
//        this.purchaseOrderService.audit(9L, "同意", 1, 164L, "PURCHASEORDER_INBOUND", PurchaseOrderStatusConst.WAIT_INBOUND.getStatus(), "入库");
//
//    }

    @Test
    public void testPurchaseReport() {
        List<PurchaseReportDto> purchaseReportDtos = this.purchaseOrderService.purchaseReport(ReportUnit.DAILY, 2L);
        log.info(">>>>>>{}", new Gson().toJson(purchaseReportDtos));

    }

    @Test
    public void testPurchaseReport2() {
        List<PurchaseReportDto> purchaseReportDtos = this.purchaseOrderService.purchaseReport(ReportUnit.MONTHLY, 2L);
        log.info(">>>>>>{}", new Gson().toJson(purchaseReportDtos));

    }
    @Test
    public void testPurchaseReport3() {
        List<PurchaseReportDto> purchaseReportDtos = this.purchaseOrderService.purchaseReport(ReportUnit.QUARTER, 2L);
        log.info(">>>>>>{}", new Gson().toJson(purchaseReportDtos));

    }
    @Test
    public void testPayableDtos() {
        List<PayableDto> payableDtos = this.purchaseOrderService.payableReport(2L, "1654845526");

        log.info(">>>>>>{}", new Gson().toJson(payableDtos));

    }

    @Test
    public void testPayableDtos2() {
        List<PayableDto> payableDtos = this.purchaseOrderService.payableReport(2L, "");

        log.info(">>>>>>{}", new Gson().toJson(payableDtos));

    }

    @Test
    public void testFindHistoryBySupplierId() {
        List<PurchaseShouldPayDto> historyBySupplierId = this.purchaseOrderService.findHistoryBySupplierId(8L);

        log.info(">>>>>>{}", new Gson().toJson(historyBySupplierId));

    }

    @Test
    public void testStatisticCustomerFinanceInfo() {
        SupplierFinanceInfo supplierFinanceInfo = this.purchaseOrderService.statisticCustomerFinanceInfo(8L);

        log.info(">>>>>>{}", new Gson().toJson(supplierFinanceInfo));

    }

}
