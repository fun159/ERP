package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.user.UserDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;


/**
* @author lai
* @date 2019-04-01
*/
@Mapper
public interface UserMapper extends CommonMapper<User> {

    @Select("select distinct m.permission from sys_menu m, sys_role_menu rm, sys_role_user ur where  rm.role_id = ur.role_id and rm.menu_id = m.id and ur.user_id = #{id} and m.permission is not null AND m.permission != ''")
//    @Select("select p.* from sys_permission p, sys_role_permission rp, sys_role_user ur where  rp.role_id = ur.role_id and rp.permission_id = p.id and ur.user_id = #{id}")
    List<String> findPermissions(@Param("id") Long id);


    List<UserDto> findList(UserQueryDto userQueryDto);

    @Update("update sys_user set is_enabled = 1 where is_enabled = 3 and tenant_id = #{tenantId}")
    void approve(@Param("tenantId") Long tenantId);


    @Update("update sys_user set is_enabled = 4 where is_enabled = 3 and tenant_id = #{tenantId}")
    void deny(@Param("tenantId") Long tenantId);

    @Update("update sys_user set open_id = null where open_id = #{openId}")
    void removeOpenIdBinding(String openId);

    @Select("select * from sys_user where open_id = #{openId}")
    User getUserByOpenId(@Param("openId") String openId);


    List<Long> filterUserByDept(@Param("userIds") List<Long> userIds, @Param("deptCodeArr") List<String> deptCodeArr);

    @Select("select u.* from sys_user u , sys_role_user ru where u.id = ru.user_id and ru.role_id = #{roleId} and u.tenant_id =#{tenantId} and u.is_enabled = 1")
    List<UserDto> findListByRoleId(@Param("roleId") Long roleId,@Param("tenantId") Long tenantId);


    @Select("SELECT u.* FROM sys_role r LEFT JOIN sys_role_user ru on r.id=role_id  LEFT JOIN sys_user u on u.id=ru.user_id WHERE r.name=#{name}")
    List<UserDto> findListByRoleName(@Param("name") String name);

}
