package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.InventoryDetailService;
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
* @date 2020-07-21
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/inventoryDetail")
@Api(value = "InventoryDetailController", tags = "InventoryDetailController", description = "盘点明细模块")
public class InventoryDetailController {

    @Autowired
    private InventoryDetailService inventoryDetailService;


    @AdminLog("查询盘点明细")
    @GetMapping(value = "/inventoryDetailList")
    @ApiOperation("查询盘点明细")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<InventoryDetailDto>> inventoryDetailList(
        @Validated PageParameter pageParameter,
        @Validated InventoryDetailQueryDto inventoryDetailQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            inventoryDetailQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<InventoryDetailDto> inventoryDetailPageInfo = new PageInfo<>(this.inventoryDetailService.list(inventoryDetailQueryDto, pageParameter));
        return R.success(inventoryDetailPageInfo);
    }

    @AdminLog("盘点明细详情信息")
    @GetMapping(value = "/inventoryDetailInfo")
    @ApiOperation("盘点明细详情信息")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_SELECT"}, logical = Logical.OR)
    public Result<InventoryDetailDto> inventoryDetailInfo(
            @ApiParam(name="id", value = "盘点明细id", required = true, example = "1") @NotNull(message = "盘点明细id不允许为空") @RequestParam Long id
    ) {
        InventoryDetailDto inventoryDetailDto = this.inventoryDetailService.inventoryDetailInfo(id);
        return R.success(inventoryDetailDto);
    }



    @AdminLog("新增盘点明细")
    @PostMapping(value = "/add")
    @ApiOperation("新增盘点明细")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody InventoryDetailEditDto inventoryDetailEditDto){
        if (Objects.nonNull(inventoryDetailEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        InventoryDetail inventoryDetail = inventoryDetailEditDto.convertTo();
        inventoryDetail.setTenantId(AdminSessionHolder.getTenantId());

        this.inventoryDetailService.save(inventoryDetail);

        return R.success();
    }

    @AdminLog("修改盘点明细")
    @PutMapping(value = "/edit")
    @ApiOperation("修改盘点明细")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody InventoryDetailEditDto inventoryDetailEditDto){
        if (Objects.isNull(inventoryDetailEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        InventoryDetail inventoryDetail = inventoryDetailEditDto.convertTo();
        inventoryDetail.setTenantId(AdminSessionHolder.getTenantId());
        inventoryDetailService.update(inventoryDetail);
        return R.success();
    }

    @AdminLog("批量删除盘点明细")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除盘点明细")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        inventoryDetailService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除盘点明细")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除盘点明细")
    @RequiresPermissions(value = {"ADMIN", "INVENTORYDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "盘点明细id", required = true, example = "1") @NotNull(message = "盘点明细id不允许为空") @RequestParam Long id){
        inventoryDetailService.deleteById(id);
        return R.success();
    }
}