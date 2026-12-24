package cn.weiyisoft.platform.rest.contract;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractDto;
import cn.weiyisoft.platform.domain.contract.entity.Contract;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.contract.service.ContractService;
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
@RequestMapping("adminapi/contract")
@Api(value = "ContractController", tags = "ContractController", description = "合同模块")
public class ContractController {

    @Autowired
    private ContractService contractService;


    @AdminLog("查询合同")
    @GetMapping(value = "/contractList")
    @ApiOperation("查询合同")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_SELECT", "SALESORDER_SELECT", "PURCHASEORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ContractDto>> contractList(
        @Validated PageParameter pageParameter,
        @Validated ContractQueryDto contractQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            contractQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ContractDto> contractPageInfo = new PageInfo<>(this.contractService.list(contractQueryDto, pageParameter));
        return R.success(contractPageInfo);
    }

    @AdminLog("合同信息")
    @GetMapping(value = "/contractInfo")
    @ApiOperation("合同信息")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_SELECT"}, logical = Logical.OR)
    public Result<ContractDto> contractInfo(
            @ApiParam(name="id", value = "合同id", required = true, example = "1") @NotNull(message = "合同id不允许为空") @RequestParam Long id
    ) {
        ContractDto contractDto = this.contractService.contractInfo(id);

        return R.success(contractDto);
    }

    @AdminLog("新增合同")
    @PostMapping(value = "/add")
    @ApiOperation("新增合同")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody ContractEditDto contractEditDto){
        if (Objects.nonNull(contractEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Contract contract = contractEditDto.convertTo();
        contract.setCreateTime(MyDateUtil.currentTimestamp());
        contract.setCreateUserName(AdminSessionHolder.getUserName());
        contract.setFirstPinyin(PinyinUtil.getAllFirstLetter(contract.getName()));
        contract.setFullPinyin(PinyinUtil.getPinYin(contract.getName()));
        contract.setTenantId(AdminSessionHolder.getTenantId());

        this.contractService.create(contract, contractEditDto);

        return R.success();
    }

    @AdminLog("修改合同")
    @PutMapping(value = "/edit")
    @ApiOperation("修改合同")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ContractEditDto contractEditDto){
        if (Objects.isNull(contractEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Contract contract = contractEditDto.convertTo();
        contract.setUpdateTime(MyDateUtil.currentTimestamp());
        contract.setUpdateUserName(AdminSessionHolder.getUserName());
        contract.setFirstPinyin(PinyinUtil.getAllFirstLetter(contract.getName()));
        contract.setFullPinyin(PinyinUtil.getPinYin(contract.getName()));
        contract.setTenantId(AdminSessionHolder.getTenantId());

        contractService.modify(contract, contractEditDto);
        return R.success();
    }

    @AdminLog("批量删除合同")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除合同")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        contractService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除合同")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除合同")
    @RequiresPermissions(value = {"ADMIN", "CONTRACT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "合同id", required = true, example = "1") @NotNull(message = "合同id不允许为空") @RequestParam Long id){
        contractService.deleteById(id);
        return R.success();
    }
}