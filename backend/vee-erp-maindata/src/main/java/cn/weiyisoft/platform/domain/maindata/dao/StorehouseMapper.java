package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-19
*/
@Mapper
public interface StorehouseMapper extends CommonMapper<Storehouse> {

    List<StorehouseDto> list(StorehouseQueryDto storehouseQueryDto);

}