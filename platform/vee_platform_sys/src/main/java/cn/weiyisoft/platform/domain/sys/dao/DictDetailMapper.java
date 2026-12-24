package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.DictDetailDto;
import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author laiWeixinMpHandler
* @date 2019-06-14
*/
@Mapper
public interface DictDetailMapper extends CommonMapper<DictDetail> {

    List<DictDetailDto> findDictDetailDtos(@Param("name") String name);

    @Delete("delete from sys_dict_detail where dict_id = #{dictId}")
    void deleteByDictId(@Param("dictId") Long dictId);

    @Select("select * from sys_dict_detail where dict_id = #{dictId} order by cast(value as UNSIGNED INTEGER) desc limit 1")
    DictDetail findMaxValueByDictId(@Param("dictId") Long dictId);
}