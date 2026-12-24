package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;


/**
* @author lai
* @date 2020-04-28
*/
@Mapper
public interface TenantMenuMapper extends CommonMapper<TenantMenu> {

    List<TenantMenuDto> list(TenantMenuQueryDto tenantMenuQueryDto);

    @Delete("delete from sys_tenant_menu where tenant_id = #{tenantId}")
    void deleteByTenantId(@Param("tenantId") Long tenantId);

    @Select("select distinct menu_id from sys_tenant_menu where tenant_id = #{tenantId}")
    Set<Long> findMenuIdsByTenantId(@Param("tenantId") Long tenantId);
}