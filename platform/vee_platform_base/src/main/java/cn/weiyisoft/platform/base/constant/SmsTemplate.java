package cn.weiyisoft.platform.base.constant;

public enum SmsTemplate {


//    SMS_38465127
    reg("SMS_175270266"),   // 会员注册验证码：验证码：${code}，欢迎注册开通为伊软件，如非本人操作请忽略  SMS_182546579
    tenantReg("SMS_175270266"), // 商户登陆验证码：验证码：${code}，欢迎注册开通为伊软件，如非本人操作请忽略
    forgetPass("SMS_43905016"),  // 尊敬客户，您的验证码为${num},请在5分钟内按页面提示提交验证码，切勿将验证码泄露于他人。 SMS_182536446
    orderNotify("SMS_78340016"),  // 用户${mobilePhone}已支付订单${orderSn}，金额${amount}，支付方式：${payType}。 SMS_78340016
    settingTradePass("SMS_198676922"),  // 您正在设置交易密码，验证码为：${code}，该验证码5分钟内有效，请勿泄漏于他人。 SMS_198676922
    ;
    private String smsTplCode;

    public String getSmsTplCode() {
        return smsTplCode;
    }

    public void setSmsTplCode(String smsTplCode) {
        this.smsTplCode = smsTplCode;
    }

    SmsTemplate(String smsTplCode) {
        this.smsTplCode = smsTplCode;
    }
}
