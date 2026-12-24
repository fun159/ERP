package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.maindata.entity.Company;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.CompanyService;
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
* @date 2021-01-22
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/company")
@Api(value = "CompanyController", tags = "CompanyController", description = "公司模块")
public class CompanyController {

    @Autowired
    private CompanyService companyService;


    @AdminLog("查询公司")
    @GetMapping(value = "/companyList")
    @ApiOperation("查询公司")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CompanyDto>> companyList(
        @Validated PageParameter pageParameter,
        @Validated CompanyQueryDto companyQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            companyQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<CompanyDto> companyPageInfo = new PageInfo<>(this.companyService.list(companyQueryDto, pageParameter));
        return R.success(companyPageInfo);
    }

    @AdminLog("公司详情信息")
    @GetMapping(value = "/companyInfo")
    @ApiOperation("公司详情信息")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_SELECT"}, logical = Logical.OR)
    public Result<CompanyDto> companyInfo(
            @ApiParam(name="id", value = "公司id", required = true, example = "1") @NotNull(message = "公司id不允许为空") @RequestParam Long id
    ) {
        CompanyDto companyDto = this.companyService.companyInfo(id);
        return R.success(companyDto);
    }



    @AdminLog("新增公司")
    @PostMapping(value = "/add")
    @ApiOperation("新增公司")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CompanyEditDto companyEditDto){
        if (Objects.nonNull(companyEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Company company = companyEditDto.convertTo();
        company.setCreateTime(MyDateUtil.currentTimestamp());
        company.setCreateUserName(AdminSessionHolder.getUserName());
        company.setFirstPinyin(PinyinUtil.getAllFirstLetter(company.getName()));
        company.setFullPinyin(PinyinUtil.getPinYin(company.getName()));
//        company.setDeptId(AdminSessionHolder.getDeptId());
        company.setTenantId(AdminSessionHolder.getTenantId());

        this.companyService.save(company);

        return R.success();
    }

    @AdminLog("修改公司")
    @PutMapping(value = "/edit")
    @ApiOperation("修改公司")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CompanyEditDto companyEditDto){
        if (Objects.isNull(companyEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Company company = companyEditDto.convertTo();
        company.setUpdateTime(MyDateUtil.currentTimestamp());
        company.setUpdateUserName(AdminSessionHolder.getUserName());
        company.setFirstPinyin(PinyinUtil.getAllFirstLetter(company.getName()));
        company.setFullPinyin(PinyinUtil.getPinYin(company.getName()));
        company.setTenantId(AdminSessionHolder.getTenantId());
        companyService.update(company);
        return R.success();
    }

    @AdminLog("批量删除公司")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除公司")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        companyService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除公司")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除公司")
    @RequiresPermissions(value = {"ADMIN", "COMPANY_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "公司id", required = true, example = "1") @NotNull(message = "公司id不允许为空") @RequestParam Long id){
        companyService.logicalDeleteById(id);
        return R.success();
    }
}