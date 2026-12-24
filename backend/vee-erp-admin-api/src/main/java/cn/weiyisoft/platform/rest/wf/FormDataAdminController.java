package cn.weiyisoft.platform.rest.wf;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandEditDto;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formData.FormDataDto;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormDefDto;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormMetaDto;
import cn.weiyisoft.platform.gateway.FormDataApi;
import cn.weiyisoft.platform.gateway.FormDefApi;
import cn.weiyisoft.platform.rest.WfBaseController;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/formData")
@Api(value = "FormDataAdminController", tags = "FormDataAdminController", description = "自定义表单数据模块")
public class FormDataAdminController extends WfBaseController {


    @Autowired
    private FormDataApi formDataApi;

    @Autowired
    private FormDefApi formDefApi;




    @GetMapping(value = "/formDataList")
    @ApiOperation("查询表单数据列表")
    public Result<Page<Map<String, Object>>> formDataList(
        @Validated PageParameter pageParameter,
        @ApiParam(name = "tenantId", value = "商户id", required = false, example = "1")
            @RequestParam(required = false) Long tenantId,
        @ApiParam(name = "formDefId", value = "表单id", required = false, example = "1")
            @NotNull(message = "表单id不允许为空")
            @RequestParam Long formDefId
        ) {

        if (AdminSessionHolder.isSuperTenant()) {
            tenantId = Objects.nonNull(tenantId) ? tenantId : AdminSessionHolder.getTenantId();
        } else {
            tenantId = AdminSessionHolder.getTenantId();
        }


        Result<WfPageInfo<FormDataDto>> wfPageInfoResult = this.formDataApi.formDataList(tenantId, formDefId, pageParameter.getPage() - 1, pageParameter.getSize());

        Result<Page<FormDataDto>> pageResult = super.convertPageResult(wfPageInfoResult);
        Page<FormDataDto> data = pageResult.getData();
        List<FormDataDto> list = data.getList();

        List<Map<String, Object>> dataMaps = list.stream().map(item -> {
            Map<String, Object> map = Maps.newHashMap();
            map.put("id", item.getId());
            if (StringUtils.isNotBlank(item.getFormData())) {
                Map<String, Object> dataMap = new Gson().fromJson(item.getFormData(), new TypeToken<Map<String, Object>>() {}.getType());
                map.putAll(dataMap);
            }
            return map;
        }).collect(Collectors.toList());

        Page<Map<String, Object>> mapPage = new Page<>();
        BeanUtils.copyProperties(data, mapPage);
        mapPage.setList(dataMaps);

        return R.success(mapPage);
    }

    @GetMapping(value = "/formData")
    @ApiOperation("查询表单数据列表")
    public Result<FormDataDto> formData(
            @ApiParam(name = "formDataId", value = "表单id", required = false, example = "1")
            @NotNull(message = "表单id不允许为空")
            @RequestParam Long formDataId
    ) {

        return formDataApi.formData(formDataId);

    }

    @AdminLog("新增表单数据")
    @PostMapping(value = "/add")
    @ApiOperation("新增表单数据")
    public Result<String> create(@Validated @RequestBody FormDataDto formDataDto){
        if (Objects.nonNull(formDataDto.getId())) {
            throw new BusException("该记录已存在");
        }

        this.formDataApi.saveOrUpdate(formDataDto);

        return R.success();
    }

    @AdminLog("修改表单数据")
    @PutMapping(value = "/edit")
    @ApiOperation("修改表单数据")
    public Result<String> update(@Validated @RequestBody FormDataDto formDataDto){
        if (Objects.isNull(formDataDto.getId())) {
            throw new BusException("id不允许为空");
        }

        this.formDataApi.saveOrUpdate(formDataDto);
        return R.success();
    }

    @AdminLog("批量删除表单数据")
    @DeleteMapping(value = "/batchDelete")
    @ApiOperation("批量删除表单数据")
    @RequiresPermissions(value = {"ADMIN", "BRAND_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        this.formDataApi.delete(ids.toArray(new Long[ids.size()]));
        return R.success();
    }

    @AdminLog("删除表单数据")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除表单数据")
    @RequiresPermissions(value = {"ADMIN", "BRAND_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "表单数据id", required = true, example = "1") @NotNull(message = "表单数据id不允许为空") @RequestParam Long id){
        this.formDataApi.delete(id);
        return R.success();
    }






}