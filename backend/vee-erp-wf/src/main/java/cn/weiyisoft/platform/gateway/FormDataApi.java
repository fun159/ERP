package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.util.rest.HttpUtil;
import cn.weiyisoft.platform.domain.wf.dto.UriConst;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formData.FormDataDto;
import com.google.common.collect.ImmutableMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Map;

@Slf4j
@Component
public class FormDataApi {

    /**
     * 查询表单数据
     *
     * @param tenantId
     * @param formId
     * @param page
     * @param limit
     * @return
     */
    public Result<WfPageInfo<FormDataDto>> formDataList(
            Long tenantId,
            Long formId,
            int page,
            int limit
    ) {
        Map<String, Object> params = ImmutableMap.of("tenantId", tenantId, "formId", formId, "page", page, "limit", limit);

        ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>> reference
                = new ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>>() {};


        return HttpUtil.get(UriConst.formDataList(), reference, params);

    }

    /**
     * 保存表单数据
     *
     * @param formData
     */
    public Result<FormDataDto> saveOrUpdate(FormDataDto formData) {

        ParameterizedTypeReference<Result<FormDataDto>> type
                = new ParameterizedTypeReference<Result<FormDataDto>>() {};

        Result<FormDataDto> result = HttpUtil.post(UriConst.formDataCreate(), formData, type, Collections.emptyMap());


        return result;
    }


    /**
     * 获取表单数据
     *
     * @param formDataId
     */
    public Result<FormDataDto> formData(Long formDataId) {

        ParameterizedTypeReference<Result<FormDataDto>> type
                = new ParameterizedTypeReference<Result<FormDataDto>>() {};
        Map<String, Long> parameterMap = ImmutableMap.of("formDataId", formDataId);

        Result<FormDataDto> result = HttpUtil.get(UriConst.formData(), type, parameterMap);


        return result;
    }


    /**
     * 删除表单数据
     *
     * @param formDataId
     */
    public Result<String> delete(Long formDataId) {
        ParameterizedTypeReference<Result<String>> type
                = new ParameterizedTypeReference<Result<String>>() {};

        Map<String, Long> parameterMap = ImmutableMap.of("formDataId", formDataId);

        Result<String> result = HttpUtil.delete(UriConst.formData(), null, type, parameterMap);


        return result;
    }

    /**
     * 批量删除表单数据
     *
     * @param formDataIds
     */
    public Result<String> delete(Long[] formDataIds) {

        ParameterizedTypeReference<Result<String>> type
                = new ParameterizedTypeReference<Result<String>>() {};

        Result<String> result = HttpUtil.delete(UriConst.batchDeleteFromData(), formDataIds, type, Collections.emptyMap());
        return result;
    }



}
