package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.currencyType.CurrencyTypeDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import cn.weiyisoft.platform.domain.maindata.entity.CurrencyType;
import cn.weiyisoft.platform.domain.maindata.service.CurrencyTypeService;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-15 11:18
 **/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/currencyType")
@Api(value = "CurrencyTypeController", tags = "CurrencyTypeController", description = "币种模块")
public class CurrencyTypeController {

    @Autowired
    private CurrencyTypeService currencyTypeService;


    @AdminLog("查询币种")
    @GetMapping(value = "/currencyTypeList")
    @ApiOperation("查询币种")
    @RequiresPermissions(value = {"ADMIN", "CURRENCYTYPE_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CurrencyTypeDto>> currencyTypeList(
            @Validated PageParameter pageParameter,
            @Validated CurrencyTypeDto currencyTypeDto
    ) {
        PageInfo<CurrencyTypeDto> currencyTypePageInfo = new PageInfo<>(this.currencyTypeService.list(currencyTypeDto, pageParameter));

        return R.success(currencyTypePageInfo);
    }


    @AdminLog("新增币种")
    @PostMapping(value = "/add")
    @ApiOperation("新增币种")
    @RequiresPermissions(value = {"ADMIN", "CURRENCYTYPE_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CurrencyTypeDto currencyTypeDto) {

        if (Objects.nonNull(currencyTypeDto.getId())) {
            return R.fail("该记录已存在");
        }

        CurrencyTypeDto ct=currencyTypeService.getCurrencyTypeByName(currencyTypeDto.getName());
        if (Objects.nonNull(ct) && Objects.nonNull(ct.getId())) {
            return R.fail("该币种名称已存在，请重新输入");
        }

        //校验是否默认币种
        if(currencyTypeDto.getIsDefault()==1){
            //把其他币种设置为不默认币种
            currencyTypeService.updateIsDefault();
        }

        CurrencyType currencyType = currencyTypeDto.convertTo();
        currencyType.setCreateTime(MyDateUtil.currentTimestamp());
        currencyType.setCreateUserName(AdminSessionHolder.getUserName());
        currencyType.setFirstPinyin(PinyinUtil.getAllFirstLetter(currencyType.getName()));
        currencyType.setFullPinyin(PinyinUtil.getPinYin(currencyType.getName()));
        currencyType.setTenantId(AdminSessionHolder.getTenantId());

        this.currencyTypeService.save(currencyType);

        return R.success();
    }

    @AdminLog("修改币种")
    @PutMapping(value = "/edit")
    @ApiOperation("修改币种")
    @RequiresPermissions(value = {"ADMIN", "CURRENCYTYPE_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CurrencyTypeDto currencyTypeDto) {
        if (Objects.isNull(currencyTypeDto.getId())) {
            return R.fail("id不允许为空");
        }

        CurrencyTypeDto ct=currencyTypeService.getCurrencyTypeByName(currencyTypeDto.getName());
        if (Objects.nonNull(ct) && Objects.nonNull(ct.getId()) && !ct.getId().equals(currencyTypeDto.getId())) {
            return R.fail("该币种名称已存在，请重新输入");
        }

        if(currencyTypeDto.getIsDefault()==1){
            //把其他币种设置为不默认币种
            currencyTypeService.updateIsDefault();
        }

        CurrencyType currencyType = currencyTypeDto.convertTo();
        currencyType.setUpdateTime(MyDateUtil.currentTimestamp());
        currencyType.setUpdateUserName(AdminSessionHolder.getUserName());
        currencyType.setFirstPinyin(PinyinUtil.getAllFirstLetter(currencyType.getName()));
        currencyType.setFullPinyin(PinyinUtil.getPinYin(currencyType.getName()));
        currencyTypeService.update(currencyType);
        return R.success();
    }

    @AdminLog("批量删除币种")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除币种")
    @RequiresPermissions(value = {"ADMIN", "CURRENCYTYPE_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids) {
        currencyTypeService.editByDeleteIds(ids);
        return R.success();
    }

    @AdminLog("删除币种")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除币种")
    @RequiresPermissions(value = {"ADMIN", "CURRENCYTYPE_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name = "id", value = "币种id", required = true, example = "1") @NotNull(message = "币种id不允许为空") @RequestParam Long id) {
        List<Long> ids=new ArrayList<>();
        ids.add(id);
        currencyTypeService.editByDeleteIds(ids);
        return R.success();
    }
}
