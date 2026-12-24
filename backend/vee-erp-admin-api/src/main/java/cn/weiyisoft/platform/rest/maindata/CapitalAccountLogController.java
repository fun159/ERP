package cn.weiyisoft.platform.rest.maindata;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountLogService;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("adminapi/capitalAccountLog")
@Api(value = "CapitalAccountLogController", tags = "CapitalAccountLogController", description = "资金变更日志模块")
public class CapitalAccountLogController {

    @Autowired
    private CapitalAccountLogService capitalAccountLogService;


    @AdminLog("查询资金变更日志")
    @GetMapping(value = "/capitalAccountLogList")
    @ApiOperation("查询资金变更日志")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNTLOG_SELECT", "CAPITALACCOUNT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CapitalAccountLogDto>> capitalAccountLogList(
        @Validated PageParameter pageParameter,
        @Validated CapitalAccountLogQueryDto capitalAccountLogQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            capitalAccountLogQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<CapitalAccountLogDto> capitalAccountLogPageInfo = new PageInfo<>(this.capitalAccountLogService.list(capitalAccountLogQueryDto, pageParameter));
        return R.success(capitalAccountLogPageInfo);
    }

    @AdminLog("新增资金变更日志")
    @PostMapping(value = "/add")
    @ApiOperation("新增资金变更日志")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNTLOG_ADD", "CAPITALACCOUNT_SELECT"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CapitalAccountLogEditDto capitalAccountLogEditDto){
        if (Objects.nonNull(capitalAccountLogEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        CapitalAccountLog capitalAccountLog = capitalAccountLogEditDto.convertTo();
        capitalAccountLog.setTenantId(AdminSessionHolder.getTenantId());

        this.capitalAccountLogService.save(capitalAccountLog);

        return R.success();
    }

    @AdminLog("修改资金变更日志")
    @PutMapping(value = "/edit")
    @ApiOperation("修改资金变更日志")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNTLOG_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CapitalAccountLogEditDto capitalAccountLogEditDto){
        if (Objects.isNull(capitalAccountLogEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        CapitalAccountLog capitalAccountLog = capitalAccountLogEditDto.convertTo();
        capitalAccountLogService.update(capitalAccountLog);
        return R.success();
    }

    @AdminLog("批量删除资金变更日志")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除资金变更日志")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNTLOG_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        capitalAccountLogService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除资金变更日志")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除资金变更日志")
    @RequiresPermissions(value = {"ADMIN", "CAPITALACCOUNTLOG_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "资金变更日志id", required = true, example = "1") @NotNull(message = "资金变更日志id不允许为空") @RequestParam Long id){
        capitalAccountLogService.deleteById(id);
        return R.success();
    }
}