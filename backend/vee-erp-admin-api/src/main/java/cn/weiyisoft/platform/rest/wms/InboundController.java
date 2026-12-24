package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundEditDto;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundDto;
import cn.weiyisoft.platform.domain.wms.entity.Inbound;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.InboundService;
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
@RequestMapping("adminapi/inbound")
@Api(value = "InboundController", tags = "InboundController", description = "入库单模块")
public class InboundController {

    @Autowired
    private InboundService inboundService;


    @AdminLog("查询入库单")
    @GetMapping(value = "/inboundList")
    @ApiOperation("查询入库单")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<InboundDto>> inboundList(
        @Validated PageParameter pageParameter,
        @Validated InboundQueryDto inboundQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            inboundQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<InboundDto> inboundPageInfo = new PageInfo<>(this.inboundService.list(inboundQueryDto, pageParameter));
        return R.success(inboundPageInfo);
    }

    @AdminLog("入库单详情信息")
    @GetMapping(value = "/inboundInfo")
    @ApiOperation("入库单详情信息")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_SELECT"}, logical = Logical.OR)
    public Result<InboundDto> inboundInfo(
            @ApiParam(name="id", value = "入库单id", required = true, example = "1") @NotNull(message = "入库单id不允许为空") @RequestParam Long id
    ) {
        InboundDto inboundDto = this.inboundService.inboundInfo(id);
        return R.success(inboundDto);
    }



    @AdminLog("新增入库单")
    @PostMapping(value = "/add")
    @ApiOperation("新增入库单")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody InboundEditDto inboundEditDto){
        if (Objects.nonNull(inboundEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Inbound inbound = inboundEditDto.convertTo();
        inbound.setCreateTime(MyDateUtil.currentTimestamp());
        inbound.setCreateUserName(AdminSessionHolder.getUserName());
        inbound.setTenantId(AdminSessionHolder.getTenantId());

        this.inboundService.save(inbound);

        return R.success();
    }

    @AdminLog("修改入库单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改入库单")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody InboundEditDto inboundEditDto){
        if (Objects.isNull(inboundEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Inbound inbound = inboundEditDto.convertTo();
        inbound.setUpdateTime(MyDateUtil.currentTimestamp());
        inbound.setUpdateUserName(AdminSessionHolder.getUserName());
        inboundService.update(inbound);
        return R.success();
    }

    @AdminLog("批量删除入库单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除入库单")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        inboundService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除入库单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除入库单")
    @RequiresPermissions(value = {"ADMIN", "INBOUND_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "入库单id", required = true, example = "1") @NotNull(message = "入库单id不允许为空") @RequestParam Long id){
        inboundService.deleteById(id);
        return R.success();
    }
}