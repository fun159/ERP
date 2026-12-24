package cn.weiyisoft.platform.gateway;

import cn.weiyisoft.platform.base.core.result.Result;
import com.github.lianjiatech.retrofit.spring.boot.annotation.RetrofitClient;
import retrofit2.http.GET;
import retrofit2.http.Query;

@RetrofitClient(baseUrl = "${wf.client.baseUrl}", readTimeoutMs = 10000)
public interface TaskApi {

    @GET("task/completeTaskWithApproval")
    Result<String> completeTaskWithApproval(
            @Query("taskId") String taskId,
            @Query("approval") Integer approval,
            @Query("comment") String comment,
            @Query("userId") Long userId
    );



}
