package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogEditDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogDto;
import cn.weiyisoft.platform.domain.wms.entity.StockpileLog;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.StockpileLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-26
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/stockpileLog")
@Api(value = "StockpileLogController", tags = "StockpileLogController", description = "库存变更日志模块")
public class StockpileLogController {

    @Autowired
    private StockpileLogService stockpileLogService;


    @AdminLog("查询库存变更日志")
    @GetMapping(value = "/stockpileLogList")
    @ApiOperation("查询库存变更日志")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILELOG_SELECT", "STOCKPILE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<StockpileLogDto>> stockpileLogList(
        @Validated PageParameter pageParameter,
        @Validated StockpileLogQueryDto stockpileLogQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            stockpileLogQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<StockpileLogDto> stockpileLogPageInfo = new PageInfo<>(this.stockpileLogService.list(stockpileLogQueryDto, pageParameter));
        return R.success(stockpileLogPageInfo);
    }

    @AdminLog("新增库存变更日志")
    @PostMapping(value = "/add")
    @ApiOperation("新增库存变更日志")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILELOG_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody StockpileLogEditDto stockpileLogEditDto){
        if (Objects.nonNull(stockpileLogEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        StockpileLog stockpileLog = stockpileLogEditDto.convertTo();
        stockpileLog.setTenantId(AdminSessionHolder.getTenantId());

        this.stockpileLogService.save(stockpileLog);

        return R.success();
    }

    @AdminLog("修改库存变更日志")
    @PutMapping(value = "/edit")
    @ApiOperation("修改库存变更日志")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILELOG_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody StockpileLogEditDto stockpileLogEditDto){
        if (Objects.isNull(stockpileLogEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        StockpileLog stockpileLog = stockpileLogEditDto.convertTo();
        stockpileLogService.update(stockpileLog);
        return R.success();
    }

    @AdminLog("批量删除库存变更日志")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除库存变更日志")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILELOG_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        stockpileLogService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除库存变更日志")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除库存变更日志")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILELOG_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "库存变更日志id", required = true, example = "1") @NotNull(message = "库存变更日志id不允许为空") @RequestParam Long id){
        stockpileLogService.deleteById(id);
        return R.success();
    }
}