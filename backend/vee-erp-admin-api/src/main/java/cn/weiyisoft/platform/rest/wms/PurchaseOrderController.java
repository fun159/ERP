package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.dao.CurrencyTypeMapper;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.*;
import cn.weiyisoft.platform.domain.wms.service.PurchaseDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-03
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/purchaseOrder")
@Api(value = "PurchaseOrderController", tags = "PurchaseOrderController", description = "采购单模块")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private PurchaseDetailService purchaseDetailService;

    @Autowired
    private CurrencyTypeMapper currencyTypeMapper;

    @Autowired
    private PurchaseApprovalService purchaseApprovalService;


    @AdminLog("查询采购单")
    @GetMapping(value = "/purchaseOrderList")
    @ApiOperation("查询采购单")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<PurchaseOrderDto>> purchaseOrderList(
        @Validated PageParameter pageParameter,
        @Validated PurchaseOrderQueryDto purchaseOrderQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            purchaseOrderQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<PurchaseOrderDto> purchaseOrderPageInfo = new PageInfo<>(this.purchaseOrderService.list(purchaseOrderQueryDto, pageParameter));
        return R.success(purchaseOrderPageInfo);
    }

    @AdminLog("采购单详情信息")
    @GetMapping(value = "/purchaseOrderInfo")
    @ApiOperation("采购单详情信息")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_SELECT"}, logical = Logical.OR)
    public Result<PurchaseOrderDto> purchaseOrderInfo(
            @ApiParam(name="id", value = "采购单id", required = true, example = "1") @NotNull(message = "采购单id不允许为空") @RequestParam Long id
    ) {
        PurchaseOrderDto purchaseOrderDto = this.purchaseOrderService.purchaseOrderInfo(id);
        if (!AdminSessionHolder.isSuperTenant() && !Objects.equals(AdminSessionHolder.getTenantId(), purchaseOrderDto.getTenantId())) {
            throw new BusException("当前租户中找不到这张采购单");
        }
        return R.success(purchaseOrderDto);
    }



    @AdminLog("新增采购单")
    @PostMapping(value = "/add")
    @ApiOperation("新增采购单")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_ADD"}, logical = Logical.OR)
    public Result<PurchaseOrderDto> create(@Validated @RequestBody PurchaseOrderEditDto purchaseOrderEditDto,
                                           @RequestParam(defaultValue = "false") boolean approvalDraft){
        if (Objects.nonNull(purchaseOrderEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        PurchaseOrder purchaseOrder = purchaseOrderEditDto.convertTo();
        purchaseOrder.setCreateTime(MyDateUtil.currentTimestamp());
        purchaseOrder.setCreateUserName(AdminSessionHolder.getUserName());
        purchaseOrder.setTenantId(AdminSessionHolder.getTenantId());

        if (approvalDraft) {
            Long id = purchaseOrderService.saveApprovalDraft(purchaseOrder, purchaseOrderEditDto);
            return R.success(purchaseOrderService.purchaseOrderInfo(id));
        }

        Long id = this.purchaseOrderService.create(purchaseOrder, purchaseOrderEditDto, AdminSessionHolder.getUserId());

        //修改币种汇率
        if(Objects.nonNull(purchaseOrder.getCurrencyTypeId()) && Objects.nonNull(purchaseOrder.getExchangerate())){
            this.currencyTypeMapper.updateExchangerateById(purchaseOrder.getCurrencyTypeId(),purchaseOrder.getExchangerate());
        }

        return R.success(this.purchaseOrderService.purchaseOrderInfo(id));
    }

    @AdminLog("提交采购单主管审批")
    @PostMapping("/purchaseApproval/start")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_EDIT", "PURCHASEORDER_ADD"}, logical = Logical.OR)
    public Result<String> startPurchaseApproval(@RequestParam @NotNull Long id) {
        boolean canAudit = SecurityUtils.getSubject().isPermitted("ADMIN") ||
                SecurityUtils.getSubject().isPermitted("PURCHASEORDER_AUDIT");
        String instance = purchaseApprovalService.start(id, AdminSessionHolder.getTenantId(),
                AdminSessionHolder.getUserId(), canAudit);
        return R.success(instance);
    }

    @AdminLog("通过采购单主管审批")
    @PostMapping("/purchaseApproval/approve")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_AUDIT"}, logical = Logical.OR)
    public Result<String> approvePurchaseApproval(@RequestParam @NotNull Long id,
                                                   @RequestParam @NotBlank String taskInstanceId,
                                                   @RequestParam @NotBlank @Size(max = 200) String approvalComment) {
        purchaseApprovalService.approve(id, AdminSessionHolder.getTenantId(), AdminSessionHolder.getUserId(),
                taskInstanceId, approvalComment);
        return R.success();
    }

    @AdminLog("修改采购单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改采购单")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody PurchaseOrderEditDto purchaseOrderEditDto){
        if (Objects.isNull(purchaseOrderEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        PurchaseOrder purchaseOrder = purchaseOrderEditDto.convertTo();
        purchaseOrder.setUpdateTime(MyDateUtil.currentTimestamp());
        purchaseOrder.setUpdateUserName(AdminSessionHolder.getUserName());
        purchaseOrder.setTenantId(AdminSessionHolder.getTenantId());
        purchaseOrderService.modify(purchaseOrder, purchaseOrderEditDto, AdminSessionHolder.getUserId());

        //修改币种汇率
        if(Objects.nonNull(purchaseOrder.getCurrencyTypeId()) && Objects.nonNull(purchaseOrder.getExchangerate())){
            this.currencyTypeMapper.updateExchangerateById(purchaseOrder.getCurrencyTypeId(),purchaseOrder.getExchangerate());
        }

        return R.success();
    }

    @AdminLog("批量删除采购单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除采购单")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        purchaseOrderService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除采购单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除采购单")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "采购单id", required = true, example = "1") @NotNull(message = "采购单id不允许为空") @RequestParam Long id){
        purchaseOrderService.deleteById(id);
        return R.success();
    }

    @AdminLog("生成采购单号")
    @GetMapping(value = "/purchaseOrderSn")
    @ApiOperation("生成采购单号")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_ADD"}, logical = Logical.OR)
    public Result<String> purchaseOrderSn() {
        String orderNo = this.redisService.genOrderNo(AdminSessionHolder.getTenantId(), RedisService.OrderType.PURCHASE_ORDER_SN);
        return R.success(orderNo);
    }

    @AdminLog("待入库列表")
    @GetMapping(value = "/waitForInboundList")
    @ApiOperation("待入库列表")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_INBOUND"}, logical = Logical.OR)
    public Result<List<PurchaseInboundDetailDto>> waitForInboundList(
            @ApiParam(name = "id", value = "采购单id", required = true, example = "1") @NotNull(message = "采购单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "storehouseId", value = "仓库id", required = true, example = "1") @NotNull(message = "仓库id不允许为空") @RequestParam Long storehouseId
    ) {


        List<PurchaseInboundDetailDto> purchaseInboundDetailDtos = this.purchaseDetailService.waitForInboundList(id, storehouseId);


        return R.success(purchaseInboundDetailDtos);
    }


    @AdminLog("入库")
    @PostMapping(value = "/inbound")
    @ApiOperation("入库")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_INBOUND"}, logical = Logical.OR)
    public Result<String> inbound(@Validated @RequestBody PurchaseInboundDto purchaseInboundDto) {

        this.purchaseDetailService.inbound(purchaseInboundDto, AdminSessionHolder.getUserId(),
                AdminSessionHolder.getTenantId());

        return R.success();
    }



    @AdminLog("付款")
    @PostMapping(value = "/pay")
    @ApiOperation("付款")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_PAY"}, logical = Logical.OR)
    public Result<String> pay(@Validated @RequestBody PaymentReqDto paymentReqDto) {

        this.purchaseOrderService.pay(paymentReqDto);

        return R.success();
    }


    @AdminLog("审核")
    @PostMapping(value = "/audit")
    @ApiOperation("审核")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_AUDIT"}, logical = Logical.OR)
    public Result<String> audit(
            @ApiParam(name="id", value = "采购单id", required = true, example = "1") @NotNull(message = "采购单id不允许为空") @RequestParam Long id,
            @ApiParam(name="approvalComment", value = "审核意见", required = true, example = "同意") @NotBlank(message = "审核意见不允许为空") @RequestParam String approvalComment,
            @ApiParam(name="taskInstanceId", value = "任务实例id", required = false, example = "12121dfd") @RequestParam(required = false) String taskInstanceId,
            @ApiParam(name="isAgreed", value = "是否同意（1：是，0：不同意）", required = true, example = "1") @NotNull(message = "是否同意不允许为空") @RequestParam Integer isAgreed
    ){
        purchaseOrderService.audit(id, approvalComment, isAgreed, AdminSessionHolder.getUserId(), PurchaseOrderStatusConst.WAIT_CHECK.getStatus(), taskInstanceId);

        return R.success();
    }


    @AdminLog("检测原材料")
    @PostMapping(value = "/checkMaterial")
    @ApiOperation("检测原材料")
    @RequiresPermissions(value = {"ADMIN", "PURCHASEORDER_CHECK"}, logical = Logical.OR)
    public Result<String> checkMaterial(
            @ApiParam(name = "id", value = "采购单id", required = true, example = "1") @NotNull(message = "采购单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "approvalComment", value = "审核意见", required = true, example = "同意") @NotBlank(message = "审核意见不允许为空") @RequestParam String approvalComment,
            @ApiParam(name="taskInstanceId", value = "任务实例id", required = false, example = "12121dfd") @RequestParam(required = false) String taskInstanceId,
            @ApiParam(name = "isAgreed", value = "是否同意（1：是，0：不同意）", required = true, example = "1") @NotNull(message = "是否同意不允许为空") @RequestParam Integer isAgreed
    ) {

        purchaseOrderService.audit(id, approvalComment, isAgreed, AdminSessionHolder.getUserId(), PurchaseOrderStatusConst.WAIT_INBOUND.getStatus(), taskInstanceId);

        return R.success();
    }

    @ApiOperation("历史订单列表")
    @GetMapping(value = "/historyOrderList")
    public Result<List<PurchaseShouldPayDto>> historyOrderList(@ApiParam(name = "supplierId", value = "供应商id", required = true) @NotNull(message = "supplierId不允许为空") @RequestParam Long supplierId) {

        List<PurchaseShouldPayDto> shouldPayDtos = this.purchaseOrderService.findHistoryBySupplierId(supplierId);
        return R.success(shouldPayDtos);
    }
}
