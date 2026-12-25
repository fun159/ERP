package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import  cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-28
*/
@Mapper
public interface ProductPlanMaterialMapper extends CommonMapper<ProductPlanMaterial> {

    List<ProductPlanMaterialDto> list(ProductPlanMaterialQueryDto productPlanMaterialQueryDto);

    List<ProductPlanMaterialDto> printlist(ProductPlanMaterialQueryDto productPlanMaterialQueryDto);


    @Delete("delete from wms_product_plan_material  where order_sn = #{orderSn}")
    void deleteByOrderSn(@Param("orderSn") String orderSn);

    @Update("update wms_product_plan_material set purchase_quantity = #{purchaseQuantity} where id = #{productPlanItemMaterialId}")
    void updateMaterial(@Param("productPlanItemMaterialId") Long productPlanItemId, @Param("purchaseQuantity") BigDecimal purchaseQuantity);


    @Update("update wms_product_plan_material set add_quantity = #{addQuantity} where id = #{productPlanItemMaterialId}")
    void updateAddQuantity(@Param("productPlanItemMaterialId") Long productPlanItemMaterialId, @Param("addQuantity") BigDecimal addQuantity);

    List<ProductPlanMaterialOutboundDto> waitForOutboundList(@Param("orderSn") String orderSn,@Param("storehouseId") Long storehouseId, @Param("tenantId") Long tenantId);

    @Update("update wms_product_plan_material set outbound_quantity = #{afterOutboundQuantity} where id = #{productPlanMaterialId} and outbound_quantity = #{outboundQuantity}")
    int outbound(@Param("productPlanMaterialId")Long productPlanMaterialId, @Param("afterOutboundQuantity")BigDecimal afterOutboundQuantity, @Param("outboundQuantity")BigDecimal outboundQuantity);

    @Select("select ifnull(sum(add_quantity), 0) quantity, ifnull(sum(outbound_quantity), 0) inboundQuantity from wms_product_plan_material where order_sn = #{orderSn} and tenant_id = #{tenantId}")
    SummaryInboundQuantityDto summaryOutbound(@Param("orderSn") String orderSn, @Param("tenantId") Long tenantId);
}