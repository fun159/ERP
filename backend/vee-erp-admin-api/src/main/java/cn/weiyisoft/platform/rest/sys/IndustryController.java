package cn.weiyisoft.platform.rest.sys;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryEditDto;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryDto;
import cn.weiyisoft.platform.domain.sys.entity.Industry;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.IndustryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/industry")
@Api(value = "IndustryController", tags = "IndustryController", description = "行业模块")
public class IndustryController {

    @Autowired
    private IndustryService industryService;


    @AdminLog("查询行业")
    @GetMapping(value = "/industryList")
    @ApiOperation("查询行业")
    @RequiresPermissions(value = {"ADMIN", "INDUSTRY_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<IndustryDto>> industryList(
        @Validated PageParameter pageParameter,
        @Validated IndustryQueryDto industryQueryDto
    ) {

        PageInfo<IndustryDto> industryPageInfo = new PageInfo<>(this.industryService.list(industryQueryDto, pageParameter));
        return R.success(industryPageInfo);
    }

    @AdminLog("新增行业")
    @PostMapping(value = "/add")
    @ApiOperation("新增行业")
    @RequiresPermissions(value = {"ADMIN", "INDUSTRY_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody IndustryEditDto industryEditDto){
        if (Objects.nonNull(industryEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Industry industry = industryEditDto.convertTo();
        industry.setCreateTime(MyDateUtil.currentTimestamp());
        industry.setCreateUserName(AdminSessionHolder.getUserName());
        industry.setFirstPinyin(PinyinUtil.getAllFirstLetter(industry.getName()));
        industry.setFullPinyin(PinyinUtil.getPinYin(industry.getName()));

        this.industryService.save(industry);

        return R.success();
    }

    @AdminLog("修改行业")
    @PutMapping(value = "/edit")
    @ApiOperation("修改行业")
    @RequiresPermissions(value = {"ADMIN", "INDUSTRY_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody IndustryEditDto industryEditDto){
        if (Objects.isNull(industryEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Industry industry = industryEditDto.convertTo();
        industry.setUpdateTime(MyDateUtil.currentTimestamp());
        industry.setUpdateUserName(AdminSessionHolder.getUserName());
        industry.setFirstPinyin(PinyinUtil.getAllFirstLetter(industry.getName()));
        industry.setFullPinyin(PinyinUtil.getPinYin(industry.getName()));
        industryService.update(industry);
        return R.success();
    }

    @AdminLog("批量删除行业")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除行业")
    @RequiresPermissions(value = {"ADMIN", "INDUSTRY_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        industryService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除行业")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除行业")
    @RequiresPermissions(value = {"ADMIN", "INDUSTRY_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "行业id", required = true, example = "1") @NotNull(message = "行业id不允许为空") @RequestParam Long id){
        industryService.logicalDeleteById(id);
        return R.success();
    }
}