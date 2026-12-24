package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.SpuAttribute;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-22
*/
@Mapper
public interface SpuAttributeMapper extends CommonMapper<SpuAttribute> {

    List<SpuAttributeDto> list(SpuAttributeQueryDto spuAttributeQueryDto);

    @Delete("delete from wms_spu_attribute where spu_id = #{spuId}")
    void deleteBySpuId(@Param("spuId") Long spuId);

}