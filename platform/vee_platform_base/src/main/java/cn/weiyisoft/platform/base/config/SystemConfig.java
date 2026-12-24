package cn.weiyisoft.platform.base.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "system")
public class SystemConfig {

    private String name = "system";


    // 判断文本相似度距离阈值
    private Double distanceThreshold = 0.2;



    // token超时时间
    private Integer tokenExpire = 172800;

    private String defaultPassword;

}
