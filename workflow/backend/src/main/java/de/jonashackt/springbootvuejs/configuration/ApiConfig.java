package de.jonashackt.springbootvuejs.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@ConfigurationProperties(prefix = "vee.flow.config.api")
@Validated
@Data
public class ApiConfig {
    //密钥
    private String secretKey;

    private String checkToken;
    private String fileUpload;

    //用户查询
    private String userQueryApi;
    //角色查询
    private String roleQueryApi;
    //组织查询
    private String organizationQueryApi;
    //组织下用户查询
    private String organizationUserQueryApi;
}
