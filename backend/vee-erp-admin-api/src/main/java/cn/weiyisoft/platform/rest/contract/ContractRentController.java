package cn.weiyisoft.platform.rest.contract;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentDto;
import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.contract.service.ContractRentService;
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
* @date 2020-05-22
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/contractRent")
@Api(value = "ContractRentController", tags = "ContractRentController", description = "租金管理模块")
public class ContractRentController {

    @Autowired
    private ContractRentService contractRentService;


    @AdminLog("查询租金管理")
    @GetMapping(value = "/contractRentList")
    @ApiOperation("查询租金管理")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ContractRentDto>> contractRentList(
        @Validated PageParameter pageParameter,
        @Validated ContractRentQueryDto contractRentQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            contractRentQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ContractRentDto> contractRentPageInfo = new PageInfo<>(this.contractRentService.list(contractRentQueryDto, pageParameter));
        return R.success(contractRentPageInfo);
    }


    @AdminLog("查询汇总数据")
    @GetMapping(value = "/contractRentSum")
    @ApiOperation("查询汇总数据")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_SELECT"}, logical = Logical.OR)
    public Result<ContractRentDto> contractRentSum(
            @Validated ContractRentQueryDto contractRentQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            contractRentQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        ContractRentDto contractRentDto = this.contractRentService.contractRentSum(contractRentQueryDto);

        return R.success(contractRentDto);
    }
    @AdminLog("租金管理详情信息")
    @GetMapping(value = "/contractRentInfo")
    @ApiOperation("租金管理详情信息")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_SELECT"}, logical = Logical.OR)
    public Result<ContractRentDto> contractRentInfo(
            @ApiParam(name="id", value = "租金管理id", required = true, example = "1") @NotNull(message = "租金管理id不允许为空") @RequestParam Long id
    ) {
        ContractRentDto contractRentDto = this.contractRentService.contractRentInfo(id);
        return R.success(contractRentDto);
    }



    @AdminLog("新增租金管理")
    @PostMapping(value = "/add")
    @ApiOperation("新增租金管理")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody ContractRentEditDto contractRentEditDto){
        if (Objects.nonNull(contractRentEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        ContractRent contractRent = contractRentEditDto.convertTo();
        contractRent.setCreateTime(MyDateUtil.currentTimestamp());
        contractRent.setCreateUserName(AdminSessionHolder.getUserName());
        contractRent.setTenantId(AdminSessionHolder.getTenantId());

        this.contractRentService.create(contractRent, contractRentEditDto);

        return R.success();
    }

    @AdminLog("修改租金管理")
    @PutMapping(value = "/edit")
    @ApiOperation("修改租金管理")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ContractRentEditDto contractRentEditDto){
        if (Objects.isNull(contractRentEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        ContractRent contractRent = contractRentEditDto.convertTo();
        contractRent.setUpdateTime(MyDateUtil.currentTimestamp());
        contractRent.setUpdateUserName(AdminSessionHolder.getUserName());
        contractRent.setTenantId(AdminSessionHolder.getTenantId());

        contractRentService.modify(contractRent, contractRentEditDto);
        return R.success();
    }

    @AdminLog("批量删除租金管理")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除租金管理")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        contractRentService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除租金管理")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除租金管理")
    @RequiresPermissions(value = {"ADMIN", "CONTRACTRENT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "租金管理id", required = true, example = "1") @NotNull(message = "租金管理id不允许为空") @RequestParam Long id){
        contractRentService.deleteById(id);
        return R.success();
    }
}