package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountQueryDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountSummaryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.orm.hibernate5.SessionHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/capitalAccount")
@Api(value = "CapitalAccountController", tags = "CapitalAccountController", description = "资金账户模块")
public class CapitalAccountController {

    @Autowired
    private CapitalAccountService capitalAccountService;


    @AdminLog("查询资金账户")
    @GetMapping(value = "/capitalAccountList")
    @ApiOperation("查询资金账户")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNT_SELECT", "SALESORDER_SELECT", "PURCHASEORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CapitalAccountDto>> capitalAccountList(
        @Validated PageParameter pageParameter,
        @Validated CapitalAccountQueryDto capitalAccountQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            capitalAccountQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<CapitalAccountDto> capitalAccountPageInfo = new PageInfo<>(this.capitalAccountService.list(capitalAccountQueryDto, pageParameter));
        return R.success(capitalAccountPageInfo);
    }

    @AdminLog("新增资金账户")
    @PostMapping(value = "/add")
    @ApiOperation("新增资金账户")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CapitalAccountEditDto capitalAccountEditDto){
        if (Objects.nonNull(capitalAccountEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        CapitalAccount capitalAccount = capitalAccountEditDto.convertTo();
        capitalAccount.setCreateTime(MyDateUtil.currentTimestamp());
        capitalAccount.setCreateUserName(AdminSessionHolder.getUserName());
        capitalAccount.setFirstPinyin(PinyinUtil.getAllFirstLetter(capitalAccount.getName()));
        capitalAccount.setFullPinyin(PinyinUtil.getPinYin(capitalAccount.getName()));
        capitalAccount.setTenantId(AdminSessionHolder.getTenantId());

        this.capitalAccountService.save(capitalAccount);

        return R.success();
    }

    @AdminLog("修改资金账户")
    @PutMapping(value = "/edit")
    @ApiOperation("修改资金账户")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CapitalAccountEditDto capitalAccountEditDto){
        if (Objects.isNull(capitalAccountEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        CapitalAccount capitalAccount = capitalAccountEditDto.convertTo();
        capitalAccount.setUpdateTime(MyDateUtil.currentTimestamp());
        capitalAccount.setUpdateUserName(AdminSessionHolder.getUserName());
        capitalAccount.setFirstPinyin(PinyinUtil.getAllFirstLetter(capitalAccount.getName()));
        capitalAccount.setFullPinyin(PinyinUtil.getPinYin(capitalAccount.getName()));
        capitalAccountService.update(capitalAccount);
        return R.success();
    }

    @AdminLog("批量删除资金账户")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除资金账户")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        capitalAccountService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除资金账户")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除资金账户")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "资金账户id", required = true, example = "1") @NotNull(message = "资金账户id不允许为空") @RequestParam Long id){
        capitalAccountService.logicalDeleteById(id);
        return R.success();
    }


    @ApiOperation("查询资金账户信息")
    @GetMapping(value = "/capitalAccountSummary")
    public Result<CapitalAccountSummaryDto> capitalAccountSummary(){
        CapitalAccountSummaryDto capitalAccountSummaryDto = this.capitalAccountService.summary(AdminSessionHolder.getTenantId());
        return R.success(capitalAccountSummaryDto);

    }
}