package cn.weiyisoft.platform.rest.sys;


import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.service.MenuService;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tk.mybatis.mapper.entity.Condition;
import tk.mybatis.mapper.entity.Example;

import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/role")
@Api(value = "RoleController", tags = "RoleController", description = "角色模块")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private MenuService menuService;


    @Autowired
    private RedisService redisService;

    @Autowired
    private TenantService tenantService;




    @GetMapping(value = "/all")
    @ApiOperation("全部角色")
    public Result<List<RoleDto>> all(){
        Condition condition = new Condition(Role.class);
        Example.Criteria criteria = condition.createCriteria();
        if (!AdminSessionHolder.isSuperAdmin()) {
            criteria.andNotEqualTo("name", "超级管理员");
            criteria.andEqualTo("tenantId", AdminSessionHolder.getTenantId());
        }

        List<Role> all = roleService.findByCondition(condition);

        return R.success(all.stream().map(RoleDto::convertFrom).collect(Collectors.toList()));
    }

    @GetMapping(value = "/roleList")
    @ApiOperation("查询角色")
    public Result<Page<RoleDto>> roleList(
            @ApiParam(name="name", value = "角色名称") @RequestParam(required = false) String name,
            @ApiParam(name="tenantId", value = "商户id") @RequestParam(required = false) Long tenantId,
            @Validated PageParameter pageParameter
    ){

        Condition condition = new Condition(Role.class);
        Example.Criteria criteria = condition.createCriteria();

        if (StringUtils.isNoneBlank(name)) {
            criteria.andLike("name", String.join("", name, "%"));
        }

        if (Objects.nonNull(tenantId)) {
            criteria.andEqualTo("tenantId", tenantId);
        }

        if (!AdminSessionHolder.isSuperTenant()) {
            criteria.andNotEqualTo("name", "超级管理员");
            criteria.andEqualTo("tenantId", AdminSessionHolder.getTenantId());
        }


        PageHelper.startPage(ParameterUtil.getPage(pageParameter), ParameterUtil.getSize(pageParameter), ParameterUtil.getSort(pageParameter));

        PageInfo<Role> rolePageInfo = new PageInfo<>(this.roleService.findByCondition(condition));
        Page<RoleDto> roleDtoPage = new Page<>();
        BeanUtils.copyProperties(rolePageInfo, roleDtoPage);

        roleDtoPage.setList(rolePageInfo.getList().stream().map(item->{
            RoleDto roleDto = RoleDto.convertFrom(item);
            roleDto.setMenus(this.menuService.findMenusByRoleIdIncludeBtn(item.getId()));
            Tenant tenant = this.tenantService.findById(item.getTenantId());

            roleDto.setTenantName(tenant.getName());
            return roleDto;
        }).collect(Collectors.toList()));


        return R.success(roleDtoPage);

    }



    /**
     * 获取单个role
     * @param id
     * @return
     */
    @GetMapping(value = "/get")
    @ApiOperation("获取单个role")
    public Result<RoleDto> getRoles(@ApiParam(name="id", value = "id", required = true) @NotNull(message = "id不允许为空")   Long id){
        Role role = this.roleService.findById(id);
        RoleDto roleDto = RoleDto.convertFrom(role);
        roleDto.setMenus(this.menuService.findMenusByRoleId(role.getId()));

        return R.success(roleDto);
    }


    @RequiresPermissions(value = {"ADMIN", "ROLE_CREATE"}, logical = Logical.OR)
    @AdminLog("新增角色")
    @PostMapping(value = "/add")
    @ApiOperation("新增角色")
    public Result<String> create(@Validated Role role){
        role.setCreateTime(new Timestamp(System.currentTimeMillis()));
        role.setTenantId(AdminSessionHolder.getTenantId());

        this.roleService.save(role);

        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN",  "ROLE_EDIT"}, logical = Logical.OR)
    @AdminLog("修改角色")
    @PutMapping(value = "/edit")
    @ApiOperation("修改角色")
    public Result<String> update(@Validated  Role role){
        if (role.getId() == null) {
            throw new BusException("id不允许为空");
        }

        roleService.update(role);
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN",  "ROLE_DELETE"}, logical = Logical.OR)
    @AdminLog("删除角色")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除角色")
    public Result<String> delete(@ApiParam(name="id", value = "id", required = true, example = "1") @NotNull(message = "id不允许为空") @RequestParam  Long id){
        roleService.deleteById(id);

        return R.success();
    }



    @RequiresPermissions(value = {"ADMIN",  "ROLE_EDIT"}, logical = Logical.OR)
    @AdminLog("修改角色菜单")
    @PutMapping(value = "/menu")
    @ApiOperation("修改角色菜单")
    public Result<String> updateMenu(RoleDto dto){
        String menusIds = dto.getMenusIds();
        if (StringUtils.isNoneBlank(menusIds)) {
            roleService.updateMenu(new Gson().fromJson(menusIds, new TypeToken<List<Long>>(){}.getType()), dto.getId(), AdminSessionHolder.getTenantId());
            this.redisService.evict("menu:*");

        }
        return R.success();
    }




}
