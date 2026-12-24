package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.util.rest.HttpUtil;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormDefDto;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
public class FormDefApiTest extends BaseTest {


    @Autowired
    private FormDefApi formDefApi;


    @Autowired
    private RestTemplate restTemplate;


    @Test
    public void testQueryForms() {

        Result<WfPageInfo<FormDefDto>> wfPageInfoResult = this.formDefApi.queryForms(2L, "", "", 0, 10);
        log.info(">>>>>{}", wfPageInfoResult);
    }



    @Test
    public void testGetFormDef() {

        Result<FormDefDto> formDef = this.formDefApi.getFormDef(12L);
        log.info(">>>>>{}", new Gson().toJson(formDef));

    }




    @Test
    public void testHttpUtil1() {

        String test = HttpUtil.get("/api/forms/test", String.class, Collections.emptyMap());

        log.info(test);

    }

    @Test
    public void testHttpUtil2() {

        ParameterizedTypeReference<Result<MyPage<FormDefDto>>> resultParameterizedTypeReference
                = new ParameterizedTypeReference<Result<MyPage<FormDefDto>>>(){};

        String url = "/api/forms/list/{tenantId}?tenantId={tenantId}&name={name}&page={page}&limit={limit}";
        Map<String, Object> build = ImmutableMap.<String, Object>builder()
                .put("tenantId", 2)
                .put("name", "")
                .put("page", 0)
                .put("limit", 10)
                .build();


        Result<MyPage<FormDefDto>> pageInfoResult = HttpUtil.get(url, resultParameterizedTypeReference, build);


        log.info(">>>{}", new Gson().toJson(pageInfoResult));



    }

    @Test
    public void testHttpUtil3() {

        ParameterizedTypeReference<List<String>> parameterizedTypeReference = new ParameterizedTypeReference<List<String>>() {
        };

        List<String> strings = HttpUtil.get("/api/forms/test2", parameterizedTypeReference, Collections.emptyMap());

        log.info(">>>>{}", new Gson().toJson(strings));

    }



}
