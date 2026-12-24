package cn.weiyisoft.platform.domain.maindata.dto.customer;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.PaperSize;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class CustomerDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "数期")
    private Integer accountPeriod;

    @ApiModelProperty(value = "应收")
    private BigDecimal receivable;

    @ApiModelProperty(value = "应收")
    public String getReceivableStr() {
        String result = BigDecimalUtil.formatMoney(this.getReceivable());
        return StringUtils.isBlank(result) ? "0.00" : result;
    }

    @ApiModelProperty(value = "客户归属（0：公司，2：员工）")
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
        return  new CustomerDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param customer
    * @return
    */
    public static CustomerDto convertFrom(Customer customer) {

        CustomerDto customerDto = new CustomerDtoConvert().reverse().convert(customer);

        return customerDto;

    }


    private static class CustomerDtoConvert extends  Converter<CustomerDto, Customer> {


        @Override
        protected Customer doForward(CustomerDto customerDto) {
            Customer customer = new Customer();
            BeanUtils.copyProperties(customerDto, customer);
            return customer;
        }

        @Override
        protected CustomerDto doBackward(Customer customer) {
            CustomerDto customerDto = new CustomerDto();
            BeanUtils.copyProperties(customer, customerDto);
            return customerDto;
        }
    }
}
