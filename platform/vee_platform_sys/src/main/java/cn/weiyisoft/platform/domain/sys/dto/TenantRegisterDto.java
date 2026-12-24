package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
* @author lai
* @date 2019-11-26
*/
@Data
@ApiModel
public class TenantRegisterDto implements Serializable {


    @NotBlank(message = "公司名称不允许为空")
    @ApiModelProperty(value = "公司名称", required = true)
    private String name;


    @ApiModelProperty(value = "手机号", required = true)
    @NotBlank(message = "手机号不允许为空")
    private String phone;

    @ApiModelProperty(value = "密码", required = true)
    @NotBlank(message = "密码不允许为空")
    private String password;

    @ApiModelProperty(value = "验证码", required = true)
    @NotBlank(message = "验证码不允许为空")
    private String smsCode;



    /**
     * 代表人
     */
    @NotBlank(message = "联系人姓名不允许为空")
    @ApiModelProperty(value = "联系人姓名", required = true)
    private String delegate;




    /**
     * 省
     */
    @NotBlank(message = "联系人姓名不允许为空")
    @ApiModelProperty(value = "省", required = true)
    private String provinceName;



    /**
     * 市
     */
    @ApiModelProperty(value = "市", required = true)
    private String cityName;



    /**
     * 区
     */
    @ApiModelProperty(value = "区", required = true)
    private String countyName;


    /**
     * 详细地址信息
     */
    @ApiModelProperty(value = "详细地址信息", required = true)
    private String addressDetail;

    /**
    * 实体转dto
    *
    * @return
    */
    public Tenant convertTo() {
        return  new TenantRegisterDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenant
    * @return
    */
    public static TenantRegisterDto convertFrom(Tenant tenant) {

        TenantRegisterDto tenantRegisterDto = new TenantRegisterDtoConvert().reverse().convert(tenant);

        return tenantRegisterDto;

    }


    private static class TenantRegisterDtoConvert extends  Converter<TenantRegisterDto, Tenant> {


        @Override
        protected Tenant doForward(TenantRegisterDto tenantRegisterDto) {
            Tenant tenant = new Tenant();
            BeanUtils.copyProperties(tenantRegisterDto, tenant);
            return tenant;
        }

        @Override
        protected TenantRegisterDto doBackward(Tenant tenant) {
            TenantRegisterDto tenantRegisterDto = new TenantRegisterDto();
            BeanUtils.copyProperties(tenant, tenantRegisterDto);
            return tenantRegisterDto;
        }
    }
}