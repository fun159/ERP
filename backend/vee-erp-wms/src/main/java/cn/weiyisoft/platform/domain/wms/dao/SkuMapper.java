package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.MinMaxPriceDto;
import  cn.weiyisoft.platform.domain.wms.entity.Sku;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-22
*/
@Mapper
public interface SkuMapper extends CommonMapper<Sku> {

    List<SkuDto> list(SkuQueryDto skuQueryDto);

    @Delete("delete from wms_sku where spu_id = #{spuId}")
    void deleteBySpuId(@Param("spuId") Long spuId);

    @Select("select min(retail_price) minPrice, max(retail_price) maxPrice from wms_sku where spu_id = #{spuId}")
    MinMaxPriceDto findMinMaxPrice(@Param("spuId") Long spuId);

    @Select("select * from wms_sku where barcode = #{barcode} and tenant_id = #{tenantId}")
    List<Sku> findByBarcode(@Param("barcode") String barcode, @Param("tenantId") Long tenantId);
}


