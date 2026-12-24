package cn.weiyisoft.platform.domain.maindata.dto.company;

import cn.weiyisoft.platform.domain.maindata.entity.Company;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2021-01-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CompanyQueryDto implements Serializable {


    @ApiModelProperty(value = "公司名称")
    private String name;

    @ApiModelProperty(value = "logo")
    private String logo;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "传真")
    private String fax;

    @ApiModelProperty(value = "微信")
    private String weixin;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "网址")
    private String website;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Company convertTo() {
        return  new CompanyQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param company
    * @return
    */
    public static CompanyQueryDto convertFrom(Company company) {

        CompanyQueryDto companyQueryDto = new CompanyQueryDtoConvert().reverse().convert(company);

        return companyQueryDto;

    }


    private static class CompanyQueryDtoConvert extends  Converter<CompanyQueryDto, Company> {


        @Override
        protected Company doForward(CompanyQueryDto companyQueryDto) {
            Company company = new Company();
            BeanUtils.copyProperties(companyQueryDto, company);
            return company;
        }

        @Override
        protected CompanyQueryDto doBackward(Company company) {
            CompanyQueryDto companyQueryDto = new CompanyQueryDto();
            BeanUtils.copyProperties(company, companyQueryDto);
            return companyQueryDto;
        }
    }
}