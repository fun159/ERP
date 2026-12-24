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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2021-01-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CompanyEditDto implements Serializable {
    @ApiModelProperty(value = "公司id")
    private Long id;

    @NotBlank(message = "公司名称不允许为空")
    @ApiModelProperty(value = "公司名称", required = true)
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


    /**
    * 实体转dto
    *
    * @return
    */
    public Company convertTo() {
        return  new CompanyEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param company
    * @return
    */
    public static CompanyEditDto convertFrom(Company company) {

        CompanyEditDto companyEditDto = new CompanyEditDtoConvert().reverse().convert(company);

        return companyEditDto;

    }


    private static class CompanyEditDtoConvert extends  Converter<CompanyEditDto, Company> {


        @Override
        protected Company doForward(CompanyEditDto companyEditDto) {
            Company company = new Company();
            BeanUtils.copyProperties(companyEditDto, company);
            return company;
        }

        @Override
        protected CompanyEditDto doBackward(Company company) {
            CompanyEditDto companyEditDto = new CompanyEditDto();
            BeanUtils.copyProperties(company, companyEditDto);
            return companyEditDto;
        }
    }
}