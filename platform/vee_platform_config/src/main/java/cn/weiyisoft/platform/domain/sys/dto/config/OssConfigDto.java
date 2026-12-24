package cn.weiyisoft.platform.domain.sys.dto.config;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel
public class OssConfigDto {

    @ApiModelProperty(value = "endpoint")
    private String endpoint ;

    @ApiModelProperty(value = "accessKeyId")
    private String accessKeyId ;

    @ApiModelProperty(value = "accessKeySecret")
    private String accessKeySecret ;

    @ApiModelProperty(value = "bucket")
    private String bucket;

    @ApiModelProperty(value = "domain")
    private String domain;

    @ApiModelProperty(value = "存储文件夹(不需要/开头)")
    private String ossPrefix;



}
