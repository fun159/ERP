package cn.weiyisoft.platform.rest.sys;


import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dto.DictDto;
import cn.weiyisoft.platform.domain.sys.entity.Dict;
import cn.weiyisoft.platform.domain.sys.service.DictService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;

@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/dict")
@Api(value = "DictController", tags = "DictController", description = "字典")
public class DictController {

    @Autowired
    private DictService dictService;




    @GetMapping(value = "/dictList")
    @ApiOperation("查询字典")
    public Result<Page<DictDto>> dictList(@ApiParam(name="name", value = "角色名称") @RequestParam(required = false) String name,
                                          @ApiParam(name="remark", value = "描述") @RequestParam(required = false) String remark,
                                          @Validated PageParameter pageParameter){

        PageHelper.startPage(ParameterUtil.getPage(pageParameter), ParameterUtil.getSize(pageParameter), ParameterUtil.getSort(pageParameter));

        PageInfo<DictDto> dictDtoPageInfo = new PageInfo<>(this.dictService.findDictDtos(name, remark, AdminSessionHolder.getTenantId()));
        Page<DictDto> dictDtoPage = new Page<>();
        BeanUtils.copyProperties(dictDtoPageInfo, dictDtoPage);
        return R.success(dictDtoPage);
    }



    @RequiresPermissions(value = {"ADMIN", "DICT_CREATE"}, logical = Logical.OR)
    @AdminLog("新增字典")
    @PostMapping(value = "/add")
    @ApiOperation("新增字典")
    public Result<String> create(@Validated  DictDto resources){
        if (resources.getId() != null) {
            throw new BusException("字典已存在，不允许重复新增");
        }

        Dict dict = resources.convertTo();
        dict.setTenantId(AdminSessionHolder.getTenantId());

        this.dictService.save(dict);
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN", "DICT_EDIT"}, logical = Logical.OR)
    @AdminLog("修改字典")
    @PutMapping(value = "/edit")
    @ApiOperation("修改字典")
    public Result<String> edit(@Validated  DictDto resources){
        dictService.update(resources.convertTo());
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN", "DICT_DELETE"}, logical = Logical.OR)
    @AdminLog("删除字典")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除字典")
    public Result<String> delete(@ApiParam(name="id", value = "id", required = true, example = "1") @NotNull(message = "id不允许为空") @RequestParam Long id){
        dictService.deleteDictAndDetail(id);
        return R.success();
    }




}
