package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOutboundDetailDto;
import  cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-04
*/
@Mapper
public interface SalesOrderDetailMapper extends CommonMapper<SalesOrderDetail> {

    List<SalesOrderDetailDto> list(SalesOrderDetailQueryDto salesOrderDetailQueryDto);

    @Delete("delete from wms_sales_order_detail where order_id = #{orderId}")
    void deleteByOrderId(@Param("orderId") Long orderId);

    List<SalesOutboundDetailDto> waitForOutboundList(@Param("orderId") Long orderId, @Param("storehouseId") Long storehouseId);

    @Update("update wms_sales_order_detail set outbound_quantity = #{afterInboundQuantity} where id = #{id} and outbound_quantity = #{oldOutboundQuantity}")
    int outbound(@Param("id") Long id, @Param("afterInboundQuantity") BigDecimal afterInboundQuantity, @Param("oldOutboundQuantity") BigDecimal oldOutboundQuantity);


    @Select("select ifnull(sum(quantity), 0) quantity, ifnull(sum(outbound_quantity), 0) inboundQuantity from wms_sales_order_detail where order_id = #{orderId}")
    SummaryInboundQuantityDto summaryOutbound(@Param("orderId") Long orderId);

    @Select("select * from wms_sales_order_detail where order_sn = #{orderSn}")
    List<SalesOrderDetail> findByOrderSn(@Param("orderSn") String orderSn);
}