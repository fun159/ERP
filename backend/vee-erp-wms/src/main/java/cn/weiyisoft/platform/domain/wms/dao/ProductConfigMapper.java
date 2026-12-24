package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-26
*/
@Mapper
public interface ProductConfigMapper extends CommonMapper<ProductConfig> {

    List<ProductConfigDto> list(ProductConfigQueryDto productConfigQueryDto);

}