package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundEditDto;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundDto;
import cn.weiyisoft.platform.domain.wms.entity.Outbound;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.OutboundService;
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
@RequestMapping("adminapi/outbound")
@Api(value = "OutboundController", tags = "OutboundController", description = "出库单模块")
public class OutboundController {

    @Autowired
    private OutboundService outboundService;


    @AdminLog("查询出库单")
    @GetMapping(value = "/outboundList")
    @ApiOperation("查询出库单")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<OutboundDto>> outboundList(
        @Validated PageParameter pageParameter,
        @Validated OutboundQueryDto outboundQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            outboundQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<OutboundDto> outboundPageInfo = new PageInfo<>(this.outboundService.list(outboundQueryDto, pageParameter));
        return R.success(outboundPageInfo);
    }

    @AdminLog("出库单详情信息")
    @GetMapping(value = "/outboundInfo")
    @ApiOperation("出库单详情信息")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_SELECT"}, logical = Logical.OR)
    public Result<OutboundDto> outboundInfo(
            @ApiParam(name="id", value = "出库单id", required = true, example = "1") @NotNull(message = "出库单id不允许为空") @RequestParam Long id
    ) {
        OutboundDto outboundDto = this.outboundService.outboundInfo(id);
        return R.success(outboundDto);
    }



    @AdminLog("新增出库单")
    @PostMapping(value = "/add")
    @ApiOperation("新增出库单")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody OutboundEditDto outboundEditDto){
        if (Objects.nonNull(outboundEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Outbound outbound = outboundEditDto.convertTo();
        outbound.setCreateTime(MyDateUtil.currentTimestamp());
        outbound.setCreateUserName(AdminSessionHolder.getUserName());
        outbound.setTenantId(AdminSessionHolder.getTenantId());

        this.outboundService.save(outbound);

        return R.success();
    }

    @AdminLog("修改出库单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改出库单")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody OutboundEditDto outboundEditDto){
        if (Objects.isNull(outboundEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Outbound outbound = outboundEditDto.convertTo();
        outbound.setUpdateTime(MyDateUtil.currentTimestamp());
        outbound.setUpdateUserName(AdminSessionHolder.getUserName());
        outboundService.update(outbound);
        return R.success();
    }

    @AdminLog("批量删除出库单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除出库单")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        outboundService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除出库单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除出库单")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUND_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "出库单id", required = true, example = "1") @NotNull(message = "出库单id不允许为空") @RequestParam Long id){
        outboundService.deleteById(id);
        return R.success();
    }
}