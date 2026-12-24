package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;


/**
* @author lai
* @date 2020-02-19
*/
@Mapper
public interface UnitMapper extends CommonMapper<Unit> {

    List<UnitDto> list(UnitQueryDto unitQueryDto);

    @Update("delete from maindata_unit where tenant_id = #{tenantId}")
    void deleteByTenantId(@Param("tenantId") Long tenantId);
}