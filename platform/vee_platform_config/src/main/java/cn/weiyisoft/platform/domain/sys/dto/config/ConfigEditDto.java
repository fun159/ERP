package cn.weiyisoft.platform.domain.sys.dto.config;

import cn.weiyisoft.platform.domain.sys.entity.Config;
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-20
*/
@Data
@ApiModel
public class ConfigEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "key不允许为空")
    @ApiModelProperty(value = "key(SPECIAL_CONF:个性化配置，SMS_CONF:短信配置，OSS_CONF:阿里OSS配置，MP_CONF:微信小程序配置， SPU_ATTRIBUTE_COF:自定义商品属性配置)")
    private String configKey;

    @NotBlank(message = "值不允许为空")
    @ApiModelProperty(value = "value(json)")
    private String value;

    @NotNull(message = "状态不允许为空")
    @ApiModelProperty(value = "状态   0：禁用   1：启用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "应用编码")
    private String appCode;


    /**
    * 实体转dto
    *
    * @return
    */
    public Config convertTo() {
        return  new ConfigEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param config
    * @return
    */
    public static ConfigEditDto convertFrom(Config config) {

        ConfigEditDto configEditDto = new ConfigEditDtoConvert().reverse().convert(config);

        return configEditDto;

    }


    private static class ConfigEditDtoConvert extends  Converter<ConfigEditDto, Config> {


        @Override
        protected Config doForward(ConfigEditDto configEditDto) {
            Config config = new Config();
            BeanUtils.copyProperties(configEditDto, config);
            return config;
        }

        @Override
        protected ConfigEditDto doBackward(Config config) {
            ConfigEditDto configEditDto = new ConfigEditDto();
            BeanUtils.copyProperties(config, configEditDto);
            return configEditDto;
        }
    }
}