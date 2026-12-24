package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.core.result.Result;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class TaskApiTest extends BaseTest {


    @Autowired
    private TaskApi taskApi;

    @Test
    public void completeTaskWithApproval() {


        // http://localhost:8880/task/completeTaskWithApproval?approval=1&comment=fsdf

        //=http://localhost:8880/task/completeTaskWithApproval?taskId=50d735cc-7bcf-11eb-b3fb-7619f6e773bf&approval=1&comment=dss}
        Result<String> result = this.taskApi.completeTaskWithApproval("50d735cc-7bcf-11eb-b3fb-7619f6e773bf", 1,  "dss", null);
        log.info(">>>>>>{}", new Gson().toJson(result));

    }



}
