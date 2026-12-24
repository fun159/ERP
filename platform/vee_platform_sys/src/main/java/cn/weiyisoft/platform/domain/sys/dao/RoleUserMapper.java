package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.entity.RoleUser;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2019-06-14
*/
@Mapper
public interface RoleUserMapper extends CommonMapper<RoleUser> {
    @Delete("delete from sys_role_user where user_id = #{userId}")
    void untieRole(@Param("userId") Long userId);

    @Select("select distinct ru.user_id from sys_role_user ru, sys_role_menu rm, sys_menu m where ru.role_id = rm.role_id and rm.menu_id = m.id  and m.permission = #{permission} and ru.tenant_id = #{tenantId}")
    List<Long> findUsersByPermission(@Param("permission") String permission, @Param("tenantId") Long tenantId);

    @Delete("delete from sys_role_user where user_id = #{userId}")
    void deleteByUserId(@Param("userId") Long userId);


    int findByUserIdAndPermission(@Param("userId") Long userId,@Param("permission") String permission);
}