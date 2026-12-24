package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandDto;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-18
*/
@Mapper
public interface BrandMapper extends CommonMapper<Brand> {

    List<BrandDto> list(BrandQueryDto brandQueryDto);

}