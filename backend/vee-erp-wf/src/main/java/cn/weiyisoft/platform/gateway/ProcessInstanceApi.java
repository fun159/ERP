package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.base.core.result.Result;
import com.github.lianjiatech.retrofit.spring.boot.annotation.RetrofitClient;
import retrofit2.http.GET;
import retrofit2.http.Query;

@RetrofitClient(baseUrl = "${wf.client.baseUrl}", readTimeoutMs = 100000)
public interface ProcessInstanceApi {

    @GET("processInstance/startProcessWithBusinessKey")
    Result<String> startProcessWithBusinessKey(
            @Query("processDefinitionKey") String processDefinitionKey,
            @Query("instanceName") String instanceName,
            @Query("instanceVariable") String instanceVariable,
            @Query("businessKey") String businessKey,
            @Query("orderSn") String orderSn,
            @Query("userId") Long userId
            );



}
