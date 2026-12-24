package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.Spu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-20
*/
@Mapper
public interface SpuMapper extends CommonMapper<Spu> {

    List<SpuDto> list(SpuQueryDto spuQueryDto);

    @Select("select * from wms_spu where goods_sn = #{goodsSn} and tenant_id = #{tenantId} and is_deleted = 0")
    List<Spu> findByGoodSn(@Param("goodsSn") String goodsSn, @Param("tenantId") Long tenantId);
}