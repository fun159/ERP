package cn.weiyisoft.platform.domain.sys.service;

import cn.hutool.core.util.StrUtil;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.sys.dao.RoleUserMapper;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.RoleUser;
import cn.weiyisoft.platform.domain.sys.entity.User;
import com.google.common.collect.Lists;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2019-06-14
*/
@Transactional
@Service
public class RoleUserService extends AbstractService<RoleUser> {
    @Autowired
    private RoleUserMapper roleUserMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private DeptService deptService;



    /**
     * 查询所有某个权限的用户id
     *
     * @param permission
     * @param tenantId
     * @return
     */
    public List<Long> findUsersByPermission(String permission, Long tenantId) {
        return roleUserMapper.findUsersByPermission(permission, tenantId);
    }

    public List<Long> findUsersByPermission(String permission, Long tenantId, Long userId) {

        // 当前提交用户
        User user = this.userService.findById(userId);
        if (Objects.isNull(user)) {
            throw new BusException("当前用户不存在");
        }

        Long deptId = user.getDeptId();
        Dept dept = this.deptService.findById(deptId);
        if (Objects.isNull(dept)) {
            throw new BusException("用户所属部门不存在");
        }

        List<String> deptCodeList = Lists.newArrayList();

        String deptCode = dept.getCode();
        do {
            deptCodeList.add(deptCode);
            deptCode = deptCode.substring(0, deptCode.length() - 3);
        } while (StringUtils.isNotBlank(deptCode) && deptCode.length() >= 3);





        List<Long> userIds = roleUserMapper.findUsersByPermission(permission, tenantId);

        if (CollectionUtils.isEmpty(userIds)) {
            return Lists.newArrayList();
        }




        List<Long> filterUserIds = this.userService.filterUserByDept(userIds, deptCodeList);

        if (CollectionUtils.isNotEmpty(filterUserIds)) {
            Long id = filterUserIds.get(0);
            return Collections.singletonList(id);
        }


        return filterUserIds;
    }



    public void deleteByUserId(Long userId) {
        this.roleUserMapper.deleteByUserId(userId);
    }

    public boolean authPermission(Long userId, String permission) {
        int count = this.roleUserMapper.findByUserIdAndPermission(userId, permission);
        return count > 0;

    }


}