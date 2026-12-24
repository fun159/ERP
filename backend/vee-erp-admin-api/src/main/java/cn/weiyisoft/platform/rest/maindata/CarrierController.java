package cn.weiyisoft.platform.rest.maindata;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CarrierService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;

@Validated
@RestController
@RequestMapping("adminapi/carrier")
@Api(value = "CarrierController", tags = "CarrierController", description = "承运商模块")
public class CarrierController {

    private final CarrierService carrierService;

    public CarrierController(CarrierService carrierService) {
        this.carrierService = carrierService;
    }

    @AdminLog("查询承运商")
    @GetMapping("/carrierList")
    @ApiOperation("查询承运商")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CarrierDto>> carrierList(
            @Validated PageParameter pageParameter,
            @Validated CarrierQueryDto carrierQueryDto) {
        List<CarrierDto> carriers = carrierService.list(
                carrierQueryDto, pageParameter, AdminSessionHolder.getUserSession());
        return R.success(new PageInfo<>(carriers));
    }

    @AdminLog("新增承运商")
    @PostMapping("/add")
    @ApiOperation("新增承运商")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CarrierEditDto carrierEditDto) {
        carrierService.save(carrierEditDto, AdminSessionHolder.getUserSession());
        return R.success();
    }

    @AdminLog("修改承运商")
    @PutMapping("/edit")
    @ApiOperation("修改承运商")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CarrierEditDto carrierEditDto) {
        carrierService.update(carrierEditDto, AdminSessionHolder.getUserSession());
        return R.success();
    }

    @AdminLog("批量删除承运商")
    @PostMapping("/batchDelete")
    @ApiOperation("批量删除承运商")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@RequestBody List<Long> ids) {
        carrierService.logicalDeleteByIds(ids, AdminSessionHolder.getUserSession());
        return R.success();
    }

    @AdminLog("删除承运商")
    @DeleteMapping("/delete")
    @ApiOperation("删除承运商")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_DELETE"}, logical = Logical.OR)
    public Result<String> delete(
            @ApiParam(value = "承运商ID", required = true, example = "1")
            @NotNull(message = "承运商ID不能为空") @RequestParam("id") Long id) {
        carrierService.logicalDeleteById(id, AdminSessionHolder.getUserSession());
        return R.success();
    }

    @AdminLog("获取承运商信息")
    @GetMapping("/getInfo")
    @ApiOperation("获取承运商信息")
    @RequiresPermissions(value = {"ADMIN", "CARRIER_SELECT"}, logical = Logical.OR)
    public Result<CarrierDto> getInfo(
            @ApiParam(value = "承运商ID", required = true, example = "1")
            @NotNull(message = "承运商ID不能为空") @RequestParam("id") Long id) {
        return R.success(carrierService.findById(id, AdminSessionHolder.getUserSession()));
    }
}
