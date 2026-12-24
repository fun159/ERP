package cn.weiyisoft.platform.domain.cms.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.ColumnItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2020-03-07
*/
@Mapper
public interface ColumnItemMapper extends CommonMapper<ColumnItem> {

    List<ColumnItemDto> list(ColumnItemQueryDto columnItemQueryDto);

    
}