package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.MenuDto;
import cn.weiyisoft.platform.domain.sys.entity.Menu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;
import java.util.Set;


/**
* @author lai
* @date 2019-03-29
*/
@Mapper
public interface MenuMapper extends CommonMapper<Menu> {

    @Select("select distinct m.* from  sys_menu m, sys_role_menu rm, sys_role_user ur where m.id = rm.menu_id and ur.role_id = rm.role_id and ur.user_id = #{userId} and (m.type in (0,1) OR (m.component is not NULL and m.component <> '' )) order by m.sort_by asc, m.id asc")
    List<MenuDto> findByUserId(@Param("userId") Long userId);

    @Select("select distinct m.* from sys_menu m, sys_role_menu rm where m.id = rm.menu_id and rm.role_id = #{roleId} and m.type <> 2 order by m.sort_by asc, m.id")
    Set<Menu> findByRoleId(@Param("roleId") Long roleId);

    @Select("select distinct m.* from sys_menu m, sys_role_menu rm where m.id = rm.menu_id and rm.role_id = #{roleId} order by m.sort_by asc, m.id")
    Set<Menu> findByRoleIdIncludeBtn(@Param("roleId") Long roleId);

    List<MenuDto> findList(Map<String, Object> parameters);

}