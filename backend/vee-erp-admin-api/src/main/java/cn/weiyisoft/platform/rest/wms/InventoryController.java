package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.inventory.*;
import cn.weiyisoft.platform.domain.wms.entity.*;
import com.google.common.collect.Maps;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.InventoryService;
import org.springframework.beans.BeanUtils;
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
* @date 2020-07-21
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/inventory")
@Api(value = "InventoryController", tags = "InventoryController", description = "盘点模块")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;


    @AdminLog("查询盘点")
    @GetMapping(value = "/inventoryList")
    @ApiOperation("查询盘点")
    @RequiresPermissions(value = {"ADMIN", "INVENTORY_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<InventoryDto>> inventoryList(
        @Validated PageParameter pageParameter,
        @Validated InventoryQueryDto inventoryQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            inventoryQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<InventoryDto> inventoryPageInfo = new PageInfo<>(this.inventoryService.list(inventoryQueryDto, pageParameter));
        return R.success(inventoryPageInfo);
    }

    /*@AdminLog("盘点详情信息")
    @GetMapping(value = "/inventoryInfo")
    @ApiOperation("盘点详情信息")
    @RequiresPermissions(value = {"ADMIN", "INVENTORY_SELECT"}, logical = Logical.OR)
    public Result<InventoryDto> inventoryInfo(
            @ApiParam(name="id", value = "盘点id", required = true, example = "1") @NotNull(message = "盘点id不允许为空") @RequestParam Long id
    ) {
        InventoryDto inventoryDto = this.inventoryService.inventoryInfo(id);
        return R.success(inventoryDto);
    }*/




    @AdminLog("修改盘点")
    @PutMapping(value = "/edit")
    @ApiOperation("修改盘点")
    @RequiresPermissions(value = {"ADMIN", "INVENTORY_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody InventoryEditDto inventoryEditDto){
        if (Objects.isNull(inventoryEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Inventory inventory = inventoryEditDto.convertTo();
        inventory.setTenantId(AdminSessionHolder.getTenantId());
        inventoryService.update(inventory);
        return R.success();
    }

    @AdminLog("批量删除盘点")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除盘点")
    @RequiresPermissions(value = {"ADMIN", "INVENTORY_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        inventoryService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除盘点")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除盘点")
    @RequiresPermissions(value = {"ADMIN", "INVENTORY_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "盘点id", required = true, example = "1") @NotNull(message = "盘点id不允许为空") @RequestParam Long id){
        inventoryService.deleteById(id);
        return R.success();
    }


    @ApiOperation("创建盘点单")
    @PostMapping(value = "/create")
    public Result<InventoryResultDto> create(@RequestBody @Validated InventoryCreateDto inventoryCreateDto) {


        InventoryResultDto resultDto = this.inventoryService.create(inventoryCreateDto, AdminSessionHolder.getUserSession());

        return R.success(resultDto);

    }


    @ApiOperation("盘点单明细")
    @GetMapping(value = "/inventoryInfo")
    public Result<InventoryResultDto> inventoryInfo( @ApiParam(name="inventorySn", value = "盘点号", required = true) @NotBlank(message = "盘点号不允许为空") @RequestParam(required = true) String inventorySn) {

        InventoryResultDto resultDto = this.inventoryService.findByInventorySn(inventorySn);

        return R.success(resultDto);

    }

    @ApiOperation("调整库存")
    @PostMapping(value = "/adjust")
    public Result<String> adjust( @ApiParam(name="inventorySn", value = "盘点号", required = true) @NotBlank(message = "盘点号不允许为空") @RequestParam(required = true) String inventorySn) {

        this.inventoryService.adjust(inventorySn);

        return R.success();

    }

    @ApiOperation("盘点报表")
    @GetMapping(value = "/inventoryReport")
    public Result<PageInfo<InventoryReportDto>> inventoryReport(
            @Validated PageParameter pageParameter,
            @ApiParam(name = "status", value = "0：已盘点，未调库， 1：已调库") @RequestParam(required = false) Integer status) {

        PageInfo<InventoryReportDto> inventoryReportPageInfo = new PageInfo<>(this.inventoryService.inventoryReport(pageParameter, status, AdminSessionHolder.getTenantId()));
        return R.success(inventoryReportPageInfo);

    }

    @ApiOperation("某一天盘点明细")
    @GetMapping(value = "/dailyInventory")
    public Result<List<InventoryResultDto>> dailyInventory(
            @ApiParam(name = "status", value = "0：已盘点，未调库， 1：已调库") @RequestParam(required = false) Integer status,
            @ApiParam(name = "inventoryDate", value = "盘点日期:yyyy-MM-dd", required = true) @NotBlank(message = "盘点日期不允许为空") @RequestParam(required = true) String inventoryDate
    ) {

        List<InventoryResultDto> inventoryResultDtos = this.inventoryService.dailyInventory(status, inventoryDate, AdminSessionHolder.getTenantId());

        return R.success(inventoryResultDtos);

    }


}