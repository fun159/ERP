package cn.weiyisoft.platform.domain.maindata.dto.supplier;

import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class SupplierEditDto implements Serializable {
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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "数期(月)")
    private Integer periodMonths;


    @ApiModelProperty(value = "头像")
    private String header;

    /**
    * 实体转dto
    *
    * @return
    */
    public Supplier convertTo() {
        return  new SupplierEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param supplier
    * @return
    */
    public static SupplierEditDto convertFrom(Supplier supplier) {

        SupplierEditDto supplierEditDto = new SupplierEditDtoConvert().reverse().convert(supplier);

        return supplierEditDto;

    }


    private static class SupplierEditDtoConvert extends  Converter<SupplierEditDto, Supplier> {


        @Override
        protected Supplier doForward(SupplierEditDto supplierEditDto) {
            Supplier supplier = new Supplier();
            BeanUtils.copyProperties(supplierEditDto, supplier);
            return supplier;
        }

        @Override
        protected SupplierEditDto doBackward(Supplier supplier) {
            SupplierEditDto supplierEditDto = new SupplierEditDto();
            BeanUtils.copyProperties(supplier, supplierEditDto);
            return supplierEditDto;
        }
    }
}