package cn.weiyisoft.platform.domain.maindata.dto.supplier;

import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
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
* @date 2020-02-18
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class SupplierQueryDto implements Serializable {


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

    @ApiModelProperty(value = "数期(月)")
    private Integer periodMonths;

    @ApiModelProperty(value = "搜索关键字")
    private String searchTxt;
    /**
    * 实体转dto
    *
    * @return
    */
    public Supplier convertTo() {
        return  new SupplierQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param supplier
    * @return
    */
    public static SupplierQueryDto convertFrom(Supplier supplier) {

        SupplierQueryDto supplierQueryDto = new SupplierQueryDtoConvert().reverse().convert(supplier);

        return supplierQueryDto;

    }


    private static class SupplierQueryDtoConvert extends  Converter<SupplierQueryDto, Supplier> {


        @Override
        protected Supplier doForward(SupplierQueryDto supplierQueryDto) {
            Supplier supplier = new Supplier();
            BeanUtils.copyProperties(supplierQueryDto, supplier);
            return supplier;
        }

        @Override
        protected SupplierQueryDto doBackward(Supplier supplier) {
            SupplierQueryDto supplierQueryDto = new SupplierQueryDto();
            BeanUtils.copyProperties(supplier, supplierQueryDto);
            return supplierQueryDto;
        }
    }
}