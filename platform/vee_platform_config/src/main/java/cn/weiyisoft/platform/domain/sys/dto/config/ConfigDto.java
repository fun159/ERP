package cn.weiyisoft.platform.domain.sys.dto.config;

import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.dto.SystemConfigDto;
import cn.weiyisoft.platform.domain.sys.entity.Config;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.BeanUtils;

import javax.persistence.Column;

/**
* @author lai
* @date 2020-02-20
*/
@Data
@ApiModel
public class ConfigDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "key(SPECIAL_CONF:个性化配置，SMS_CONF:短信配置，OSS_CONF:阿里OSS配置，MP_CONF:微信公众号配置，MA_CONF:微信小程序配置 SPU_ATTRIBUTE_COF:自定义商品属性配置， SPU_ATTRIBUTE_COF:自定义商品属性配置)")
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

    @ApiModelProperty(value = "应用编码")
    private String appCode;


    @ApiModelProperty(value = "微信公众号配置")
    public MpConfigDto getMpConfigDto() {
        if (Objects.equals(ConfigKeyConst.MP_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, MpConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "微信小程序配置")
    public MaConfigDto getMaConfigDto() {
        if (Objects.equals(ConfigKeyConst.MA_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, MaConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "阿里oss配置")
    public OssConfigDto getOssConfigDto() {
        if (Objects.equals(ConfigKeyConst.OSS_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, OssConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "短信配置")
    public SmsConfigDto getSmsConfigDto() {
        if (Objects.equals(ConfigKeyConst.SMS_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, SmsConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "个性化配置")
    public SpecialConfigDto getSpecialConfigDto() {
        if (Objects.equals(ConfigKeyConst.SPECIAL_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, SpecialConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "商店配置")
    public ShopConfigDto getShopConfigDto() {
        if (Objects.equals(ConfigKeyConst.SHOP_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, ShopConfigDto.class);
        }
        return null;
    }
    @ApiModelProperty(value = "商品属性配置")
    public List<SpuAttributeConfigDto> getSpuAttributeConfigDtoList() {
        if (Objects.equals(ConfigKeyConst.SPU_ATTRIBUTE_COF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, new TypeToken<List<SpuAttributeConfigDto>>(){}.getType());
        }
        return Collections.emptyList();
    }

    @ApiModelProperty(value = "微信小程序支付配置")
    public WxPayConfigDto getWxMaPayConfigDto() {
        if (Objects.equals(ConfigKeyConst.WX_MA_PAY_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, WxPayConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "微信公众号支付配置")
    public WxPayConfigDto getWxMpPayConfigDto() {
        if (Objects.equals(ConfigKeyConst.WX_MP_PAY_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, WxPayConfigDto.class);
        }
        return null;
    }
    @ApiModelProperty(value = "佣金配置")
    public CommissionConfigDto getCommissionConfigDto() {
        if (Objects.equals(ConfigKeyConst.COMMISSION_COF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, CommissionConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "系统开关配置")
    public SystemConfigDto getSystemConfigDto() {
        if (Objects.equals(ConfigKeyConst.SWITCH_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, SystemConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "后台通知配置")
    public SmsNotifyConfigDto getSmsNotifyDto() {
        if (Objects.equals(ConfigKeyConst.SMS_NOTIFY_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, SmsNotifyConfigDto.class);
        }
        return null;
    }


    @ApiModelProperty(value = "微信开放平台配置")
    public MpConfigDto getOpenApiConfigDto() {
        if (Objects.equals(ConfigKeyConst.WX_OPEN_API_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, MpConfigDto.class);
        }
        return null;
    }

    @ApiModelProperty(value = "微信开放平台支付配置")
    public MpConfigDto getOpenApiPayConfigDto() {
        if (Objects.equals(ConfigKeyConst.WX_OPEN_API_PAY_CONF.name(), this.configKey) && StringUtils.isNotBlank(this.value)) {
            return new Gson().fromJson(this.value, MpConfigDto.class);
        }
        return null;
    }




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