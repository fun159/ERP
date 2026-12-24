package cn.weiyisoft.platform.base.core.result;

/**
 * 响应码枚举，参考HTTP状态码的语义
 */
public enum ResultCode {
    SUCCESS(200),//成功
    FAIL(400),//失败
    SIGN_ERROR(401),//未认证（签名错误）
    TIME_EXPIRED(402),// (402) 时间超时
    UNAUTHORIZATION(403),// 没有权限
    NOT_FOUND(404),//接口不存在

    INTERNAL_SERVER_ERROR(500),// 服务器内部错误
    BUS_EXCEPTION(550),// 业务异常
    PARAM_INVALID(551),// 参数错误



    BUS_TOKEN_INVALID(55005), // token过期，需要重新登陆
    MEMBER_DENY(55007), // 会员审核不通过

    BUS_CHECK_CODE_INVALID(65005), // 验证码过期,需要重新获取

    BUS_OPEN_ID_NOT_BINDED(55006); // 未绑定微信openid




    public int code;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    ResultCode(int code) {
        this.code = code;
    }
}
