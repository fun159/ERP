package ${package}.rest.${moduleName};

<#if isPinyin>
import cn.hutool.core.util.PinyinUtil;
</#if>
import ${package}.aop.log.AdminLog;
import ${package}.base.util.ParameterUtil;
import ${package}.aop.security.AdminSessionHolder;
import ${package}.base.core.parameter.PageParameter;
import ${package}.base.util.MyDateUtil;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}EditDto;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}QueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import ${package}.base.core.result.R;
import ${package}.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import ${package}.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}Dto;
import ${package}.domain.${moduleName}.entity.${className};
import org.apache.shiro.authz.annotation.Logical;
import ${package}.domain.${moduleName}.service.${className}Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
* @author ${author}
* @date ${date}
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/${changeClassName}")
@Api(value = "${className}Controller", tags = "${className}Controller", description = "${tableNameCn}模块")
public class ${className}Controller {

    @Autowired
    private ${className}Service ${changeClassName}Service;


    @AdminLog("查询${tableNameCn}")
    @GetMapping(value = "/${changeClassName}List")
    @ApiOperation("查询${tableNameCn}")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<${className}Dto>> ${changeClassName}List(
        @Validated PageParameter pageParameter,
        @Validated ${className}QueryDto ${changeClassName}QueryDto
    ) {
    <#if hasTenant>
        if (!AdminSessionHolder.isSuperTenant()) {
            ${changeClassName}QueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }
    </#if>

        PageInfo<${className}Dto> ${changeClassName}PageInfo = new PageInfo<>(this.${changeClassName}Service.list(${changeClassName}QueryDto, pageParameter));
        return R.success(${changeClassName}PageInfo);
    }

    @AdminLog("${tableNameCn}详情信息")
    @GetMapping(value = "/${changeClassName}Info")
    @ApiOperation("${tableNameCn}详情信息")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_SELECT"}, logical = Logical.OR)
    public Result<${className}Dto> ${changeClassName}Info(
            @ApiParam(name="id", value = "${tableNameCn}id", required = true, example = "1") @NotNull(message = "${tableNameCn}id不允许为空") @RequestParam Long id
    ) {
        ${className}Dto ${changeClassName}Dto = this.${changeClassName}Service.${changeClassName}Info(id);
        return R.success(${changeClassName}Dto);
    }



    @AdminLog("新增${tableNameCn}")
    @PostMapping(value = "/add")
    @ApiOperation("新增${tableNameCn}")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody ${className}EditDto ${changeClassName}EditDto){
        if (Objects.nonNull(${changeClassName}EditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        ${className} ${changeClassName} = ${changeClassName}EditDto.convertTo();
<#if columns??>
    <#list columns as column>
        <#if column.changeColumnName == 'createTime'>
        ${changeClassName}.setCreateTime(MyDateUtil.currentTimestamp());
        </#if>
        <#if column.changeColumnName == 'createUserName'>
        ${changeClassName}.setCreateUserName(AdminSessionHolder.getUserName());
        </#if>
    </#list>
</#if>
<#if isPinyin>
        ${changeClassName}.setFirstPinyin(PinyinUtil.getAllFirstLetter(${changeClassName}.getName()));
        ${changeClassName}.setFullPinyin(PinyinUtil.getPinYin(${changeClassName}.getName()));
</#if>
<#if isPinyin>
        ${changeClassName}.setDeptId(AdminSessionHolder.getDeptId());
</#if>
<#if hasTenant>
        ${changeClassName}.setTenantId(AdminSessionHolder.getTenantId());
</#if>

        this.${changeClassName}Service.save(${changeClassName});

        return R.success();
    }

    @AdminLog("修改${tableNameCn}")
    @PutMapping(value = "/edit")
    @ApiOperation("修改${tableNameCn}")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ${className}EditDto ${changeClassName}EditDto){
        if (Objects.isNull(${changeClassName}EditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        ${className} ${changeClassName} = ${changeClassName}EditDto.convertTo();
<#if columns??>
    <#list columns as column>
        <#if column.changeColumnName == 'updateTime'>
        ${changeClassName}.setUpdateTime(MyDateUtil.currentTimestamp());
        </#if>
        <#if column.changeColumnName == 'updateUserName'>
        ${changeClassName}.setUpdateUserName(AdminSessionHolder.getUserName());
        </#if>
    </#list>
</#if>
<#if isPinyin>
        ${changeClassName}.setFirstPinyin(PinyinUtil.getAllFirstLetter(${changeClassName}.getName()));
        ${changeClassName}.setFullPinyin(PinyinUtil.getPinYin(${changeClassName}.getName()));
</#if>
        <#if hasTenant>
        ${changeClassName}.setTenantId(AdminSessionHolder.getTenantId());
        </#if>
        ${changeClassName}Service.update(${changeClassName});
        return R.success();
    }

    @AdminLog("批量删除${tableNameCn}")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除${tableNameCn}")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
    <#if isDel>
        ${changeClassName}Service.logicalDeleteByIds(ids);
    <#else >
        ${changeClassName}Service.deleteByIds(ids);
    </#if>
        return R.success();
    }

    @AdminLog("删除${tableNameCn}")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除${tableNameCn}")
    @RequiresPermissions(value = {"ADMIN", "${upperClassName}_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "${tableNameCn}id", required = true, example = "1") @NotNull(message = "${tableNameCn}id不允许为空") @RequestParam Long id){
    <#if isDel>
        ${changeClassName}Service.logicalDeleteById(id);
    <#else >
        ${changeClassName}Service.deleteById(id);
    </#if>
        return R.success();
    }
}