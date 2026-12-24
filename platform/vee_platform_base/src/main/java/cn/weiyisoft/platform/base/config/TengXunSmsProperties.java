package cn.weiyisoft.platform.base.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author hong
 * @date 2019-07-27
 */

@Data
@ConfigurationProperties(prefix = "tx.sms")
@Component
public class TengXunSmsProperties {

    private int appId;

    private String appKey;

    private String smsSignature;

    private int templateIdCheckCode;

}
