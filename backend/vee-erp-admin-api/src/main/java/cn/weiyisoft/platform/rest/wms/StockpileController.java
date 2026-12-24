package cn.weiyisoft.platform.rest.wms;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.*;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import cn.weiyisoft.platform.domain.wms.service.StockpileService;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-26
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/stockpile")
@Api(value = "StockpileController", tags = "StockpileController", description = "库存模块")
public class StockpileController {

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private RoleService roleService;


    @AdminLog("查询库存")
    @GetMapping(value = "/stockpileList")
    @ApiOperation("查询库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<StockpileDto>> stockpileList(
        @Validated PageParameter pageParameter,
        @Validated StockpileQueryDto stockpileQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            stockpileQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }


        // 是否老板层级的角色
        boolean isBoss = this.roleService.isBoss(AdminSessionHolder.getUserId());
        if (!isBoss) {
            // 不是boss级别的人员，只能看到自己的客户以及公共的客户
            stockpileQueryDto.setIsBoss(0);
            stockpileQueryDto.setCurrentUserId(AdminSessionHolder.getUserId());
        }

        PageInfo<StockpileDto> stockpilePageInfo = new PageInfo<>(this.stockpileService.list(stockpileQueryDto, pageParameter));
        return R.success(stockpilePageInfo);
    }

    @AdminLog("根据skuSn查库存")
    @GetMapping(value = "/getStockBySkuSn")
    @ApiOperation("根据skuSn查库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_SELECT"}, logical = Logical.OR)
    public Result<BigDecimal> getStockBySkuSn(
            @ApiParam(name="skuSn", value = "skuSn", required = true, example = "1") @NotBlank(message = "skuSn不允许为空") @RequestParam String skuSn,
            @ApiParam(name="goodsUnit", value = "单位", required = true, example = "1") @NotBlank(message = "单位不允许为空") @RequestParam String goodsUnit
    ) {

        return R.success(stockpileService.getStockBySkuSn(skuSn, goodsUnit));
    }

    @AdminLog("新增库存")
    @PostMapping(value = "/add")
    @ApiOperation("新增库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody StockpileEditDto stockpileEditDto){
        if (Objects.nonNull(stockpileEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Stockpile stockpile = stockpileEditDto.convertTo();
        stockpile.setCreateTime(MyDateUtil.currentTimestamp());
        stockpile.setCreateUserName(AdminSessionHolder.getUserName());
        stockpile.setTenantId(AdminSessionHolder.getTenantId());

        this.stockpileService.save(stockpile);

        return R.success();
    }

    @AdminLog("修改库存")
    @PutMapping(value = "/edit")
    @ApiOperation("修改库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody StockpileEditDto stockpileEditDto){
        if (Objects.isNull(stockpileEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Stockpile stockpile = stockpileEditDto.convertTo();
        stockpile.setUpdateTime(MyDateUtil.currentTimestamp());
        stockpile.setUpdateUserName(AdminSessionHolder.getUserName());
        stockpileService.update(stockpile);
        return R.success();
    }

    @AdminLog("批量删除库存")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        stockpileService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除库存")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "库存id", required = true, example = "1") @NotNull(message = "库存id不允许为空") @RequestParam Long id){
        stockpileService.deleteById(id);
        return R.success();
    }

    @ApiOperation("按spu维度分页查询库存")
    @GetMapping("/listBySpu")
    public Result<PageInfo<StockBySpuDto>> listBySpu(@Validated PageParameter pageParameter,
                                                 @ApiParam(name="storehouseId", value = "仓库id", example = "1")  @RequestParam(required = false) Long storehouseId,
                                                 @ApiParam(name="searchTxt", value = "查询关键字") @RequestParam(required = false) String searchTxt) {

        Map<String, Object> parameters= Maps.newHashMap();
        parameters.put("storehouseId", storehouseId);
        parameters.put("searchTxt", searchTxt);
        parameters.put("tenantId", AdminSessionHolder.getTenantId());

        PageInfo<StockBySpuDto> stockpileDtoPageInfo = new PageInfo<>(this.stockpileService.searchBySpu(parameters,pageParameter));

        // 转成dto
        PageInfo<StockBySpuDto> stockpileDtoPage = new PageInfo<>();
        BeanUtils.copyProperties(stockpileDtoPageInfo, stockpileDtoPage);

        return R.success(stockpileDtoPage);

    }

    @AdminLog("修改库存数量")
    @PutMapping(value = "/editByStock")
    @ApiOperation("修改库存数量")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_EDIT"}, logical = Logical.OR)
    public Result<String> updateByStock(@ApiParam(name="id", value = "id", required = true, example = "1") @NotNull(message = "id不允许为空") @RequestParam Long id,
                                        @ApiParam(name="stock", value = "库存", required = true, example = "1") @NotNull(message = "库存数量不允许为空") @RequestParam BigDecimal stock){
        if (Objects.isNull(id)) {
            throw new BusException("id不允许为空");
        }
        Stockpile stockpile = new Stockpile();
        stockpile.setId(id);
        stockpile.setStock(stock);
        stockpile.setUpdateTime(MyDateUtil.currentTimestamp());
        stockpile.setUpdateUserName(AdminSessionHolder.getUserName());

        stockpileService.updateByStock(stockpile);
        return R.success();
    }

    @AdminLog("导出库存")
    @PostMapping(value = "/export")
    @ApiOperation("导出库存")
    @RequiresPermissions(value = {"ADMIN", "STOCKPILE_SELECT"}, logical = Logical.OR)
    public void export(HttpServletResponse response) throws IOException {
        List<Stockpile> list = new ArrayList<>();
        if(AdminSessionHolder.isSuperTenant()){
            list = this.stockpileService.findAll();
        }else{
            list = this.stockpileService.findListBy("tenantId", AdminSessionHolder.getTenantId());

        }
        // 转成dto
        AtomicInteger index=new AtomicInteger(1);
        List<StockpileExportDto> exportList = list.stream().map(val->{
            StockpileExportDto dto = StockpileExportDto.convertFrom(val);
            dto.setNum(index.getAndIncrement());
            return dto;
        }).collect(Collectors.toList());

        ExportParams exportParams = new ExportParams(null, "库存");
        try(Workbook workbook = ExcelExportUtil.exportExcel(exportParams, StockpileExportDto.class,exportList);){
            //response.setContentType("application/force-download");// 设置强制下载不打开
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.ms-excel");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("库存.xlsx", "UTF-8"));
            workbook.write(response.getOutputStream());
        }catch (Exception e){
            throw new BusException("导出库存失败");
        }



    }
}