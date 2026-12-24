package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableEditDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.AccountPayableService;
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
* @date 2020-03-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/accountPayable")
@Api(value = "AccountPayableController", tags = "AccountPayableController", description = "应付模块")
public class AccountPayableController {

    @Autowired
    private AccountPayableService accountPayableService;


    @AdminLog("查询应付")
    @GetMapping(value = "/accountPayableList")
    @ApiOperation("查询应付")
    @RequiresPermissions(value = {"ADMIN", "ACCOUNTPAYABLE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AccountPayableDto>> accountPayableList(
        @Validated PageParameter pageParameter,
        @Validated AccountPayableQueryDto accountPayableQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            accountPayableQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AccountPayableDto> accountPayablePageInfo = new PageInfo<>(this.accountPayableService.list(accountPayableQueryDto, pageParameter));
        return R.success(accountPayablePageInfo);
    }




}