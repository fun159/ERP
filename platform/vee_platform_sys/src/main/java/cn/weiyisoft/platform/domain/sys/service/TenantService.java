package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dao.TenantMapper;
import cn.weiyisoft.platform.domain.sys.dto.tenant.CentreReportTenantDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantEditDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.*;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Service
@Transactional
public class TenantService extends AbstractService<Tenant> {
    @Autowired
    private TenantMapper tenantMapper;

    @Autowired
    private TenantMenuService tenantMenuService;

    @Autowired
    private DeptService deptService;

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleUserService roleUserService;

    @Autowired
    private RoleMenuService roleMenuService;







    @Transactional(readOnly = true)
    public List<TenantDto> list(TenantQueryDto tenantQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        List<TenantDto> list = this.tenantMapper.list(tenantQueryDto);
        list.forEach(item -> {
            item.setMenuIdSet(tenantMenuService.findMenuIdsByTenantId(item.getId()));
        });

        return list;
    }

    @Transactional(readOnly = true)
    public List<TenantDto> list(TenantQueryDto tenantQueryDto) {
        return this.tenantMapper.list(tenantQueryDto);
    }

    public void create(Tenant tenant, TenantEditDto tenantEditDto) {
        this.save(tenant);

        // 创建公司及部门
        Dept dept = this.deptService.creatCompany(tenant);





        // 创建用户
        User user = this.userService.createAdmin(tenant, tenantEditDto, dept.getId());

        // 创建角色
        Role role = this.roleService.createAdminRole(tenant);


        // 关联用户角色
        RoleUser roleUser = new RoleUser();
        roleUser.setRoleId(role.getId());
        roleUser.setTenantId(tenant.getId());
        roleUser.setUserId(user.getId());
        this.roleUserService.save(roleUser);
        // 商户权限关联
        this.tenantMenuService.initTenantMenus(tenant);

        // 关联角色与权限

        this.roleMenuService.initAdminPermission(role);








    }

    public Tenant findByMobile(String mobile) {
        // @todo 暂时用不到该方法

        return null;
    }

    public TenantDto tenantInfo(Long tenantId) {

        Tenant tenant = this.findById(tenantId);
        if (Objects.isNull(tenant)) {
            throw new BusException("商户不存在");
        }
        return TenantDto.convertFrom(tenant);
    }


    public Integer tenantCount(){
        return this.tenantMapper.tenantCount();
    }

    public List<CentreReportTenantDto> monthlyTenantQuantity(){
        return this.tenantMapper.monthlyTenantQuantity();
    }

    public CentreReportTenantDto tenantCountMonth(String  date){
        return this.tenantMapper.tenantCountMonth(date);
    }
}