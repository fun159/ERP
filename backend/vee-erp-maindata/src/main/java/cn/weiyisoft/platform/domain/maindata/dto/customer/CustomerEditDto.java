package cn.weiyisoft.platform.domain.maindata.dto.customer;

import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class CustomerEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "联络人")
    private String contactPeople;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "微信")
    private String weixin;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "网址")
    private String website;

    @ApiModelProperty(value = "授信额")
    private BigDecimal creditAmount;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "状态(0:禁用，1：启用)")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "等级(1：一般客户，2：中级客户，3：大客户，4：vip客户)")
    private Integer level;

    @ApiModelProperty(value = "类型（0：最终客户，1：中间商，2：外贸公司）")
    private Integer type;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "数期")
    private Integer accountPeriod;


    @ApiModelProperty(value = "客户归属（0：公司共享，2：仅设置的销售员可见，3：仅设置的绑定人员可见）")
    private Integer belong;

    @ApiModelProperty(value = "所属销售员id")
    private Long salesId;

    @ApiModelProperty(value = "绑定人员")
    private List<Long> customerUserList;

    /**
    * 实体转dto
    *
    * @return
    */
    public Customer convertTo() {
        return  new CustomerEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param customer
    * @return
    */
    public static CustomerEditDto convertFrom(Customer customer) {

        CustomerEditDto customerEditDto = new CustomerEditDtoConvert().reverse().convert(customer);

        return customerEditDto;

    }


    private static class CustomerEditDtoConvert extends  Converter<CustomerEditDto, Customer> {


        @Override
        protected Customer doForward(CustomerEditDto customerEditDto) {
            Customer customer = new Customer();
            BeanUtils.copyProperties(customerEditDto, customer);
            return customer;
        }

        @Override
        protected CustomerEditDto doBackward(Customer customer) {
            CustomerEditDto customerEditDto = new CustomerEditDto();
            BeanUtils.copyProperties(customer, customerEditDto);
            return customerEditDto;
        }
    }
}
