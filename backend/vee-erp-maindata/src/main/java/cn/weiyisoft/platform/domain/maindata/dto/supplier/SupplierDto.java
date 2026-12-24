package cn.weiyisoft.platform.domain.maindata.dto.supplier;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class SupplierDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "联络者")
    private String contactPeople;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "微信")
    private String weixin;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "网址")
    private String website;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "状态(0:禁用，1：启用)")
    private Integer status;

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

    /**
     * 数期(月)
     */
    @ApiModelProperty(value = "数期(月)")
    private Integer periodMonths;

    @ApiModelProperty(value = "应付")
    private BigDecimal payable;

    @ApiModelProperty(value = "应付")
    public String getPayableStr() {
        return BigDecimalUtil.formatMoney(this.payable);
    }

    @ApiModelProperty(value = "头像")
    private String header;

    /**
    * 实体转dto
    *
    * @return
    */
    public Supplier convertTo() {
        return  new SupplierDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param supplier
    * @return
    */
    public static SupplierDto convertFrom(Supplier supplier) {

        SupplierDto supplierDto = new SupplierDtoConvert().reverse().convert(supplier);

        return supplierDto;

    }


    private static class SupplierDtoConvert extends  Converter<SupplierDto, Supplier> {


        @Override
        protected Supplier doForward(SupplierDto supplierDto) {
            Supplier supplier = new Supplier();
            BeanUtils.copyProperties(supplierDto, supplier);
            return supplier;
        }

        @Override
        protected SupplierDto doBackward(Supplier supplier) {
            SupplierDto supplierDto = new SupplierDto();
            BeanUtils.copyProperties(supplier, supplierDto);
            return supplierDto;
        }
    }
}