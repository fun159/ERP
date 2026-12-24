package cn.weiyisoft.platform.domain.tools.dto;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class OssConfig {
    private String aliyunAccessKeyId;
    private String aliyunAccessKeySecret;
    private String aliyunBucketName;
    private String aliyunDomain;
    private String aliyunEndPoint;
    private String aliyunPrefix;
}
