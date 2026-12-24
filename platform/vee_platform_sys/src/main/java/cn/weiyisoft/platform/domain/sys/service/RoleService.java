package cn.weiyisoft.platform.domain.sys.service;


import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dao.RoleMapper;
import cn.weiyisoft.platform.domain.sys.dao.RoleMenuMapper;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.RoleMenu;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2019-03-28
*/
@Transactional
@Service
public class RoleService extends AbstractService<Role> {
    @Autowired
    private RoleMapper roleMapper;


    @Autowired
    private RoleMenuMapper rolesMenusMapper;

    public void untiedMenu(Long menuId) {
        this.roleMapper.untiedMenu(menuId);
    }

    public Integer findMinLevelByUserId(Long userId) {

        return this.roleMapper.findMinLevelByUserId(userId);
    }

    public List<Role> findByUserId(Long userId) {

        return this.roleMapper.findByUserId(userId);
    }


    public void updateMenu(List<Long> menusIds, Long roleId, Long tenantId) {
        // 先删除，再插入
        this.rolesMenusMapper.deleteByRoleId(roleId);

        List<RoleMenu> rms = menusIds.stream().map(mid -> {
            RoleMenu rm = new RoleMenu();
            rm.setMenuId(mid);
            rm.setRoleId(roleId);
            rm.setTenantId(tenantId);
            return rm;
        }).collect(Collectors.toList());

        this.rolesMenusMapper.insertList(rms);


    }

    public List<RoleDto> searchRoleList(String searchText, Long tenantId) {

        return this.roleMapper.searchRoleList(searchText, tenantId);
    }

    public boolean isBoss(Long userId) {

        int count = this.roleMapper.bossLevelCount(userId);
        return count > 0;
    }

    public Role createAdminRole(Tenant tenant) {
        Role role = new Role();
        role.setName("管理员");
        role.setRemark("系统管理员");
        role.setCreateTime(MyDateUtil.currentTimestamp());
        role.setTenantId(tenant.getId());
        role.setLevel(2);
        role.setIsReadonly(YesOrNo.YES.getYesOrNoInt());



        this.save(role);
        return role;

    }
}