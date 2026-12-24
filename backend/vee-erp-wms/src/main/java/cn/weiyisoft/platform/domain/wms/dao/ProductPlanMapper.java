package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-28
*/
@Mapper
public interface ProductPlanMapper extends CommonMapper<ProductPlan> {
    @Select("select * from wms_product_plan where id = #{id} for update")
    ProductPlan lockById(@Param("id") Long id);


    List<ProductPlanDto> list(ProductPlanQueryDto productPlanQueryDto);

    @Select("select * from wms_product_plan where order_sn = #{orderSn}")
    ProductPlan findByOrderSn(@Param("orderSn") String orderSn);
}