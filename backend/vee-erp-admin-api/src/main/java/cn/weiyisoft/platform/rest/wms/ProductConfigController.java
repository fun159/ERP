package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigEditDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.ProductConfigService;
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
@RequestMapping("adminapi/productConfig")
@Api(value = "ProductConfigController", tags = "ProductConfigController", description = "产品配方模块")
public class ProductConfigController {

    @Autowired
    private ProductConfigService productConfigService;


    @AdminLog("查询产品配方")
    @GetMapping(value = "/productConfigList")
    @ApiOperation("查询产品配方")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ProductConfigDto>> productConfigList(
        @Validated PageParameter pageParameter,
        @Validated ProductConfigQueryDto productConfigQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            productConfigQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ProductConfigDto> productConfigPageInfo = new PageInfo<>(this.productConfigService.list(productConfigQueryDto, pageParameter));
        return R.success(productConfigPageInfo);
    }

    @AdminLog("产品配方详情")
    @GetMapping(value = "/productConfigInfo")
    @ApiOperation("产品配方详情")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_SELECT"}, logical = Logical.OR)
    public Result<ProductConfigDto> productConfigInfo(
            @ApiParam(name="id", value = "产品配方id", required = true, example = "1") @NotNull(message = "产品配方id不允许为空") @RequestParam Long id
    ) {

        ProductConfigDto productConfigDto = this.productConfigService.productConfigInfo(id);
        return R.success(productConfigDto);
    }

    @AdminLog("新增产品配方")
    @PostMapping(value = "/add")
    @ApiOperation("新增产品配方")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody ProductConfigEditDto productConfigEditDto){
        if (Objects.nonNull(productConfigEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        ProductConfig productConfig = productConfigEditDto.convertTo();
        productConfig.setCreateTime(MyDateUtil.currentTimestamp());
        productConfig.setCreateUserName(AdminSessionHolder.getUserName());
        productConfig.setTenantId(AdminSessionHolder.getTenantId());

        this.productConfigService.create(productConfig, productConfigEditDto);

        return R.success();
    }

    @AdminLog("修改产品配方")
    @PutMapping(value = "/edit")
    @ApiOperation("修改产品配方")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ProductConfigEditDto productConfigEditDto){
        if (Objects.isNull(productConfigEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        ProductConfig productConfig = productConfigEditDto.convertTo();
        productConfig.setUpdateTime(MyDateUtil.currentTimestamp());
        productConfig.setUpdateUserName(AdminSessionHolder.getUserName());
        productConfigService.modify(productConfig, productConfigEditDto);
        return R.success();
    }

    @AdminLog("批量删除产品配方")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除产品配方")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        productConfigService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除产品配方")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除产品配方")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTCONFIG_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "产品配方id", required = true, example = "1") @NotNull(message = "产品配方id不允许为空") @RequestParam Long id){
        productConfigService.deleteById(id);
        return R.success();
    }
}