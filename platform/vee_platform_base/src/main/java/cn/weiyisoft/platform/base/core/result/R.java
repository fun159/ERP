package cn.weiyisoft.platform.base.core.result;

/**
 * 响应结果生成工具
 */

public class R {
    private static final String DEFAULT_SUCCESS_MESSAGE = "SUCCESS";

    public static<T> Result<T> success() {
        return new Result<T>()
                .setCode(ResultCode.SUCCESS)
                .setMsg(DEFAULT_SUCCESS_MESSAGE);
    }

    public static <T> Result<T> success(T data) {
        return new Result<T>()
                .setCode(ResultCode.SUCCESS)
                .setMsg(DEFAULT_SUCCESS_MESSAGE)
                .setData(data);

    }

    public static<T> Result<T> fail(String message) {
        return new Result<T>()
                .setCode(ResultCode.FAIL)
                .setMsg(message);
    }

    public static <T> Result<T> fail(ResultCode resultCode, String message) {
        return new Result<T>()
                .setCode(resultCode)
                .setMsg(message);
    }
    public static <T> Result<T> fail(ResultCode resultCode, String message,T data) {
        return new Result<T>()
                .setCode(resultCode)
                .setData(data)
                .setMsg(message);
    }

}
