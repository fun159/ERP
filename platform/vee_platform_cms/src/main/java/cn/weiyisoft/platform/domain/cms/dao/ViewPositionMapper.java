package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.ViewPosition;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-07
*/
@Mapper
public interface ViewPositionMapper extends CommonMapper<ViewPosition> {

    List<ViewPositionDto> list(ViewPositionQueryDto viewPositionQueryDto);

}