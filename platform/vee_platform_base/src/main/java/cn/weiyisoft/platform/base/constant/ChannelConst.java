package cn.weiyisoft.platform.base.constant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 渠道(1:微信小程序，2:微信公众号，3:支付宝小程序, 4:抖音小程序)
 */

public enum ChannelConst {
    WEIXIN_MA("1"),
    WEIXIN_MP("2"),
    ALIPAY_MA("3"),
    DOUYIN_MA("4"),
    PC("5"),

    ;
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    ChannelConst(String code) {
        this.code = code;
    }}



