package cn.weiyisoft.platform.domain.wms.dao;

import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanResultDto;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ProductPlanResultMapper {
    @Select("select product_plan_item_id as productPlanItemId, actual_quantity as actualQuantity, "
            + "qualified_quantity as qualifiedQuantity, rejected_quantity as rejectedQuantity, remark "
            + "from wms_product_plan_result where product_plan_item_id = #{id}")
    ProductPlanResultDto findByItemId(@Param("id") Long id);

    @Insert("insert into wms_product_plan_result "
            + "(product_plan_item_id, actual_quantity, qualified_quantity, rejected_quantity, remark) "
            + "values (#{productPlanItemId}, #{actualQuantity}, #{qualifiedQuantity}, #{rejectedQuantity}, #{remark}) "
            + "on duplicate key update actual_quantity = #{actualQuantity}, qualified_quantity = #{qualifiedQuantity}, "
            + "rejected_quantity = #{rejectedQuantity}, remark = #{remark}")
    void save(ProductPlanResultDto result);
}
