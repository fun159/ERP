package cn.weiyisoft.platform.domain.wms.dao;

import cn.hutool.core.date.DateTime;
import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierFinanceInfo;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseShouldPayDto;
import cn.weiyisoft.platform.domain.wms.dto.report.PayableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.PurchaseReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReportUnit;
import  cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-03
*/
@Mapper
public interface PurchaseOrderMapper extends CommonMapper<PurchaseOrder> {

    List<PurchaseOrderDto> list(PurchaseOrderQueryDto purchaseOrderQueryDto);

    @Select("select * from wms_purchase_order where id = #{id} and tenant_id = #{tenantId} for update")
    PurchaseOrder lockByIdAndTenant(@Param("id") Long id, @Param("tenantId") Long tenantId);


    @Update("update wms_purchase_order set payed_amount = #{newPayedAmount} where id = #{id} and payed_amount = #{oldPayedAmount}")
    int pay(@Param("id") Long id, @Param("newPayedAmount") BigDecimal newPayedAmount, @Param("oldPayedAmount") BigDecimal oldPayedAmount);

    @Select("select ifnull(sum(total_amount), 0) from wms_purchase_order where supplier_id = #{supplierId} and date_format(create_time,'%Y-%m') =  date_format(#{monthDateTime},'%Y-%m')")
    BigDecimal monthOrderAmount(@Param("supplierId") Long supplierId, @Param("monthDateTime") Timestamp monthDateTime);

    @Select("select * from wms_purchase_order where supplier_id = #{supplierId} and payment_status = 0 limit 1")
    PurchaseOrderDto earliestShouldPayOrder(@Param("supplierId") Long supplierId);


    List<PurchaseReportDto> purchaseReport(@Param("reportUnit") String reportUnit, @Param("tenantId") Long tenantId);


    List<PayableDto> payableReport(@Param("tenantId") Long tenantId, @Param("searchTxt") String searchTxt);

    @Select("select ifnull(sum(total_amount), 0) totalOrderAmount, sum(ifnull(o.total_amount - ifnull(o.payed_amount,0) ,0)) shouldPay " +
            " from wms_purchase_order o where o.supplier_id = #{supplierId} and o.status not in(0,10,-1)")
    SupplierFinanceInfo statisticCustomerFinanceInfo(@Param("supplierId") Long supplierId);


    @Select("select *, (total_amount - payed_amount) waitAmount, occur_time purchaseDate from wms_purchase_order where supplier_id = #{supplierId} and payment_status != 1 and status not in(0,10,-1)")
    List<PurchaseShouldPayDto> findHistoryBySupplierId(@Param("supplierId") Long supplierId);

    @Select("select ifnull(sum(total_amount - ifnull(payed_amount, 0)), 0)  from wms_purchase_order  where tenant_id = #{tenantId} AND date_format(create_time,'%Y-%m') = date_format(now(),'%Y-%m') and status not in(0,10,-1) ")
    BigDecimal monthlyAccountPayable(@Param("tenantId") Long tenantId);

    @Select("select * from wms_purchase_order where order_sn = #{orderSn}")
    PurchaseOrder findByOrderSn(@Param("orderSn") String orderSn);

    @Update("update wms_purchase_order set payment_status = 1 where order_sn = #{orderSn}")
    void updatePayed(@Param("orderSn") String orderSn);
}
