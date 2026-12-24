package cn.weiyisoft.platform.rest.sys;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantEditDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantQueryDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuEditDto;
import cn.weiyisoft.platform.domain.sys.service.TenantMenuService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantDto;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/tenant")
@Api(value = "TenantController", tags = "TenantController", description = "租户模块")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @Autowired
    private TenantMenuService tenantMenuService;


    @AdminLog("查询租户")
    @GetMapping(value = "/tenantList")
    @ApiOperation("查询租户")
//    @RequiresPermissions(value = {"ADMIN", "TENANT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<TenantDto>> tenantList(
        @Validated PageParameter pageParameter,
        @Validated TenantQueryDto tenantQueryDto
    ) {

        PageInfo<TenantDto> tenantPageInfo = new PageInfo<>(this.tenantService.list(tenantQueryDto, pageParameter));
        return R.success(tenantPageInfo);
    }

    @AdminLog("新增租户")
    @PostMapping(value = "/add")
    @ApiOperation("新增租户")
    @RequiresPermissions(value = {"ADMIN", "TENANT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody TenantEditDto tenantEditDto){
        if (Objects.nonNull(tenantEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Tenant tenant = tenantEditDto.convertTo();
        tenant.setCreateTime(MyDateUtil.currentTimestamp());
        tenant.setCreateUserName(AdminSessionHolder.getUserName());
        tenant.setFirstPinyin(PinyinUtil.getAllFirstLetter(tenant.getName()));
        tenant.setFullPinyin(PinyinUtil.getPinYin(tenant.getName()));

        this.tenantService.save(tenant);

        return R.success();
    }

    @AdminLog("修改租户")
    @PutMapping(value = "/edit")
    @ApiOperation("修改租户")
    @RequiresPermissions(value = {"ADMIN", "TENANT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody TenantEditDto tenantEditDto){
        if (Objects.isNull(tenantEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Tenant tenant = tenantEditDto.convertTo();
        tenant.setUpdateTime(MyDateUtil.currentTimestamp());
        tenant.setUpdateUserName(AdminSessionHolder.getUserName());
        tenant.setFirstPinyin(PinyinUtil.getAllFirstLetter(tenant.getName()));
        tenant.setFullPinyin(PinyinUtil.getPinYin(tenant.getName()));
        tenantService.update(tenant);
        return R.success();
    }

    @AdminLog("批量删除租户")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除租户")
    @RequiresPermissions(value = {"ADMIN", "TENANT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        tenantService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除租户")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除租户")
    @RequiresPermissions(value = {"ADMIN", "TENANT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "租户id", required = true, example = "1") @NotNull(message = "租户id不允许为空") @RequestParam Long id){
        tenantService.logicalDeleteById(id);
        return R.success();
    }


    @RequiresPermissions(value = {"ADMIN",  "TENANT_EDIT", "TENANT_ADD"}, logical = Logical.OR)
    @AdminLog("设置商户菜单")
    @PutMapping(value = "/saveOrUpdateMenu")
    @ApiOperation("设置商户菜单")
    public Result<String> saveOrUpdateMenu(@Valid @RequestBody TenantMenuEditDto tenantMenuEditDto){

        this.tenantMenuService.saveMenu(tenantMenuEditDto);
        return R.success();
    }
}