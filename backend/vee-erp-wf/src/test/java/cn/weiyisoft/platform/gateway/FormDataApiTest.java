package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formData.FormDataDto;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;

@Slf4j
public class FormDataApiTest extends BaseTest {


    @Autowired
    private FormDataApi formDataApi;



    @Test
    public void testCreate() {
        FormDataDto formDataDto = new FormDataDto();

        formDataDto.setFormId(12L);
        formDataDto.setFormData("{\"6a981843-143a-9c2e-722d-4375ffa84762\":\"张三\",\"71037dbc-4b20-272f-3255-565b6b9ff28d\":\"we\",\"69b0eb0d-5cf9-b258-2bc7-71c5ededb024\":\"wew\"}");
        Result<FormDataDto> formDataDtoResult = this.formDataApi.saveOrUpdate(formDataDto);
        log.info(">>>>{}", new Gson().toJson(formDataDtoResult));

    }

    @Test
    public void testQueryForms() {
        Result<WfPageInfo<FormDataDto>> wfPageInfoResult = this.formDataApi.formDataList(1L, 12L, 0, 10);
        log.info(">>>>{}", new Gson().toJson(wfPageInfoResult));
    }


    @Test
    public void testDelete() {
        Result<String> result = this.formDataApi.delete(19L);

        log.info(">>>>{}", new Gson().toJson(result));
    }

    @Test
    public void testFormData() {
        Result<FormDataDto> formDataDtoResult = this.formDataApi.formData(20L);

        log.info(">>>>{}", new Gson().toJson(formDataDtoResult));
    }

    @Test
    public void testBatchDelete() {
        Result<String> result = this.formDataApi.delete(new Long[] {21L, 20L});

        log.info(">>>>{}", new Gson().toJson(result));
    }
}
