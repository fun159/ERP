package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.InboundDetail;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.InboundDetailService;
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
@RequestMapping("adminapi/inboundDetail")
@Api(value = "InboundDetailController", tags = "InboundDetailController", description = "入库单明细模块")
public class InboundDetailController {

    @Autowired
    private InboundDetailService inboundDetailService;


    @AdminLog("查询入库单明细")
    @GetMapping(value = "/inboundDetailList")
    @ApiOperation("查询入库单明细")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<InboundDetailDto>> inboundDetailList(
        @Validated PageParameter pageParameter,
        @Validated InboundDetailQueryDto inboundDetailQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            inboundDetailQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<InboundDetailDto> inboundDetailPageInfo = new PageInfo<>(this.inboundDetailService.list(inboundDetailQueryDto, pageParameter));
        return R.success(inboundDetailPageInfo);
    }

    @AdminLog("入库单明细详情信息")
    @GetMapping(value = "/inboundDetailInfo")
    @ApiOperation("入库单明细详情信息")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_SELECT"}, logical = Logical.OR)
    public Result<InboundDetailDto> inboundDetailInfo(
            @ApiParam(name="id", value = "入库单明细id", required = true, example = "1") @NotNull(message = "入库单明细id不允许为空") @RequestParam Long id
    ) {
        InboundDetailDto inboundDetailDto = this.inboundDetailService.inboundDetailInfo(id);
        return R.success(inboundDetailDto);
    }



    @AdminLog("新增入库单明细")
    @PostMapping(value = "/add")
    @ApiOperation("新增入库单明细")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody InboundDetailEditDto inboundDetailEditDto){
        if (Objects.nonNull(inboundDetailEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        InboundDetail inboundDetail = inboundDetailEditDto.convertTo();
        inboundDetail.setTenantId(AdminSessionHolder.getTenantId());

        this.inboundDetailService.save(inboundDetail);

        return R.success();
    }

    @AdminLog("修改入库单明细")
    @PutMapping(value = "/edit")
    @ApiOperation("修改入库单明细")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody InboundDetailEditDto inboundDetailEditDto){
        if (Objects.isNull(inboundDetailEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        InboundDetail inboundDetail = inboundDetailEditDto.convertTo();
        inboundDetailService.update(inboundDetail);
        return R.success();
    }

    @AdminLog("批量删除入库单明细")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除入库单明细")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        inboundDetailService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除入库单明细")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除入库单明细")
    @RequiresPermissions(value = {"ADMIN", "INBOUNDDETAIL_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "入库单明细id", required = true, example = "1") @NotNull(message = "入库单明细id不允许为空") @RequestParam Long id){
        inboundDetailService.deleteById(id);
        return R.success();
    }
}