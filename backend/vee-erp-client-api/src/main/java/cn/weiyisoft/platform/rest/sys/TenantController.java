package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.SessionHolder;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantDto;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Validated
@RestController
@RequestMapping("api/tenant")
@Api(value = "TenantController", tags = "TenantController", description = "租户模块")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @IgnoreAuth
    @GetMapping(value = "/tenantList")
    @ApiOperation("查询租户")
    public Result<PageInfo<TenantDto>> tenantList(
            @Validated PageParameter pageParameter,
            @ApiParam(name="searchText", value = "搜索关键字") @RequestParam(required = false) String searchText

    ) {

        TenantQueryDto tenantQueryDto = TenantQueryDto.builder().searchText(searchText).build();

        PageInfo<TenantDto> tenantPageInfo = new PageInfo<>(this.tenantService.list(tenantQueryDto, pageParameter));
        return R.success(tenantPageInfo);
    }


    @IgnoreAuth
    @GetMapping(value = "/tenantInfo")
    @ApiOperation("商户信息")
    public Result<TenantDto> tenantInfo(
            @ApiParam(name="tenantId", value = "商户id") @NotNull(message = "商户id不允许不空") @RequestParam Long tenantId

    ) {

        TenantDto tenantDto = this.tenantService.tenantInfo(tenantId);
        return R.success(tenantDto);
    }



}