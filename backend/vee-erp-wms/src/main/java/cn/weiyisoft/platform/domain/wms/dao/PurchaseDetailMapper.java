package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import  cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import org.apache.ibatis.annotations.*;
import org.aspectj.lang.annotation.AfterReturning;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-03
*/
@Mapper
public interface PurchaseDetailMapper extends CommonMapper<PurchaseDetail> {

    List<PurchaseDetailDto> list(PurchaseDetailQueryDto purchaseDetailQueryDto);

    List<PurchaseInboundDetailDto> waitForInboundList(@Param("purchaseOrderId") Long purchaseOrderId, @Param("storehouseId") Long storehouseId);

    @Update("update wms_purchase_detail set inbound_quantity = #{newInboundQuantity} where id = #{purchaseDetailId} and inbound_quantity = #{oldInboundQuantity}")
    int inbound(@Param("purchaseDetailId") Long purchaseDetailId, @Param("newInboundQuantity") BigDecimal newInboundQuantity, @Param("oldInboundQuantity") BigDecimal oldInboundQuantity);


    @Select("select ifnull(sum(quantity), 0) quantity, ifnull(sum(inbound_quantity), 0) inboundQuantity from wms_purchase_detail where order_id = #{orderId}")
    SummaryInboundQuantityDto summaryInbound(@Param("orderId") Long orderId);

    @Delete("delete from wms_purchase_detail where order_id = #{orderId}")
    void deleteByOrderId(@Param("orderId") Long orderId);
}