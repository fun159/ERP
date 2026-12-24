package cn.weiyisoft.platform.domain.sys.dto.tenant;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-17
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class TenantQueryDto implements Serializable {


    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "公司logo")
    private String logo;

    @ApiModelProperty(value = "行业id")
    private Long industryId;

    @ApiModelProperty(value = "行业名称")
    private String industryName;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "公司电话")
    private String companyPhone;

    @ApiModelProperty(value = "法人")
    private String delegate;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "汇款账号")
    private String payAccount;

    @ApiModelProperty(value = "是否体验账号(0：否，1：是)")
    private Integer isExperience;

    @ApiModelProperty(value = "是否试用账号(0：否，1：是)")
    private Integer isTrial;

    @ApiModelProperty(value = "试用过期时间")
    private Timestamp expiredAt;

    @ApiModelProperty(value = "续费类型(1：按年，2：终身)")
    private Integer payType;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "手机号")
    private String mobile;


    @ApiModelProperty(value = "查询关键字")
    private String searchText;



    /**
    * 实体转dto
    *
    * @return
    */
    public Tenant convertTo() {
        return  new TenantQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenant
    * @return
    */
    public static TenantQueryDto convertFrom(Tenant tenant) {

        TenantQueryDto tenantQueryDto = new TenantQueryDtoConvert().reverse().convert(tenant);

        return tenantQueryDto;

    }


    private static class TenantQueryDtoConvert extends  Converter<TenantQueryDto, Tenant> {


        @Override
        protected Tenant doForward(TenantQueryDto tenantQueryDto) {
            Tenant tenant = new Tenant();
            BeanUtils.copyProperties(tenantQueryDto, tenant);
            return tenant;
        }

        @Override
        protected TenantQueryDto doBackward(Tenant tenant) {
            TenantQueryDto tenantQueryDto = new TenantQueryDto();
            BeanUtils.copyProperties(tenant, tenantQueryDto);
            return tenantQueryDto;
        }
    }
}