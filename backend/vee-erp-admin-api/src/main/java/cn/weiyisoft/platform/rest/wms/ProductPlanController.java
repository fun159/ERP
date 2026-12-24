package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanResultDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductInboundRequestDto;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.*;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDto;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanItemService;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanMaterialService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-28
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/productPlan")
@Api(value = "ProductPlanController", tags = "ProductPlanController", description = "生产计划模块")
public class ProductPlanController {

    @Autowired
    private ProductPlanService productPlanService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private ProductPlanItemService productPlanItemService;

    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;


    @AdminLog("查询生产计划")
    @GetMapping(value = "/productPlanList")
    @ApiOperation("查询生产计划")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ProductPlanDto>> productPlanList(
        @Validated PageParameter pageParameter,
        @Validated ProductPlanQueryDto productPlanQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            productPlanQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ProductPlanDto> productPlanPageInfo = new PageInfo<>(this.productPlanService.list(productPlanQueryDto, pageParameter));
        return R.success(productPlanPageInfo);
    }

    @AdminLog("生产计划详情")
    @GetMapping(value = "/productPlanInfo")
    @ApiOperation("生产计划详情")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<ProductPlanDto> productPlanInfo(
            @ApiParam(name="id", value = "生产计划id", required = true, example = "1") @NotNull(message = "生产计划id不允许为空") @RequestParam Long id
    ) {

        ProductPlanDto productPlanInfo = this.productPlanService.productPlanInfo(id);
        return R.success(productPlanInfo);
    }

    @AdminLog("生产计划打印领料")
    @GetMapping(value = "/productPlanPrint")
    @ApiOperation("生产计划打印领料")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<ProductPlanPrintDto> productPlanPrint(
            @ApiParam(name="id", value = "生产计划id", required = true, example = "1") @NotNull(message = "生产计划id不允许为空") @RequestParam Long id
    ) {

        ProductPlanPrintDto productPlanPrintDto = this.productPlanService.productPlanPrint(id);
        return R.success(productPlanPrintDto);
    }

    @AdminLog("生产计划单号")
    @GetMapping(value = "/productPlanCode")
    @ApiOperation("生产计划单号")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_ADD", "PRODUCTPLAN_EDIT"}, logical = Logical.OR)
    public Result<String> productPlanCode(
    ) {
        String code = this.redisService.genOrderNo(AdminSessionHolder.getTenantId(), RedisService.OrderType.PRODUCT_PLAN_SN);

        return R.success(code);
    }


    @AdminLog("新增生产计划")
    @PostMapping(value = "/add")
    @ApiOperation("新增生产计划")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_ADD"}, logical = Logical.OR)
    public Result<ProductPlanDto> create(@Validated @RequestBody ProductPlanEditDto productPlanEditDto){
        if (Objects.nonNull(productPlanEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        ProductPlan productPlan = productPlanEditDto.convertTo();
        productPlan.setCreateTime(MyDateUtil.currentTimestamp());
        productPlan.setCreateUserName(AdminSessionHolder.getUserName());

        productPlan.setDeptId(AdminSessionHolder.getDeptId());
        productPlan.setTenantId(AdminSessionHolder.getTenantId());

        this.productPlanService.create(productPlan, productPlanEditDto);

        ProductPlanDto productPlanInfo = this.productPlanService.productPlanInfo(productPlan.getId());
        return R.success(productPlanInfo);
    }

    @AdminLog("生成生产计划明细")
    @PostMapping(value = "/genPlanDetail")
    @ApiOperation("生成生产计划明细")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_GEN"}, logical = Logical.OR)
    public Result<String> genPlanDetail(@Validated @RequestBody List<GenProductPlanItemDto> genProductPlanItemDtos){

        if (CollectionUtils.isEmpty(genProductPlanItemDtos)) {
            throw new BusException("生产计划明细不能为空");
        }
        this.productPlanService.genPlanDetail(genProductPlanItemDtos, AdminSessionHolder.getUserId());

        return R.success();
    }

    @AdminLog("领料")
    @PostMapping(value = "/pickMaterial")
    @ApiOperation("领料")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_PICK_MATERIAL"}, logical = Logical.OR)
    public Result<String> pickMaterial(@Validated @RequestBody List<PickProductMaterialDto> pickProductMaterialDtos){

        if (CollectionUtils.isEmpty(pickProductMaterialDtos)) {
            throw new BusException("生产计划明细不能为空");
        }
        this.productPlanService.pickMaterial(pickProductMaterialDtos, AdminSessionHolder.getUserId(),
                AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId());

        return R.success();
    }

    @GetMapping(value = "/productionResult")
    @ApiOperation("查询生产质检记录")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<ProductPlanResultDto> productionResult(@RequestParam Long itemId) {
        Long tenantId = AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId();
        return R.success(this.productPlanItemService.findProductionResult(itemId, tenantId));
    }

    @AdminLog("登记生产质检")
    @PostMapping(value = "/productionResult")
    @ApiOperation("登记生产产量和质检结果")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_EDIT"}, logical = Logical.OR)
    public Result<String> saveProductionResult(@Validated @RequestBody ProductPlanResultDto result) {
        Long tenantId = AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId();
        this.productPlanItemService.saveProductionResult(result, tenantId);
        return R.success();
    }

    @GetMapping(value = "/inboundRequest")
    @ApiOperation("查询完工入库申请")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<ProductInboundRequestDto> inboundRequest(@RequestParam Long itemId) {
        Long tenantId = AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId();
        return R.success(this.productPlanItemService.findInboundRequest(itemId, tenantId));
    }

    @AdminLog("提交完工入库申请")
    @PostMapping(value = "/inboundRequest")
    @ApiOperation("提交完工入库申请")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_EDIT"}, logical = Logical.OR)
    public Result<ProductInboundRequestDto> requestInbound(@Validated @RequestBody ProductInboundRequestDto.Submission submission) {
        Long tenantId = AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId();
        return R.success(this.productPlanItemService.requestInbound(submission, tenantId, AdminSessionHolder.getUserId()));
    }

    @AdminLog("待入库列表")
    @GetMapping(value = "/waitForInboundList")
    @ApiOperation("待入库列表")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_INBOUND"}, logical = Logical.OR)
    public Result<List<ProductPlanInboundDetailDto>> waitForInboundList(
            @ApiParam(name = "id", value = "计划单id", required = true, example = "1") @NotNull(message = "计划单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "storehouseId", value = "仓库id", required = true, example = "1") @NotNull(message = "仓库id不允许为空") @RequestParam Long storehouseId
    ) {


        List<ProductPlanInboundDetailDto> productPlanInboundDetailDtos = this.productPlanItemService.waitForInboundList(id, storehouseId,
                AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId());


        return R.success(productPlanInboundDetailDtos);
    }

    @AdminLog("待出库列表")
    @GetMapping(value = "/waitForOutboundList")
    @ApiOperation("待出库列表")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_OUTBOUND"}, logical = Logical.OR)
    public Result<List<ProductPlanMaterialOutboundDto>> waitForOutboundList(
            @ApiParam(name = "id", value = "计划单id", required = true, example = "1") @NotNull(message = "计划单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "storehouseId", value = "仓库id", required = true, example = "1") @NotNull(message = "仓库id不允许为空") @RequestParam Long storehouseId
    ) {
        List<ProductPlanMaterialOutboundDto> productPlanMaterialDto = this.productPlanService.waitForOutboundList(id, storehouseId,
                AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId());
        return R.success(productPlanMaterialDto);
    }

    @AdminLog("出库")
    @PostMapping(value = "/outbound")
    @ApiOperation("出库")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_OUTBOUND"}, logical = Logical.OR)
    public Result<String> outbound(@Validated @RequestBody ProductOutboundDto productOutboundDto) {

        this.productPlanMaterialService.outbound(productOutboundDto, AdminSessionHolder.getUserId(),
                AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId());

        return R.success();
    }

    @AdminLog("入库")
    @PostMapping(value = "/inbound")
    @ApiOperation("入库")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_INBOUND"}, logical = Logical.OR)
    public Result<String> inbound(@Validated @RequestBody ProductInboundDto productInboundDto) {

        this.productPlanItemService.inbound(productInboundDto, AdminSessionHolder.getUserId(),
                AdminSessionHolder.isSuperTenant() ? null : AdminSessionHolder.getTenantId());

        return R.success();
    }

    @AdminLog("修改生产计划")
    @PutMapping(value = "/edit")
    @ApiOperation("修改生产计划")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_EDIT"}, logical = Logical.OR)
    public Result<ProductPlanDto> update(@Validated @RequestBody ProductPlanEditDto productPlanEditDto){
        if (Objects.isNull(productPlanEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        ProductPlan productPlan = productPlanEditDto.convertTo();
        productPlan.setUpdateTime(MyDateUtil.currentTimestamp());
        productPlan.setUpdateUserName(AdminSessionHolder.getUserName());
        productPlan.setTenantId(AdminSessionHolder.getTenantId());
        productPlanService.modify(productPlan, productPlanEditDto);

        ProductPlanDto productPlanInfo = this.productPlanService.productPlanInfo(productPlan.getId());
        return R.success(productPlanInfo);
    }

    @AdminLog("批量删除生产计划")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除生产计划")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        productPlanService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除生产计划")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除生产计划")
    @RequiresPermissions(value = {"ADMIN", "PRODUCTPLAN_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "生产计划id", required = true, example = "1") @NotNull(message = "生产计划id不允许为空") @RequestParam Long id){
        productPlanService.deleteById(id);
        return R.success();
    }
}