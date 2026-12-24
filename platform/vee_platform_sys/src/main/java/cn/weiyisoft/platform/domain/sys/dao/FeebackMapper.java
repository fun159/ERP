package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.FeebackDto;
import cn.weiyisoft.platform.domain.sys.entity.Feeback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2019-11-06
*/
@Mapper
public interface FeebackMapper extends CommonMapper<Feeback> {

    List<FeebackDto> list(Map<String, Object> parameters);

    @Select("select * from sys_feeback where user_id = #{userId}")
    List<FeebackDto> findMyFeeback(Long userId);
}