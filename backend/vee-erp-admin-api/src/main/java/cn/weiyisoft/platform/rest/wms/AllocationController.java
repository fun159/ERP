package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationDto;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationEditDto;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Allocation;
import cn.weiyisoft.platform.domain.wms.service.AllocationService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
 * @author lhs
 * @date 2020-12-05
 */
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/allocation")
@Api(value = "AllocationController", tags = "AllocationController", description = "调拨模块")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;


    @AdminLog("查询调拨")
    @GetMapping(value = "/allocationList")
    @ApiOperation("查询调拨")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AllocationDto>> allocationList(
        @Validated PageParameter pageParameter,
        @Validated AllocationQueryDto allocationQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            allocationQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AllocationDto> allocationPageInfo = new PageInfo<>(this.allocationService.list(allocationQueryDto, pageParameter));
        return R.success(allocationPageInfo);
    }

    @AdminLog("调拨详情信息")
    @GetMapping(value = "/allocationInfo")
    @ApiOperation("调拨详情信息")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_SELECT"}, logical = Logical.OR)
    public Result<AllocationDto> allocationInfo(
            @ApiParam(name="id", value = "调拨id", required = true, example = "1") @NotNull(message = "调拨id不允许为空") @RequestParam Long id
    ) {
        AllocationDto allocationDto = this.allocationService.allocationInfo(id);
        return R.success(allocationDto);
    }



    @AdminLog("新增调拨")
    @PostMapping(value = "/add")
    @ApiOperation("新增调拨")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody AllocationEditDto allocationEditDto){
        if (Objects.nonNull(allocationEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Allocation allocation = allocationEditDto.convertTo();
        allocation.setCreateTime(MyDateUtil.currentTimestamp());
        allocation.setCreateUserName(AdminSessionHolder.getUserName());
        allocation.setTenantId(AdminSessionHolder.getTenantId());

        this.allocationService.create(allocation, allocationEditDto);

        return R.success();
    }

    @AdminLog("修改调拨")
    @PutMapping(value = "/edit")
    @ApiOperation("修改调拨")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody AllocationEditDto allocationEditDto){
        throw new BusException("不允许修改调拨单");

        /*if (Objects.isNull(allocationEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Allocation allocation = allocationEditDto.convertTo();
        allocation.setUpdateTime(MyDateUtil.currentTimestamp());
        allocation.setUpdateUserName(AdminSessionHolder.getUserName());
        allocation.setTenantId(AdminSessionHolder.getTenantId());
        allocationService.update(allocation);
        return R.success();*/
    }

    @AdminLog("批量删除调拨")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除调拨")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        allocationService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除调拨")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除调拨")
    @RequiresPermissions(value = {"ADMIN", "ALLOCATION_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "调拨id", required = true, example = "1") @NotNull(message = "调拨id不允许为空") @RequestParam Long id){
        allocationService.deleteById(id);
        return R.success();
    }
}