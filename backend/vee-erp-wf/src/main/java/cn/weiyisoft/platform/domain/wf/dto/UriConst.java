package cn.weiyisoft.platform.domain.wf.dto;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 接口路径
 */
@Component
public class UriConst {

    private static String WF_BASE_URI;

    public String getWfBaseUri() {
        return WF_BASE_URI;
    }

    @Value("${wf.baseUrl:}")
    public void setWfBaseUri(String wfBaseUri) {
        UriConst.WF_BASE_URI = wfBaseUri;
    }


    public static String formDefList() {
        return String.format("%s%s", WF_BASE_URI, "/api/forms/list/{tenantId}?name={name}&page={page}&limit={limit}");
    }

    public static String formDef() {
        return String.format("%s%s", WF_BASE_URI, "/api/forms/{formId}");
    }

    public static String formDataList() {
        return String.format("%s%s", WF_BASE_URI, "/api/form/data/list/{tenantId}/{formId}?&page={page}&limit={limit}");
    }
    public static String formDataCreate() {
        return String.format("%s%s", WF_BASE_URI, "/api/form/data/create");
    }
    public static String formData() {
        return String.format("%s%s", WF_BASE_URI, "/api/form/data/{formDataId}");
    }
    public static String batchDeleteFromData() {
        return String.format("%s%s", WF_BASE_URI, "/api/form/data/batchDelete");
    }




}
