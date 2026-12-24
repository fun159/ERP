package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentEditDto;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentDto;
import cn.weiyisoft.platform.domain.wms.entity.Payment;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/payment")
@Api(value = "PaymentController", tags = "PaymentController", description = "付款单模块")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @AdminLog("查询付款单")
    @GetMapping(value = "/paymentList")
    @ApiOperation("查询付款单")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<PaymentDto>> paymentList(
        @Validated PageParameter pageParameter,
        @Validated PaymentQueryDto paymentQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            paymentQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<PaymentDto> paymentPageInfo = new PageInfo<>(this.paymentService.list(paymentQueryDto, pageParameter));
        return R.success(paymentPageInfo);
    }

    @AdminLog("付款单详情信息")
    @GetMapping(value = "/paymentInfo")
    @ApiOperation("付款单详情信息")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_SELECT"}, logical = Logical.OR)
    public Result<PaymentDto> paymentInfo(
            @ApiParam(name="id", value = "付款单id", required = true, example = "1") @NotNull(message = "付款单id不允许为空") @RequestParam Long id
    ) {
        PaymentDto paymentDto = this.paymentService.paymentInfo(id);
        return R.success(paymentDto);
    }



    @AdminLog("新增付款单")
    @PostMapping(value = "/add")
    @ApiOperation("新增付款单")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody PaymentEditDto paymentEditDto){
        if (Objects.nonNull(paymentEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Payment payment = paymentEditDto.convertTo();
        payment.setCreateTime(MyDateUtil.currentTimestamp());
        payment.setCreateUserName(AdminSessionHolder.getUserName());
        payment.setTenantId(AdminSessionHolder.getTenantId());

        this.paymentService.save(payment);

        return R.success();
    }

    @AdminLog("修改付款单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改付款单")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody PaymentEditDto paymentEditDto){
        if (Objects.isNull(paymentEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Payment payment = paymentEditDto.convertTo();
        payment.setUpdateTime(MyDateUtil.currentTimestamp());
        payment.setUpdateUserName(AdminSessionHolder.getUserName());
        paymentService.update(payment);
        return R.success();
    }

    @AdminLog("批量删除付款单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除付款单")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        paymentService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除付款单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除付款单")
    @RequiresPermissions(value = {"ADMIN", "PAYMENT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "付款单id", required = true, example = "1") @NotNull(message = "付款单id不允许为空") @RequestParam Long id){
        paymentService.deleteById(id);
        return R.success();
    }
}