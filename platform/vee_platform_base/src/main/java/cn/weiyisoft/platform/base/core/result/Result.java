package cn.weiyisoft.platform.base.core.result;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModelProperty;

/**
 * 统一API响应结果封装
 */
public class Result<T> {
    @ApiModelProperty(value = "错误编码（200=成功，400=失败，401=签名错误, 402=签名时间过期, 404=接口不存在，500=服务器内部错误，" +
            "550=业务异常, 551=参数校验错误，55005：登陆过期，需要重新登陆）",
            required = false)
    private int code;
    @ApiModelProperty(value = "具体的错误信息", required = false)
    private String msg;
    @ApiModelProperty(value = "业务信息", required = false)
    private T data;


    public Result<T> setCode(ResultCode resultCode) {
        this.code = resultCode.code;
        return this;
    }

    public int getCode() {
        return code;
    }

    public Result<T> setCode(int code) {
        this.code = code;
        return this;
    }

    public String getMsg() {
        return msg;
    }

    public Result<T> setMsg(String msg) {
        this.msg = msg;
        return this;
    }

    public T getData() {
        return data;
    }

    public Result<T> setData(T data) {
        this.data = data;
        return this;
    }



    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
