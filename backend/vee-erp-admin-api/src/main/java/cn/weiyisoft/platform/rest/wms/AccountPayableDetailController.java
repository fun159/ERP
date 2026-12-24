package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.AccountPayableDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/accountPayableDetail")
@Api(value = "AccountPayableDetailController", tags = "AccountPayableDetailController", description = "应付明细模块")
public class AccountPayableDetailController {

    @Autowired
    private AccountPayableDetailService accountPayableDetailService;


    @AdminLog("查询应付明细")
    @GetMapping(value = "/accountPayableDetailList")
    @ApiOperation("查询应付明细")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTPAYABLE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AccountPayableDetailDto>> accountPayableDetailList(
        @Validated PageParameter pageParameter,
        @Validated AccountPayableDetailQueryDto accountPayableDetailQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            accountPayableDetailQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AccountPayableDetailDto> accountPayableDetailPageInfo = new PageInfo<>(this.accountPayableDetailService.list(accountPayableDetailQueryDto, pageParameter));
        return R.success(accountPayableDetailPageInfo);
    }

    @AdminLog("调账")
    @PostMapping(value = "/adjust")
    @ApiOperation("调账")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTPAYABLE_SELECT"}, logical = Logical.OR)
    public Result<String> adjust(
            @ApiParam(name="id", value = "应付明细id", required = true, example = "1") @NotNull(message = "应付明细不允许为空") @RequestParam Long id,
            @ApiParam(name = "adjustAmount", value = "调账金额", required = true, example = "1") @NotNull(message = "调账金额不允许为空") @RequestParam BigDecimal adjustAmount
    ) {
        this.accountPayableDetailService.adjust(id, adjustAmount);

        return R.success();
    }

}