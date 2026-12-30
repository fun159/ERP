package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import cn.weiyisoft.platform.domain.wms.dao.PurchaseDetailMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderStatusConst;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderEditDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailEditDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import cn.weiyisoft.platform.domain.wms.service.InboundService;
import cn.weiyisoft.platform.domain.wms.service.PurchaseDetailService;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderService;
import cn.weiyisoft.platform.domain.wms.service.StockpileService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyZeroInteractions;
import static org.mockito.Mockito.when;

public class PeerReviewRegressionTest {
    @Mock private PurchaseOrderService orders;
    @Mock private StorehouseService warehouses;
    @Mock private PurchaseDetailMapper details;
    @Mock private InboundService receipts;
    @Mock private StockpileService inventory;
    @Spy @InjectMocks private PurchaseDetailService service = new PurchaseDetailService();

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        PurchaseOrder order = new PurchaseOrder();
        order.setId(5L);
        order.setStatus(PurchaseOrderStatusConst.WAIT_INBOUND.getStatus());
        when(orders.lockByIdAndTenant(5L, 1L)).thenReturn(order);

        Storehouse warehouse = new Storehouse();
        warehouse.setTenantId(1L);
        when(warehouses.findById(2L)).thenReturn(warehouse);

        PurchaseDetail detail = new PurchaseDetail();
        detail.setId(9L);
        detail.setOrderId(5L);
        detail.setTenantId(1L);
        detail.setQuantity(new BigDecimal("2800"));
        detail.setInboundQuantity(new BigDecimal("1000"));
        doReturn(detail).when(service).findById(9L);
    }

    @Test
    public void salesCreateAndEditRejectNegativeQuantity() {
        SalesOrderDetailEditDto detail = new SalesOrderDetailEditDto();
        detail.setPrice(new BigDecimal("8.50"));
        detail.setQuantity(new BigDecimal("-1"));
        SalesOrderEditDto edit = new SalesOrderEditDto();
        edit.setSalesOrderDetailEditDtoList(Collections.singletonList(detail));
        SalesOrderService sales = new SalesOrderService();
        rejects("销售数量必须大于0", () -> sales.create(new SalesOrder(), edit, 1L));
        rejects("销售数量必须大于0", () -> sales.modify(new SalesOrder(), edit));
    }

    @Test
    public void overReceiptDoesNotWriteStockOrInboundDocuments() {
        rejects("超过剩余", () -> service.inbound(receive(line("1801")), 1L, 1L));
        verifyZeroInteractions(details, receipts, inventory);
    }

    @Test
    public void duplicateLinesAreRejectedBeforeStockChanges() {
        rejects("不能重复", () -> service.inbound(receive(line("1000"), line("1000")), 1L, 1L));
        verifyZeroInteractions(details, receipts, inventory);
    }

    @Test
    public void exactPurchaseRemainderMovesStockAndChecksCompletion() {
        when(details.inbound(9L, new BigDecimal("2800"), new BigDecimal("1000"))).thenReturn(1);
        PurchaseInboundDto receipt = receive(line("1800"));
        service.inbound(receipt, 1L, 1L);
        verify(receipts).inbound(receipt);
        verify(inventory).inbound(receipt);
        verify(orders).isInbound(5L, 1L);
    }

    @Test
    public void productionDetailExposesCumulativeInboundQuantity() {
        ProductPlanItem item = new ProductPlanItem();
        item.setQuantity(new BigDecimal("3800"));
        for (String quantity : Arrays.asList("2000", "3800")) {
            item.setInboundQuantity(new BigDecimal(quantity));
            assertEquals(item.getInboundQuantity(), ProductPlanItemDto.convertFrom(item).getInboundQuantity());
        }
    }

    private static InboundDetail line(String quantity) {
        return InboundDetail.builder().purchaseDetailId(9L).inboundQuantity(new BigDecimal(quantity)).build();
    }

    private static PurchaseInboundDto receive(InboundDetail... lines) {
        return PurchaseInboundDto.builder().orderId(5L).storehouseId(2L)
                .inboundDetailList(Arrays.asList(lines)).build();
    }

    private static void rejects(String message, Runnable action) {
        try {
            action.run();
            fail("Expected rejection containing " + message);
        } catch (BusException error) {
            if (!error.getMessage().contains(message)) {
                throw error;
            }
        }
    }
}
