package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.entity.RoleMenu;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
* @author lai
* @date 2019-06-15
*/
@Mapper
public interface RoleMenuMapper extends CommonMapper<RoleMenu> {

    @Delete("delete from sys_role_menu where role_id = #{roleId}")
    void deleteByRoleId(@Param("roleId") Long roleId);

    @Delete("delete from sys_role_menu where tenant_id = #{tenantId}")
    void deleteByTenantId(Long tenantId);

}