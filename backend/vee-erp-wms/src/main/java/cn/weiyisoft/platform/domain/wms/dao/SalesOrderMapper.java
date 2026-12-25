package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerFinanceInfoDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.SalesReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.SalesReportDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.RelatedBillDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesSummaryDto;
import  cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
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
* @date 2020-03-04
*/
@Mapper
public interface SalesOrderMapper extends CommonMapper<SalesOrder> {

    List<SalesOrderDto> list(SalesOrderQueryDto salesOrderQueryDto);

    @Update("update wms_sales_order set payed_amount = #{newPayedAmount} where id = #{id} and payed_amount = #{oldPayedAmount}")
    int pay(@Param("id") Long id, @Param("newPayedAmount") BigDecimal newPayedAmount, @Param("oldPayedAmount") BigDecimal oldPayedAmount);

    @Select("select * from wms_sales_order where customer_id = #{customerId} and payment_status = 0 and status not in(0, -1, 10, 11) order by create_time  limit 1")
    SalesOrder earliestShouldPayOrder(@Param("customerId") Long customerId);

    List<SalesOrderDto> customerSalesOrder(@Param("customerId") Long customerId, @Param("reportMonth") Timestamp reportMonth);

    @Select("select * from wms_sales_order where order_sn = #{orderSn}")
    SalesOrder findByOrderSn(@Param("orderSn") String orderSn);

    @Select("select ifnull(sum(o.total_amount), 0) totalOrderAmount, ifnull(sum(ifnull(o.total_amount - o.payed_amount,0)), 0) shouldPay " +
            " from wms_sales_order o where o.customer_id = #{customerId} and o.status not in(-1, 0, 10, 11)")
    CustomerFinanceInfoDto statisticCustomerFinanceInfo(@Param("customerId") Long customerId);


    BigDecimal todaySalesAmount(@Param("tenantId") Long tenantId);

//    List<SalesReportDto> dailyReport(@Param("tenantId") Long tenantId);
//
//
//    List<SalesReportDto> monthlyReport(@Param("tenantId") Long tenantId);
//
//    List<SalesReportDto> quarterReport(@Param("tenantId") Long tenantId);

    List<ReceivableDto> receivableReport(Map<String, Object> parameters);

    List<SalesReportDto> dailyReportByParameters(Map<String, Object> parameters);

    List<SalesReportDto> monthlyReportByParameters(Map<String, Object> parameters);

    List<SalesReportDto> quarterReportParameters(Map<String, Object> parameters);

    @Select("select o.*, (select sum(quantity) from wms_sales_order_detail d where d.order_sn = o.order_sn) total_quantity" +
            " from wms_sales_order o where o.customer_id = #{customerId} and o.status not in(0, -1, 10, 11)")
    List<SalesOrderDto> findHistoryByCustomerId(@Param("customerId") Long customerId);

    SalesSummaryDto salesSummary(@Param("tenantId") Long tenantId);

    @Select("select ifnull(count(1), 0) from wms_sales_order where tenant_id = #{tenantId} AND date_format(create_time,'%Y-%m') = date_format(now(),'%Y-%m')  and status not in(0, -1, 10, 11)")
    Long monthlySalesOrderCount(@Param("tenantId") Long tenantId);


    @Select("select ifnull(sum(total_amount), 0) from wms_sales_order where tenant_id = #{tenantId} AND date_format(create_time,'%Y-%m-%d') = date_format(now(),'%Y-%m-%d') and status not in(0, -1, 10, 11)")
    BigDecimal currentDateSales(@Param("tenantId") Long tenantId);

    @Select("select ifnull(sum(total_amount - ifnull(payed_amount, 0)), 0) from wms_sales_order where tenant_id = #{tenantId} AND date_format(create_time,'%Y-%m') = date_format(now(),'%Y-%m')  and status not in(0, -1, 10, 11)")
    BigDecimal monthlyAccountReceivable(@Param("tenantId") Long tenantId);

    @Update("update wms_sales_order set payment_status = 1 where order_sn = #{salesOrderSn}")
    void updatePayed(@Param("salesOrderSn") String salesOrderSn);

    /**
     * 由本销售单派生的生产计划
     */
    @Select("select 'PLAN' as billType, p.order_sn as orderSn, p.status as status, null as quantity, p.create_time as createTime" +
            " from wms_order_relation r inner join wms_product_plan p on p.order_sn = r.relate_order_sn" +
            " where r.source_order_sn = #{orderSn} order by p.id")
    List<RelatedBillDto> findRelatedPlan(@Param("orderSn") String orderSn);

    /**
     * 本销售单对应的销售出库单
     */
    @Select("select 'OUTBOUND' as billType, o.order_sn as orderSn, null as status, sum(ifnull(d.quantity, 0)) as quantity, o.create_time as createTime" +
            " from wms_outbound o left join wms_outbound_detail d on d.outbound_id = o.id" +
            " where o.relate_order_sn = #{orderSn} group by o.id, o.order_sn, o.create_time order by o.id")
    List<RelatedBillDto> findRelatedOutbound(@Param("orderSn") String orderSn);

    /**
     * 签收结单：带状态条件更新，避免重复签收与并发覆盖
     */
    @Update("update wms_sales_order set status = #{status}, sign_time = #{signTime}, sign_user_name = #{signUserName}, update_time = now()" +
            " where id = #{id} and status <> 90 and outbound_status = 1")
    int signOff(@Param("id") Long id, @Param("status") Integer status, @Param("signTime") Timestamp signTime, @Param("signUserName") String signUserName);

}
