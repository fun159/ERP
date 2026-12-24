package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierFinanceInfo;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierQueryDto;
import cn.weiyisoft.platform.domain.wms.dao.SalesOrderMapper;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierDto;
import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.SessionHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-18
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/supplier")
@Api(value = "SupplierController", tags = "SupplierController", description = "供应商模块")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;


    @AdminLog("查询供应商")
    @GetMapping(value = "/supplierList")
    @ApiOperation("查询供应商")
    @RequiresPermissions(value = {"ADMIN", "SUPPLIER_SELECT", "PURCHASEORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<SupplierDto>> supplierList(
        @Validated PageParameter pageParameter,
        @Validated SupplierQueryDto supplierQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            supplierQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<SupplierDto> supplierPageInfo = new PageInfo<>(this.supplierService.list(supplierQueryDto, pageParameter));
        return R.success(supplierPageInfo);
    }

    @AdminLog("新增供应商")
    @PostMapping(value = "/add")
    @ApiOperation("新增供应商")
    @RequiresPermissions(value = {"ADMIN", "SUPPLIER_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody SupplierEditDto supplierEditDto){
        if (Objects.nonNull(supplierEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Supplier supplier = supplierEditDto.convertTo();
        supplier.setCreateTime(MyDateUtil.currentTimestamp());
        supplier.setCreateUserName(AdminSessionHolder.getUserName());
        supplier.setFirstPinyin(PinyinUtil.getAllFirstLetter(supplier.getName()));
        supplier.setFullPinyin(PinyinUtil.getPinYin(supplier.getName()));
        supplier.setTenantId(AdminSessionHolder.getTenantId());

        this.supplierService.save(supplier);

        return R.success();
    }

    @AdminLog("修改供应商")
    @PutMapping(value = "/edit")
    @ApiOperation("修改供应商")
    @RequiresPermissions(value = {"ADMIN", "SUPPLIER_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody SupplierEditDto supplierEditDto){
        if (Objects.isNull(supplierEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Supplier supplier = supplierEditDto.convertTo();
        supplier.setUpdateTime(MyDateUtil.currentTimestamp());
        supplier.setUpdateUserName(AdminSessionHolder.getUserName());
        supplier.setFirstPinyin(PinyinUtil.getAllFirstLetter(supplier.getName()));
        supplier.setFullPinyin(PinyinUtil.getPinYin(supplier.getName()));
        supplierService.update(supplier);
        return R.success();
    }

    @AdminLog("批量删除供应商")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除供应商")
    @RequiresPermissions(value = {"ADMIN", "SUPPLIER_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        supplierService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除供应商")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除供应商")
    @RequiresPermissions(value = {"ADMIN", "SUPPLIER_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "供应商id", required = true, example = "1") @NotNull(message = "供应商id不允许为空") @RequestParam Long id){
        supplierService.logicalDeleteById(id);
        return R.success();
    }



    @ApiOperation("获取供应商信息")
    @GetMapping(value = "/getInfo")
    public Result<SupplierDto> getInfo(@ApiParam(name="id", value = "供应商id", required = true) @NotNull(message = "id不允许为空") @RequestParam Long id){
        Supplier supplier = this.supplierService.findById(id);

        if (Objects.isNull(supplier)) {
            throw new BusException("供应商不存在");
        }
        SupplierDto supplierDto = SupplierDto.convertFrom(supplier);

        return R.success(supplierDto);
    }

    @ApiOperation("获取供应商账单信息")
    @GetMapping(value = "/financeInfo")
    public Result<SupplierFinanceInfo> financeInfo(@ApiParam(name="id", value = "供应商id", required = true) @NotNull(message = "id不允许为空") @RequestParam Long id){
        Supplier supplier = this.supplierService.findById(id);

        if (Objects.isNull(supplier)) {
            throw new BusException("供应商不存在");
        }

        SupplierFinanceInfo financeInfo = this.purchaseOrderService.statisticCustomerFinanceInfo(id);

        return R.success(financeInfo);
    }
}