package cn.weiyisoft.platform.base.util;

import com.github.rholder.retry.*;
import com.google.common.base.Predicates;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * 重试利器
 *
 */
@Slf4j
public class RetryUtil {

    /**
     * 重试
     *
     * @param task 重试任务
     * @param attemptNumber 重试次数
     * @param fixedWaitTime 重试间间隔时长（秒）
     * @param maxEachExecuTime 每次重试最大执行时间（秒）
     * @param <T>
     * @return
     */
    public static <T> T retry(Callable<T> task, int attemptNumber, long fixedWaitTime, long maxEachExecuTime) throws Exception {
        Retryer<T> retryer = RetryerBuilder.<T>newBuilder()
                .retryIfException()
                .withWaitStrategy(WaitStrategies.fixedWait(fixedWaitTime, TimeUnit.SECONDS))
                .withStopStrategy(StopStrategies.stopAfterAttempt(attemptNumber))
                .withAttemptTimeLimiter(AttemptTimeLimiters.<T>fixedTimeLimit(maxEachExecuTime, TimeUnit.SECONDS))
                .withRetryListener(new RetryListener() {
                    @Override
                    public <V> void onRetry(Attempt<V> attempt) {
                        if (attempt.hasException()) {
                            log.info("第【{}】次重试失败", attempt.getAttemptNumber(), attempt.getExceptionCause());
                        }

                    }
                })
                .build();
        T result = null;
        try {
            result = retryer.call(task);
        } catch (ExecutionException | RetryException e) {
            log.error("重试失败", e);
            throw new Exception("执行失败");
        }

        return result;
    }

}
