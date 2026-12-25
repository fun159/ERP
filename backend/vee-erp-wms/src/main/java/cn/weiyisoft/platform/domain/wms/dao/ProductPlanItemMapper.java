package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import  cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-28
*/
@Mapper
public interface ProductPlanItemMapper extends CommonMapper<ProductPlanItem> {

    List<ProductPlanItemDto> list(ProductPlanItemQueryDto productPlanItemQueryDto);

    @Select("select * from wms_product_plan_item where id = #{id} for update")
    ProductPlanItem lockById(@Param("id") Long id);

    @Delete("delete from wms_product_plan_item where plan_id = #{planId}")
    void deleteByPlanId(@Param("planId") Long planId);

    List<ProductPlanInboundDetailDto> waitForInboundList(@Param("productPlanId") Long productPlanId, @Param("storehouseId") Long storehouseId);

    @Select("select ifnull(sum(quantity), 0) quantity, ifnull(sum(inbound_quantity), 0) inboundQuantity from wms_product_plan_item where plan_id = #{orderId}")
    SummaryInboundQuantityDto summaryInbound(@Param("orderId") Long orderId);

    @Update("update wms_product_plan_item set inbound_quantity = #{newInboundQuantity} where id = #{productPlanItemId} and inbound_quantity = #{oldInboundQuantity}")
    int inbound(@Param("productPlanItemId") Long productPlanItemId, @Param("newInboundQuantity") BigDecimal newInboundQuantity, @Param("oldInboundQuantity") BigDecimal oldInboundQuantity);

}