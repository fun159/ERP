package cn.weiyisoft.platform.rest.sys;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptEditDto;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import com.google.common.collect.ImmutableMap;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.*;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/dept")
@Api(value = "DeptController", tags = "DeptController", description = "部门模块")
public class DeptController {

    @Autowired
    private DeptService deptService;


    @GetMapping(value = "/deptList")
    @ApiOperation("组织架构")
    public Result<List<DeptDto>> deptList() {

        DeptQueryDto deptQueryDto = DeptQueryDto.builder().build();
        if (!AdminSessionHolder.isSuperTenant()) {
            deptQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        List<DeptDto> deptList = this.deptService.list(deptQueryDto);

        return R.success(deptList);
    }


    @AdminLog("部门树")
    @GetMapping(value = "/tree")
    @ApiOperation("部门树")
//    @RequiresPermissions(value = {"ADMIN", "DEPT_SELECT"}, logical = Logical.OR)
    public Result<Map<String, Set<DeptDto>>> tree(
        @Validated DeptQueryDto deptQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            deptQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        List<DeptDto> deptList = this.deptService.list(deptQueryDto);

        Set<DeptDto> deptTree = this.deptService.buildTree(deptList);


        return R.success(ImmutableMap.of("list", deptTree));
    }

    @AdminLog("新增部门")
    @PostMapping(value = "/add")
    @ApiOperation("新增部门")
    @RequiresPermissions(value = {"ADMIN", "DEPT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody DeptEditDto deptEditDto){
        if (Objects.nonNull(deptEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Dept dept = deptEditDto.convertTo();
        dept.setCreateTime(MyDateUtil.currentTimestamp());
        dept.setCreateUserName(AdminSessionHolder.getUserName());
        dept.setFirstPinyin(PinyinUtil.getAllFirstLetter(dept.getName()));
        dept.setFullPinyin(PinyinUtil.getPinYin(dept.getName()));
        dept.setTenantId(AdminSessionHolder.getTenantId());

        // 校验名称是否已存在
        List<Dept> depts = this.deptService.findByTenantIdAndName(deptEditDto.getName(), AdminSessionHolder.getTenantId());
        if (CollectionUtils.isNotEmpty(depts)) {
            throw new BusException("该名称已存在，请重新输入");
        }
        try {
            RetryUtil.retry(() -> this.deptService.create(dept), 3, 1, 10);
        } catch (Exception e) {
            throw new BusException("保存失败");
        }

        return R.success();
    }

    @AdminLog("修改部门")
    @PutMapping(value = "/edit")
    @ApiOperation("修改部门")
    @RequiresPermissions(value = {"ADMIN", "DEPT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody DeptEditDto deptEditDto){
        if (Objects.isNull(deptEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Dept dept = deptEditDto.convertTo();
        dept.setUpdateTime(MyDateUtil.currentTimestamp());
        dept.setUpdateUserName(AdminSessionHolder.getUserName());
        dept.setFirstPinyin(PinyinUtil.getAllFirstLetter(dept.getName()));
        dept.setFullPinyin(PinyinUtil.getPinYin(dept.getName()));
        // 校验名称是否已存在
        List<Dept> depts = this.deptService.findByTenantIdAndName(deptEditDto.getName(), AdminSessionHolder.getTenantId());
        if (CollectionUtils.isNotEmpty(depts)) {
            if (depts.size() >= 2) {
                throw new BusException("该名称已存在，请重新输入");
            } else if (!Objects.equals(depts.get(0).getId(), dept.getId())) {
                throw new BusException("该名称已存在，请重新输入");
            }

        }

        try {
            RetryUtil.retry(() -> this.deptService.modify(dept), 3, 1, 10);
        } catch (Exception e) {
            throw new BusException("更新失败");
        }
        return R.success();
    }

    @AdminLog("批量删除部门")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除部门")
    @RequiresPermissions(value = {"ADMIN", "DEPT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        deptService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除部门")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除部门")
    @RequiresPermissions(value = {"ADMIN", "DEPT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "部门id", required = true, example = "1") @NotNull(message = "部门id不允许为空") @RequestParam Long id){
        deptService.logicalDeleteById(id);
        return R.success();
    }


    @GetMapping(value = "/deptBylevelList")
    @ApiOperation("查找组织机构下属分公司")
    public Result<List<DeptDto>> deptBylevelList() {
        DeptQueryDto deptQueryDto = DeptQueryDto.builder().build();
        deptQueryDto.setLevel(2); //二级组织
        deptQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        List<DeptDto> deptList = this.deptService.list(deptQueryDto);
        return R.success(deptList);
    }

}
