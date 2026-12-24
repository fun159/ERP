package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.DictDto;
import cn.weiyisoft.platform.domain.sys.entity.Dict;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
* @author lai
* @date 2019-06-14
*/
@Mapper
public interface DictMapper extends CommonMapper<Dict> {

    List<DictDto> findDictDtos(@Param("name") String name, @Param("remark") String remark, @Param("tenantId") Long tenantId);


}