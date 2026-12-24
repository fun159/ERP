package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeEditDto;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeDto;
import cn.weiyisoft.platform.domain.wms.entity.Income;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/income")
@Api(value = "IncomeController", tags = "IncomeController", description = "收入单模块")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;


    @AdminLog("查询收入单")
    @GetMapping(value = "/incomeList")
    @ApiOperation("查询收入单")
    @RequiresPermissions(value = {"ADMIN", "INCOME_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<IncomeDto>> incomeList(
        @Validated PageParameter pageParameter,
        @Validated IncomeQueryDto incomeQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            incomeQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<IncomeDto> incomePageInfo = new PageInfo<>(this.incomeService.list(incomeQueryDto, pageParameter));
        return R.success(incomePageInfo);
    }

    @AdminLog("收入单详情信息")
    @GetMapping(value = "/incomeInfo")
    @ApiOperation("收入单详情信息")
    @RequiresPermissions(value = {"ADMIN", "INCOME_SELECT"}, logical = Logical.OR)
    public Result<IncomeDto> incomeInfo(
            @ApiParam(name="id", value = "收入单id", required = true, example = "1") @NotNull(message = "收入单id不允许为空") @RequestParam Long id
    ) {
        IncomeDto incomeDto = this.incomeService.incomeInfo(id);
        return R.success(incomeDto);
    }



    @AdminLog("新增收入单")
    @PostMapping(value = "/add")
    @ApiOperation("新增收入单")
    @RequiresPermissions(value = {"ADMIN", "INCOME_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody IncomeEditDto incomeEditDto){
        if (Objects.nonNull(incomeEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Income income = incomeEditDto.convertTo();
        income.setCreateTime(MyDateUtil.currentTimestamp());
        income.setCreateUserName(AdminSessionHolder.getUserName());
        income.setTenantId(AdminSessionHolder.getTenantId());

        this.incomeService.save(income);

        return R.success();
    }

    @AdminLog("修改收入单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改收入单")
    @RequiresPermissions(value = {"ADMIN", "INCOME_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody IncomeEditDto incomeEditDto){
        if (Objects.isNull(incomeEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Income income = incomeEditDto.convertTo();
        income.setUpdateTime(MyDateUtil.currentTimestamp());
        income.setUpdateUserName(AdminSessionHolder.getUserName());
        incomeService.update(income);
        return R.success();
    }

    @AdminLog("批量删除收入单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除收入单")
    @RequiresPermissions(value = {"ADMIN", "INCOME_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        incomeService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除收入单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除收入单")
    @RequiresPermissions(value = {"ADMIN", "INCOME_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "收入单id", required = true, example = "1") @NotNull(message = "收入单id不允许为空") @RequestParam Long id){
        incomeService.deleteById(id);
        return R.success();
    }
}