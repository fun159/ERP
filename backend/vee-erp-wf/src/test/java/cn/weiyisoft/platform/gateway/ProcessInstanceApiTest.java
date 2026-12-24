package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formData.FormDataDto;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class ProcessInstanceApiTest extends BaseTest {


    @Autowired
    private ProcessInstanceApi processInstanceApi;

    @Test
    public void testStartProcessWithBusinessKey() {
        Result<String> result = this.processInstanceApi.startProcessWithBusinessKey("Process_purchase",
                "采购流程001", "流程参数1", "purchase:1", "ordersn", 1L);
        log.info(">>>>>>{}", new Gson().toJson(result));

    }



}
