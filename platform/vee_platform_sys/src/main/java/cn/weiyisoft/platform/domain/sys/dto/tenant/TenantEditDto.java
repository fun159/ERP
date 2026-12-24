package cn.weiyisoft.platform.domain.sys.dto.tenant;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class TenantEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "编码")
    private String code;

    @NotBlank(message = "名称不允许为空")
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

    @ApiModelProperty(value = "店铺名称")
    private String storeName;




    @ApiModelProperty(value = "管理员登陆账号")
    private String login;



    @ApiModelProperty(value = "管理员登陆密码")
    private String password;





    /**
    * 实体转dto
    *
    * @return
    */
    public Tenant convertTo() {
        return  new TenantEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenant
    * @return
    */
    public static TenantEditDto convertFrom(Tenant tenant) {

        TenantEditDto tenantEditDto = new TenantEditDtoConvert().reverse().convert(tenant);

        return tenantEditDto;

    }


    private static class TenantEditDtoConvert extends  Converter<TenantEditDto, Tenant> {


        @Override
        protected Tenant doForward(TenantEditDto tenantEditDto) {
            Tenant tenant = new Tenant();
            BeanUtils.copyProperties(tenantEditDto, tenant);
            return tenant;
        }

        @Override
        protected TenantEditDto doBackward(Tenant tenant) {
            TenantEditDto tenantEditDto = new TenantEditDto();
            BeanUtils.copyProperties(tenant, tenantEditDto);
            return tenantEditDto;
        }
    }
}