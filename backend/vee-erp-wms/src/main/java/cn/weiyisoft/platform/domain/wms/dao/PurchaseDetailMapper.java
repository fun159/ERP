package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDetailDto;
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

    @Update("update wms_purchase_detail set inbound_quantity = #{newInboundQuantity} where id = #{purchaseDetailId} and coalesce(inbound_quantity, 0) = #{oldInboundQuantity}")
    int inbound(@Param("purchaseDetailId") Long purchaseDetailId, @Param("newInboundQuantity") BigDecimal newInboundQuantity, @Param("oldInboundQuantity") BigDecimal oldInboundQuantity);


    @Select("select count(*) from wms_purchase_detail where order_id = #{orderId} and coalesce(inbound_quantity, 0) < quantity")
    int countPendingInbound(@Param("orderId") Long orderId);
}