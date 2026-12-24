package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandDto;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-18
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/brand")
@Api(value = "BrandController", tags = "BrandController", description = "品牌模块")
public class BrandController {

    @Autowired
    private BrandService brandService;


    @AdminLog("查询品牌")
    @GetMapping(value = "/brandList")
    @ApiOperation("查询品牌")
    @RequiresPermissions(value = {"ADMIN", "BRAND_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<BrandDto>> brandList(
        @Validated PageParameter pageParameter,
        @Validated BrandQueryDto brandQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            brandQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<BrandDto> brandPageInfo = new PageInfo<>(this.brandService.list(brandQueryDto, pageParameter));
        return R.success(brandPageInfo);
    }

    @AdminLog("新增品牌")
    @PostMapping(value = "/add")
    @ApiOperation("新增品牌")
    @RequiresPermissions(value = {"ADMIN", "BRAND_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody BrandEditDto brandEditDto){
        if (Objects.nonNull(brandEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Brand brand = brandEditDto.convertTo();
        brand.setCreateTime(MyDateUtil.currentTimestamp());
        brand.setCreateUserName(AdminSessionHolder.getUserName());
        brand.setFirstPinyin(PinyinUtil.getAllFirstLetter(brand.getName()));
        brand.setFullPinyin(PinyinUtil.getPinYin(brand.getName()));
        brand.setTenantId(AdminSessionHolder.getTenantId());

        this.brandService.save(brand);

        return R.success();
    }

    @AdminLog("修改品牌")
    @PutMapping(value = "/edit")
    @ApiOperation("修改品牌")
    @RequiresPermissions(value = {"ADMIN", "BRAND_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody BrandEditDto brandEditDto){
        if (Objects.isNull(brandEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Brand brand = brandEditDto.convertTo();
        brand.setUpdateTime(MyDateUtil.currentTimestamp());
        brand.setUpdateUserName(AdminSessionHolder.getUserName());
        brand.setFirstPinyin(PinyinUtil.getAllFirstLetter(brand.getName()));
        brand.setFullPinyin(PinyinUtil.getPinYin(brand.getName()));
        brandService.update(brand);
        return R.success();
    }

    @AdminLog("批量删除品牌")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除品牌")
    @RequiresPermissions(value = {"ADMIN", "BRAND_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        brandService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除品牌")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除品牌")
    @RequiresPermissions(value = {"ADMIN", "BRAND_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "品牌id", required = true, example = "1") @NotNull(message = "品牌id不允许为空") @RequestParam Long id){
        brandService.logicalDeleteById(id);
        return R.success();
    }
}