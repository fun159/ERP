package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.SessionHolder;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import com.google.common.collect.ImmutableMap;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Set;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Validated
@RestController
@RequestMapping("api/dept")
@Api(value = "DeptController", tags = "DeptController", description = "部门模块")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @IgnoreAuth
    @GetMapping(value = "/deptList")
    @ApiOperation("组织架构")
    public Result<List<DeptDto>> deptList(
            @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId
    ) {

        DeptQueryDto deptQueryDto = DeptQueryDto.builder().tenantId(tenantId).build();

        List<DeptDto> deptList = this.deptService.list(deptQueryDto);

        return R.success(deptList);
    }

    @IgnoreAuth
    @GetMapping(value = "/findByParentId")
    @ApiOperation("根据父组织id获取下级组织")
    public Result<List<DeptDto>> findByParentId(
            @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId,
            @ApiParam(name="pid", value = "父组织id", required = true) @NotNull(message = "父组织id不允许为空") @RequestParam Long pid
    ) {

        DeptQueryDto deptQueryDto = DeptQueryDto.builder().pid(pid).tenantId(tenantId).build();

        List<DeptDto> deptList = this.deptService.list(deptQueryDto);

        return R.success(deptList);
    }



}