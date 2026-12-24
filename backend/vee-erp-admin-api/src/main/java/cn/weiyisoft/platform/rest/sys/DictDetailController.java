package cn.weiyisoft.platform.rest.sys;


import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dto.DictDetailDto;
import cn.weiyisoft.platform.domain.sys.service.DictDetailService;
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
@RequestMapping("adminapi/dictDetail")
@Api(value = "DictDetailController", tags = "DictDetailController", description = "字典项")
public class DictDetailController {

    @Autowired
    private DictDetailService dictDetailService;



    @GetMapping(value = "/dictDetailList")
    @ApiOperation("查询字典项")
    public Result<Page<DictDetailDto>> dictDetailList(@ApiParam(name="dictName", value = "字典标签")@RequestParam(required = false) String dictName,
                                                      @Validated PageParameter pageParameter){

        PageHelper.startPage(ParameterUtil.getPage(pageParameter), ParameterUtil.getSize(pageParameter), ParameterUtil.getSort(pageParameter));

        PageInfo<DictDetailDto> dictDetailDtoPageInfo = new PageInfo<>(this.dictDetailService.findDictDetailDtos(dictName));
        Page<DictDetailDto> dictDetailDtoPage = new Page<>();
        BeanUtils.copyProperties(dictDetailDtoPageInfo, dictDetailDtoPage);

        return R.success(dictDetailDtoPage);

    }

    @RequiresPermissions(value = {"ADMIN", "DICT_ALL", "DICT_ADD"}, logical = Logical.OR)
    @AdminLog("新增字典详情")
    @PostMapping(value = "/add")
    @ApiOperation("新增字典详情")
    public Result<String> create(@Validated DictDetailDto resources){
        if (resources.getId() != null) {
            throw new BusException("新增加的字典已存在id");
        }

        this.dictDetailService.save(resources.convertTo());
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN", "DICT_ALL", "DICT_EDIT"}, logical = Logical.OR)
    @AdminLog("修改字典详情")
    @PutMapping(value = "/edit")
    @ApiOperation("修改字典详情")
    public Result<String> edit(@Validated DictDetailDto resources){
        dictDetailService.update(resources.convertTo());
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN", "DICT_ALL", "DICT_DELETE"}, logical = Logical.OR)
    @AdminLog("删除字典详情")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除字典详情")
    public Result<String> delete(@ApiParam(name="id", value = "id", required = true, example = "1") @NotNull(message = "id不允许为空")  @RequestParam Long id){
        dictDetailService.deleteById(id);
        return R.success();
    }






}
