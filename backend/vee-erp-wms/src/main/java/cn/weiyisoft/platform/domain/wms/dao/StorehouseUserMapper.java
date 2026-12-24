package cn.weiyisoft.platform.domain.wms.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.entity.StorehouseUser;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-15 09:30
 **/
@Mapper
public interface StorehouseUserMapper extends CommonMapper<StorehouseUser> {

    @Delete("delete from wms_storehouse_user where storehouse_id=#{storehouseId}")
    void deleteByStorehouseId(@Param("storehouseId") Long storehouseId);

    @Select("select user_id from wms_storehouse_user where storehouse_id=#{storehouseId}")
    List<Long> getStorehouseUserByStorehouseId(@Param("storehouseId") Long storehouseId);

}
