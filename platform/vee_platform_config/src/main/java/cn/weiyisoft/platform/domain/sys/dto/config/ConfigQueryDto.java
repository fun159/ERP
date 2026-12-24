package cn.weiyisoft.platform.domain.sys.dto.config;

import cn.weiyisoft.platform.domain.sys.entity.Config;
import com.google.gson.Gson;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.Objects;

import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2020-02-20
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class ConfigQueryDto implements Serializable {


    @ApiModelProperty(value = "key(SPECIAL_CONF:个性化配置，SMS_CONF:短信配置，OSS_CONF:阿里OSS配置，MP_CONF:微信小程序配置， SPU_ATTRIBUTE_COF:自定义商品属性配置)")
    private String configKey;

    @ApiModelProperty(value = "value")
    private String value;

    @ApiModelProperty(value = "状态   0：禁用   1：启用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    @ApiModelProperty(value = "微信小程序配置")
    public MpConfigDto getMpConfigDto() {
        if (Objects.equals(ConfigKeyConst.MP_CONF.name(), this.configKey)) {
            return new Gson().fromJson(this.value, MpConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "阿里oss配置")
    public OssConfigDto getOssConfigDto() {
        if (Objects.equals(ConfigKeyConst.OSS_CONF.name(), this.configKey)) {
            return new Gson().fromJson(this.value, OssConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "短信配置")
    public SmsConfigDto getSmsConfigDto() {
        if (Objects.equals(ConfigKeyConst.SMS_CONF.name(), this.configKey)) {
            return new Gson().fromJson(this.value, SmsConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "短信配置")
    public SpecialConfigDto getSpecialConfigDto() {
        if (Objects.equals(ConfigKeyConst.SPECIAL_CONF.name(), this.configKey)) {
            return new Gson().fromJson(this.value, SpecialConfigDto.class);
        }
        return null;
    }

    /**
    * 实体转dto
    *
    * @return
    */
    public Config convertTo() {
        return  new ConfigQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param config
    * @return
    */
    public static ConfigQueryDto convertFrom(Config config) {

        ConfigQueryDto configQueryDto = new ConfigQueryDtoConvert().reverse().convert(config);

        return configQueryDto;

    }


    private static class ConfigQueryDtoConvert extends  Converter<ConfigQueryDto, Config> {


        @Override
        protected Config doForward(ConfigQueryDto configQueryDto) {
            Config config = new Config();
            BeanUtils.copyProperties(configQueryDto, config);
            return config;
        }

        @Override
        protected ConfigQueryDto doBackward(Config config) {
            ConfigQueryDto configQueryDto = new ConfigQueryDto();
            BeanUtils.copyProperties(config, configQueryDto);
            return configQueryDto;
        }
    }
}