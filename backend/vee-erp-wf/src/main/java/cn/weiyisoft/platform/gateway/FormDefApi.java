package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.base.util.rest.HttpUtil;
import cn.weiyisoft.platform.domain.wf.dto.UriConst;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormDefDto;
import com.google.common.collect.ImmutableMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Slf4j
@Component
public class FormDefApi {


    /**
     * 查询表单定义
     *
     * @param tenantId
     * @param name
     * @param description
     * @param page
     * @param limit
     * @return
     */
    public Result<WfPageInfo<FormDefDto>> queryForms(Long tenantId, String name, String description, int page, int limit) {

        Map<String, Object> params = ImmutableMap.of("tenantId", tenantId, "name", StringUtils.trimToEmpty(name), "page", page, "limit", limit);

        ParameterizedTypeReference<Result<WfPageInfo<FormDefDto>>> reference
                = new ParameterizedTypeReference<Result<WfPageInfo<FormDefDto>>>() {};

        Result<WfPageInfo<FormDefDto>> wfPageInfoResult = HttpUtil.get(UriConst.formDefList(), reference, params);


        return wfPageInfoResult;
    }

    /**
     * 获取表单定义明细信息
     *
     * @param formDefId
     * @return
     */
    public Result<FormDefDto> getFormDef(Long formDefId) {

        ParameterizedTypeReference<Result<FormDefDto>> type
                = new ParameterizedTypeReference<Result<FormDefDto>>() {};

        return HttpUtil.get(UriConst.formDef(), type, ImmutableMap.of("formId", formDefId));
    }



}
