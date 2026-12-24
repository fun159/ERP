package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaEditDto;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaDto;
import cn.weiyisoft.platform.domain.sys.entity.Area;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.AreaService;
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
* @date 2020-05-25
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/area")
@Api(value = "AreaController", tags = "AreaController", description = "area模块")
public class AreaController {

    @Autowired
    private AreaService areaService;


    @AdminLog("查询area")
    @GetMapping(value = "/areaList")
    @ApiOperation("查询area")
    @RequiresPermissions(value = {"ADMIN", "AREA_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AreaDto>> areaList(
        @Validated PageParameter pageParameter,
        @Validated AreaQueryDto areaQueryDto
    ) {

        PageInfo<AreaDto> areaPageInfo = new PageInfo<>(this.areaService.list(areaQueryDto, pageParameter));
        return R.success(areaPageInfo);
    }

    @AdminLog("area详情信息")
    @GetMapping(value = "/areaInfo")
    @ApiOperation("area详情信息")
    @RequiresPermissions(value = {"ADMIN", "AREA_SELECT"}, logical = Logical.OR)
    public Result<AreaDto> areaInfo(
            @ApiParam(name="id", value = "areaid", required = true, example = "1") @NotNull(message = "areaid不允许为空") @RequestParam Long id
    ) {
        AreaDto areaDto = this.areaService.areaInfo(id);
        return R.success(areaDto);
    }



    @AdminLog("新增area")
    @PostMapping(value = "/add")
    @ApiOperation("新增area")
    @RequiresPermissions(value = {"ADMIN", "AREA_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody AreaEditDto areaEditDto){
        if (Objects.nonNull(areaEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Area area = areaEditDto.convertTo();

        this.areaService.save(area);

        return R.success();
    }

    @AdminLog("修改area")
    @PutMapping(value = "/edit")
    @ApiOperation("修改area")
    @RequiresPermissions(value = {"ADMIN", "AREA_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody AreaEditDto areaEditDto){
        if (Objects.isNull(areaEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Area area = areaEditDto.convertTo();
        areaService.update(area);
        return R.success();
    }

    @AdminLog("批量删除area")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除area")
    @RequiresPermissions(value = {"ADMIN", "AREA_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        areaService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除area")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除area")
    @RequiresPermissions(value = {"ADMIN", "AREA_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "areaid", required = true, example = "1") @NotNull(message = "areaid不允许为空") @RequestParam Long id){
        areaService.deleteById(id);
        return R.success();
    }
}