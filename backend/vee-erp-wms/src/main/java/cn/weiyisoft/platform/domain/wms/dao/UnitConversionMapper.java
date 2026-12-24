package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionDto;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.UnitConversion;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2021-02-23
*/
@Mapper
public interface UnitConversionMapper extends CommonMapper<UnitConversion> {

    List<UnitConversionDto> list(UnitConversionQueryDto unitConversionQueryDto);

}