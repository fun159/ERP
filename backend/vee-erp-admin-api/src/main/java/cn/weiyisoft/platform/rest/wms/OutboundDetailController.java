package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.OutboundDetail;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.OutboundDetailService;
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
@RequestMapping("adminapi/outboundDetail")
@Api(value = "OutboundDetailController", tags = "OutboundDetailController", description = "出库单明细模块")
public class OutboundDetailController {

    @Autowired
    private OutboundDetailService outboundDetailService;


    @AdminLog("查询出库单明细")
    @GetMapping(value = "/outboundDetailList")
    @ApiOperation("查询出库单明细")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<OutboundDetailDto>> outboundDetailList(
        @Validated PageParameter pageParameter,
        @Validated OutboundDetailQueryDto outboundDetailQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            outboundDetailQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<OutboundDetailDto> outboundDetailPageInfo = new PageInfo<>(this.outboundDetailService.list(outboundDetailQueryDto, pageParameter));
        return R.success(outboundDetailPageInfo);
    }

    @AdminLog("出库单明细详情信息")
    @GetMapping(value = "/outboundDetailInfo")
    @ApiOperation("出库单明细详情信息")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_SELECT"}, logical = Logical.OR)
    public Result<OutboundDetailDto> outboundDetailInfo(
            @ApiParam(name="id", value = "出库单明细id", required = true, example = "1") @NotNull(message = "出库单明细id不允许为空") @RequestParam Long id
    ) {
        OutboundDetailDto outboundDetailDto = this.outboundDetailService.outboundDetailInfo(id);
        return R.success(outboundDetailDto);
    }



    @AdminLog("新增出库单明细")
    @PostMapping(value = "/add")
    @ApiOperation("新增出库单明细")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody OutboundDetailEditDto outboundDetailEditDto){
        if (Objects.nonNull(outboundDetailEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        OutboundDetail outboundDetail = outboundDetailEditDto.convertTo();
        outboundDetail.setTenantId(AdminSessionHolder.getTenantId());

        this.outboundDetailService.save(outboundDetail);

        return R.success();
    }

    @AdminLog("修改出库单明细")
    @PutMapping(value = "/edit")
    @ApiOperation("修改出库单明细")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody OutboundDetailEditDto outboundDetailEditDto){
        if (Objects.isNull(outboundDetailEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        OutboundDetail outboundDetail = outboundDetailEditDto.convertTo();
        outboundDetailService.update(outboundDetail);
        return R.success();
    }

    @AdminLog("批量删除出库单明细")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除出库单明细")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        outboundDetailService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除出库单明细")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除出库单明细")
    @RequiresPermissions(value = {"ADMIN", "OUTBOUNDDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "出库单明细id", required = true, example = "1") @NotNull(message = "出库单明细id不允许为空") @RequestParam Long id){
        outboundDetailService.deleteById(id);
        return R.success();
    }
}