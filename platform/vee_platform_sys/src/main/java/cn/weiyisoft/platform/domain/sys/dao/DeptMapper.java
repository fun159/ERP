package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2020-02-17
*/
@Mapper
public interface DeptMapper extends CommonMapper<Dept> {

    List<DeptDto> list(DeptQueryDto deptQueryDto);

    @Select("select * from sys_dept where name=#{name} and tenant_id=#{tenantId} and is_deleted=0")
    List<Dept> findByTenantIdAndName(@Param("name") String name, @Param("tenantId") Long tenantId);

    @Select("select max(code) from sys_dept where pid = #{pid}")
    Long maxChildrenCode(@Param("pid") Long pid);

    @Select("select * from sys_dept where code like concat(#{code},'%')")
    List<Dept> findChildrenByCode(@Param("code") String code);
}