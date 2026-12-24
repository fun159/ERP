package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Config;
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2019-12-13
*/
@Data
@ApiModel
public class ConfigDto implements Serializable {

    private Long id;

    private Long tenantId;

    @ApiModelProperty(value = "key")
    private String configKey;

    @ApiModelProperty(value = "value")
    private String value;

    @ApiModelProperty(value = "状态   0：隐藏   1：显示")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    /**
    * 实体转dto
    *
    * @return
    */
    public Config convertTo() {
        return  new ConfigDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param config
    * @return
    */
    public static ConfigDto convertFrom(Config config) {

        ConfigDto configDto = new ConfigDtoConvert().reverse().convert(config);

        return configDto;

    }


    private static class ConfigDtoConvert extends  Converter<ConfigDto, Config> {


        @Override
        protected Config doForward(ConfigDto configDto) {
            Config config = new Config();
            BeanUtils.copyProperties(configDto, config);
            return config;
        }

        @Override
        protected ConfigDto doBackward(Config config) {
            ConfigDto configDto = new ConfigDto();
            BeanUtils.copyProperties(config, configDto);
            return configDto;
        }
    }
}