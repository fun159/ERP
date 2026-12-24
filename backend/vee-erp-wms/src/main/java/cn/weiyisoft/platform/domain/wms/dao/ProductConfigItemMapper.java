package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-26
*/
@Mapper
public interface ProductConfigItemMapper extends CommonMapper<ProductConfigItem> {

    List<ProductConfigItemDto> list(ProductConfigItemQueryDto productConfigItemQueryDto);

    @Delete("delete from wms_product_config_item where config_id = #{configId}")
    void deleteByConfigId(@Param("configId") Long configId);

    @Select("select * from wms_product_config_item where config_id = #{configId}")
    List<ProductConfigItemDto> findListByConfigId(@Param("configId") Long configId);

    @Select("select ci.*, p.name goods_name from wms_product_config_item ci left join wms_product_config c on c.id = ci.config_id left join wms_spu p on p.id = ci.spu_id where c.sku_sn=#{skuSn}")
    List<ProductConfigItemDto> findConfigBySkuSn(@Param("skuSn") String skuSn);
}