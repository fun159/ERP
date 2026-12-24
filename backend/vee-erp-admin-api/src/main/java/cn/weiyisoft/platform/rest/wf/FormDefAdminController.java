package cn.weiyisoft.platform.rest.wf;

import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formData.FormDataDto;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormDefDto;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormMetaDto;
import cn.weiyisoft.platform.gateway.FormDefApi;
import cn.weiyisoft.platform.rest.WfBaseController;
import com.google.common.collect.Sets;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.session.mgt.eis.SessionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.SessionHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author lai
 * @date 2020-03-06
 */
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/formDef")
@Api(value = "FormDefAdminController", tags = "FormDefAdminController", description = "自定义表单模块")
public class FormDefAdminController extends WfBaseController {

    // 默认不显示在表头的类型
    private Set<String> HIDDEN_LIST_TYPE = Sets.newHashSet("html", "file", "img");



    @Autowired
    private FormDefApi formDefApi;


    @GetMapping(value = "/formDefList")
    @ApiOperation("查询自定义表单列表")
    @RequiresPermissions(value = {"ADMIN", "FORMDEF_SELECT"}, logical = Logical.OR)
    public Result<Page<FormDefDto>> formDefList(
            @Validated PageParameter pageParameter,
            @ApiParam(name = "tenantId", value = "商户id", required = false, example = "1")
            @RequestParam(required = false) Long tenantId,
            @ApiParam(name = "name", value = "表单名称", required = false, example = "测试")
            @RequestParam(required = false) String name,
            @ApiParam(name = "description", value = "表单描述", required = false, example = "测试")
            @RequestParam(required = false) String description
    ) {

        if (AdminSessionHolder.isSuperTenant()) {
            tenantId = Objects.nonNull(tenantId) ? tenantId : AdminSessionHolder.getTenantId();
        } else {
            tenantId = AdminSessionHolder.getTenantId();
        }


        Result<WfPageInfo<FormDefDto>> wfPageInfoResult = formDefApi.queryForms(tenantId, name, description, pageParameter.getPage() - 1, pageParameter.getSize());

        return super.convertPageResult(wfPageInfoResult);
    }

    @GetMapping(value = "/formMetaList")
    @ApiOperation("查询表头列表")
    public Result<List<FormMetaDto>> formMetaList(
            @ApiParam(name = "formDefId", value = "表单id", required = false, example = "1")
            @NotNull(message = "表单id不允许为空")
            @RequestParam Long formDefId
    ) {

        Result<FormDefDto> formDef = formDefApi.getFormDef(formDefId);
        List<FormMetaDto> formMetaDtos = formDef.getData().getFormMetaDtos();

        List<FormMetaDto> filterMetaDtos = formMetaDtos.stream()
                .filter(item -> Objects.nonNull(item.getOptions()) && item.getOptions().isShowInRow())
                .filter(item -> !HIDDEN_LIST_TYPE.contains(item.getType()))
                .collect(Collectors.toList());

        return R.success(filterMetaDtos);
    }

    @GetMapping(value = "/getFormDef")
    @ApiOperation("表单定义")
    public Result<FormDefDto> getFormDef(
            @ApiParam(name = "formDefId", value = "表单id", required = false, example = "1")
            @NotNull(message = "表单id不允许为空")
            @RequestParam Long formDefId
    ) {

        Result<FormDefDto> formDef = formDefApi.getFormDef(formDefId);

        return formDef;
    }

}