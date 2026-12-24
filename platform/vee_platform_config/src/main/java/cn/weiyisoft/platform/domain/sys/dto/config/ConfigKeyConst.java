package cn.weiyisoft.platform.domain.sys.dto.config;

public enum ConfigKeyConst {
    SPECIAL_CONF("个性化配置"),
    SMS_CONF("短信配置"),
    OSS_CONF("阿里OSS配置"),
    MP_CONF("微信公众号配置"),
    MA_CONF("微信小程序配置"),
    WX_MP_PAY_CONF("微信公众号支付配置"),
    WX_MA_PAY_CONF("微信小程序支付配置"),
    SPU_ATTRIBUTE_COF("自定义商品属性配置"),
    COMMISSION_COF("佣金配置"),
    SWITCH_CONF("开关配置"),
    SHOP_CONF("商店设置"),
    MP_TEMPLATE_MSG("公众号模板消息"),
    WX_OPEN_API_CONF("微信开放平台配置"),
    WX_OPEN_API_PAY_CONF("微信开放平台支付配置"),
    SMS_NOTIFY_CONF("后台通知配置"),
    ;
    private String label;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    ConfigKeyConst(String label) {
        this.label = label;
    }
}
