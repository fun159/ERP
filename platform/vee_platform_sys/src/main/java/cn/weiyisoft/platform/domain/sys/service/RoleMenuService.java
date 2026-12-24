package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dao.RoleMenuMapper;
import cn.weiyisoft.platform.domain.sys.dao.TenantMenuMapper;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuEditDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.RoleMenu;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-04-28
*/
@Slf4j
@Service
@Transactional
public class RoleMenuService extends AbstractService<RoleMenu> {

    // 商户初始化权限
    public static List<Long> INIT_MENU_LIST = Arrays.asList(
            1L, 2L, 3L, 6L, 7L, 78L, 79L, 80L, 81L, 82L, 83L, 173L, 174L, 175L, 176L, 177L);

    @Autowired
    private RoleMenuMapper roleMenuMapper;



    public void deleteByTenantId(Long tenantId) {
        this.roleMenuMapper.deleteByTenantId(tenantId);
    }


    public void initAdminPermission(Role role) {
        List<RoleMenu> roleMenus = INIT_MENU_LIST.stream().map(item -> {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(item);
            roleMenu.setTenantId(role.getTenantId());
            roleMenu.setRoleId(role.getId());
            return roleMenu;
        }).collect(Collectors.toList());

        this.save(roleMenus);


    }
    public void initAdminPermission(Long tenantId, Long roleId, List<Long> menuList) {
        List<RoleMenu> roleMenus = menuList.stream().map(item -> {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(item);
            roleMenu.setTenantId(tenantId);
            roleMenu.setRoleId(roleId);
            return roleMenu;
        }).collect(Collectors.toList());

        this.save(roleMenus);


    }
}