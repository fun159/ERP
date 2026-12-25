package cn.weiyisoft.platform.domain.wms.dao;

import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductInboundRequestDto;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

@Mapper
public interface ProductInboundRequestMapper {
    @Select("select r.id, p.id as productPlanId, p.order_sn as orderSn, "
            + "r.product_plan_item_id as productPlanItemId, r.quantity, "
            + "r.qualified_quantity as qualifiedQuantity, r.confirmed_at as confirmedAt "
            + "from wms_product_plan_inbound_request r "
            + "join wms_product_plan_item i on i.id = r.product_plan_item_id "
            + "join wms_product_plan p on p.id = i.plan_id "
            + "where r.product_plan_item_id = #{itemId} order by r.id desc limit 1")
    ProductInboundRequestDto latest(@Param("itemId") Long itemId);

    @Insert("insert into wms_product_plan_inbound_request "
            + "(product_plan_item_id, quantity, qualified_quantity, requested_by) "
            + "values (#{itemId}, #{quantity}, #{qualified}, #{userId})")
    void create(@Param("itemId") Long itemId, @Param("quantity") BigDecimal quantity,
                @Param("qualified") BigDecimal qualified, @Param("userId") Long userId);

    @Update("update wms_product_plan_inbound_request set confirmed_at = current_timestamp "
            + "where id = #{id} and confirmed_at is null")
    int confirm(@Param("id") Long id);
}
