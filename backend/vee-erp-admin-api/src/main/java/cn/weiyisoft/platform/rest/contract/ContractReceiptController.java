package cn.weiyisoft.platform.rest.contract;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptDto;
import cn.weiyisoft.platform.domain.contract.entity.ContractReceipt;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.contract.service.ContractReceiptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-27
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/contractReceipt")
@Api(value = "ContractReceiptController", tags = "ContractReceiptController", description = "合同收款模块")
public class ContractReceiptController {

    @Autowired
    private ContractReceiptService contractReceiptService;


    @AdminLog("查询合同收款")
    @GetMapping(value = "/contractReceiptList")
    @ApiOperation("查询合同收款")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRECEIPT_SELECT", "CONTRACT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ContractReceiptDto>> contractReceiptList(
        @Validated PageParameter pageParameter,
        @Validated ContractReceiptQueryDto contractReceiptQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            contractReceiptQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ContractReceiptDto> contractReceiptPageInfo = new PageInfo<>(this.contractReceiptService.list(contractReceiptQueryDto, pageParameter));
        return R.success(contractReceiptPageInfo);
    }

    @AdminLog("新增合同收款")
    @PostMapping(value = "/add")
    @ApiOperation("新增合同收款")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRECEIPT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody ContractReceiptEditDto contractReceiptEditDto){
        if (Objects.nonNull(contractReceiptEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        ContractReceipt contractReceipt = contractReceiptEditDto.convertTo();
        contractReceipt.setCreateTime(MyDateUtil.currentTimestamp());
        contractReceipt.setCreateUserName(AdminSessionHolder.getUserName());
        contractReceipt.setTenantId(AdminSessionHolder.getTenantId());

        this.contractReceiptService.create(contractReceipt);

        return R.success();
    }

    @AdminLog("修改合同收款")
    @PutMapping(value = "/edit")
    @ApiOperation("修改合同收款")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRECEIPT_ADD"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ContractReceiptEditDto contractReceiptEditDto){
        if (Objects.isNull(contractReceiptEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        ContractReceipt contractReceipt = contractReceiptEditDto.convertTo();
        contractReceipt.setUpdateTime(MyDateUtil.currentTimestamp());
        contractReceipt.setUpdateUserName(AdminSessionHolder.getUserName());
        contractReceiptService.update(contractReceipt);
        return R.success();
    }

    @AdminLog("批量删除合同收款")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除合同收款")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRECEIPT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        contractReceiptService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除合同收款")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除合同收款")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRECEIPT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "合同收款id", required = true, example = "1") @NotNull(message = "合同收款id不允许为空") @RequestParam Long id){
        contractReceiptService.deleteById(id);
        return R.success();
    }
}