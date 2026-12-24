package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2019-11-26
*/
@Data
@ApiModel
public class TenantDto implements Serializable {

    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "code")
    private String code;

    @ApiModelProperty(value = "描述")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "手机号")
    private String phone;


    /**
     * 代表人
     */
    @ApiModelProperty(value = "代表人")
    private String delegate;




    /**
     * 省
     */
    @ApiModelProperty(value = "省")
    private String provinceName;



    /**
     * 市
     */
    @ApiModelProperty(value = "市")
    private String cityName;



    /**
     * 区
     */
    @ApiModelProperty(value = "区")
    private String countyName;


    /**
     * 详细地址信息
     */
    @ApiModelProperty(value = "详细地址信息")
    private String addressDetail;

    /**
     * 0：待审核，1：正常，2：审核不通过，3：已注销
     */
    @ApiModelProperty(value = "0：待审核，1：正常，2：审核不通过，3：已注销")
    private Integer status;

    @ApiModelProperty(value = "是否删除 1:是, 0: 否")
    private Integer isDelete;


    /**
    * 实体转dto
    *
    * @return
    */
    public Tenant convertTo() {
        return  new TenantDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenant
    * @return
    */
    public static TenantDto convertFrom(Tenant tenant) {

        TenantDto tenantDto = new TenantDtoConvert().reverse().convert(tenant);

        return tenantDto;

    }


    private static class TenantDtoConvert extends  Converter<TenantDto, Tenant> {


        @Override
        protected Tenant doForward(TenantDto tenantDto) {
            Tenant tenant = new Tenant();
            BeanUtils.copyProperties(tenantDto, tenant);
            return tenant;
        }

        @Override
        protected TenantDto doBackward(Tenant tenant) {
            TenantDto tenantDto = new TenantDto();
            BeanUtils.copyProperties(tenant, tenantDto);
            return tenantDto;
        }
    }
}