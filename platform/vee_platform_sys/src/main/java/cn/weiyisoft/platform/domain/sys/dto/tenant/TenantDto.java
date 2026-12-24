package cn.weiyisoft.platform.domain.sys.dto.tenant;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import com.google.common.collect.Sets;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Set;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class TenantDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "商户存在的权限")
    private Set<Long> menuIdSet = Sets.newHashSet();

    @ApiModelProperty(value = "店铺名称")
    private String storeName;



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