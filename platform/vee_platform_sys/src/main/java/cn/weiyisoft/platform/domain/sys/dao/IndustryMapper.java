package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryDto;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Industry;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-17
*/
@Mapper
public interface IndustryMapper extends CommonMapper<Industry> {

    List<IndustryDto> list(IndustryQueryDto industryQueryDto);

}