package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableEditDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.AccountReceivableService;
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
* @author lai
* @date 2020-03-18
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/accountReceivable")
@Api(value = "AccountReceivableController", tags = "AccountReceivableController", description = "应收模块")
public class AccountReceivableController {

    @Autowired
    private AccountReceivableService accountReceivableService;


    @AdminLog("查询应收")
    @GetMapping(value = "/accountReceivableList")
    @ApiOperation("查询应收")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTRECEIVABLE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AccountReceivableDto>> accountReceivableList(
        @Validated PageParameter pageParameter,
        @Validated AccountReceivableQueryDto accountReceivableQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            accountReceivableQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AccountReceivableDto> accountReceivablePageInfo = new PageInfo<>(this.accountReceivableService.list(accountReceivableQueryDto, pageParameter));
        return R.success(accountReceivablePageInfo);
    }

    @AdminLog("应收详情信息")
    @GetMapping(value = "/accountReceivableInfo")
    @ApiOperation("应收详情信息")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTRECEIVABLE_SELECT"}, logical = Logical.OR)
    public Result<AccountReceivableDto> accountReceivableInfo(
            @ApiParam(name="id", value = "应收id", required = true, example = "1") @NotNull(message = "应收id不允许为空") @RequestParam Long id
    ) {
        AccountReceivableDto accountReceivableDto = this.accountReceivableService.accountReceivableInfo(id);
        return R.success(accountReceivableDto);
    }


}