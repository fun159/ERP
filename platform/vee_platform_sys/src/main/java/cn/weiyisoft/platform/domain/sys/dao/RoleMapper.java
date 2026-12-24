package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2019-03-28
*/
@Mapper
public interface RoleMapper extends CommonMapper<Role> {

    @Delete("delete from sys_role_menu where menu_id =#{menuId}")
    void untiedMenu(@Param("menuId") Long menuId);

    @Select("select min(r.level)  from sys_role r, sys_role_user ur where r.id = ur.role_id and ur.user_id = #{userId}")
    Integer findMinLevelByUserId(@Param("userId") Long userId);


    @Select("select r.* from sys_role r , sys_role_user ur where ur.role_id = r.id  and ur.user_id = #{userId}")
    List<Role> findByUserId(@Param("userId") Long userId);

    List<RoleDto> searchRoleList(String searchText, Long tenantId);

    @Select("select count(1) from sys_role r, sys_role_user ur where ur.role_id = r.id and ur.user_id = #{userId} and r.level = 1 ")
    int bossLevelCount(@Param("userId") Long userId);


}