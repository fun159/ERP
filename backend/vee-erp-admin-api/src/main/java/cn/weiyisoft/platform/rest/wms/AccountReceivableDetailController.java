package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivableDetail;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.AccountReceivableDetailService;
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
* @date 2020-03-18
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/accountReceivableDetail")
@Api(value = "AccountReceivableDetailController", tags = "AccountReceivableDetailController", description = "应收明细模块")
public class AccountReceivableDetailController {

    @Autowired
    private AccountReceivableDetailService accountReceivableDetailService;


    @AdminLog("查询应收明细")
    @GetMapping(value = "/accountReceivableDetailList")
    @ApiOperation("查询应收明细")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTRECEIVABLE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AccountReceivableDetailDto>> accountReceivableDetailList(
        @Validated PageParameter pageParameter,
        @Validated AccountReceivableDetailQueryDto accountReceivableDetailQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            accountReceivableDetailQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AccountReceivableDetailDto> accountReceivableDetailPageInfo = new PageInfo<>(this.accountReceivableDetailService.list(accountReceivableDetailQueryDto, pageParameter));
        return R.success(accountReceivableDetailPageInfo);
    }

    @AdminLog("调账")
    @PostMapping(value = "/adjust")
    @ApiOperation("调账")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTPAYABLE_SELECT"}, logical = Logical.OR)
    public Result<String> adjust(
            @ApiParam(name="id", value = "应收明细id", required = true, example = "1") @NotNull(message = "应收明细不允许为空") @RequestParam Long id,
            @ApiParam(name = "adjustAmount", value = "调账金额", required = true, example = "1") @NotNull(message = "调账金额不允许为空") @RequestParam BigDecimal adjustAmount
    ) {
        this.accountReceivableDetailService.adjust(id, adjustAmount);

        return R.success();
    }


}