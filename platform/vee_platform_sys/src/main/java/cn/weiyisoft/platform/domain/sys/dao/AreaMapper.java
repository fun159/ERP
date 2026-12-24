package cn.weiyisoft.platform.domain.sys.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaDto;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaQueryDto;
import  cn.weiyisoft.platform.domain.sys.entity.Area;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-05-25
*/
@Mapper
public interface AreaMapper extends CommonMapper<Area> {

    List<AreaDto> list(AreaQueryDto areaQueryDto);

}