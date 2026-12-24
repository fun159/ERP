package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitDto;
import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/unit")
@Api(value = "UnitController", tags = "UnitController", description = "单位模块")
public class UnitController {

    @Autowired
    private UnitService unitService;


    @AdminLog("查询单位")
    @GetMapping(value = "/unitList")
    @ApiOperation("查询单位")
    @RequiresPermissions(value = {"ADMIN", "UNIT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<UnitDto>> unitList(
        @Validated PageParameter pageParameter,
        @Validated UnitQueryDto unitQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            unitQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<UnitDto> unitPageInfo = new PageInfo<>(this.unitService.list(unitQueryDto, pageParameter));
        return R.success(unitPageInfo);
    }

    @AdminLog("新增单位")
    @PostMapping(value = "/add")
    @ApiOperation("新增单位")
    @RequiresPermissions(value = {"ADMIN", "UNIT_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody UnitEditDto unitEditDto){
        if (Objects.nonNull(unitEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Unit unit = unitEditDto.convertTo();
        unit.setCreateTime(MyDateUtil.currentTimestamp());
        unit.setCreateUserName(AdminSessionHolder.getUserName());
        unit.setFirstPinyin(PinyinUtil.getAllFirstLetter(unit.getName()));
        unit.setFullPinyin(PinyinUtil.getPinYin(unit.getName()));
        unit.setTenantId(AdminSessionHolder.getTenantId());

        this.unitService.save(unit);

        return R.success();
    }

    @AdminLog("批量新增")
    @PostMapping(value = "/batchCreate")
    @ApiOperation("批量新增")
    public Result<String> batchCreate(@RequestBody @Validated List<String> goodsUnitList){

        if (CollectionUtils.isEmpty(goodsUnitList)) {
            throw new BusException("单位不允许为空");
        }

        this.unitService.batchCreate(goodsUnitList, AdminSessionHolder.getTenantId());

        return R.success();
    }

    @AdminLog("修改单位")
    @PutMapping(value = "/edit")
    @ApiOperation("修改单位")
    @RequiresPermissions(value = {"ADMIN", "UNIT_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody UnitEditDto unitEditDto){
        if (Objects.isNull(unitEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Unit unit = unitEditDto.convertTo();
        unit.setUpdateTime(MyDateUtil.currentTimestamp());
        unit.setUpdateUserName(AdminSessionHolder.getUserName());
        unit.setFirstPinyin(PinyinUtil.getAllFirstLetter(unit.getName()));
        unit.setFullPinyin(PinyinUtil.getPinYin(unit.getName()));
        unitService.update(unit);
        return R.success();
    }

    @AdminLog("批量删除单位")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除单位")
    @RequiresPermissions(value = {"ADMIN", "UNIT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        unitService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除单位")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除单位")
    @RequiresPermissions(value = {"ADMIN", "UNIT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "单位id", required = true, example = "1") @NotNull(message = "单位id不允许为空") @RequestParam Long id){
        unitService.logicalDeleteById(id);
        return R.success();
    }
}