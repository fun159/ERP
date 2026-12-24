package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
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
* @date 2020-02-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanQueryDto implements Serializable {


    @ApiModelProperty(value = "生产单号")
    private String orderSn;

    @ApiModelProperty(value = "生产员id")
    private Long producerId;

    @ApiModelProperty(value = "生产员姓名")
    private String producer;

    @ApiModelProperty(value = "计划时间")
    private Timestamp planTime;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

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
    private Long deptId;

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlan convertTo() {
        return  new ProductPlanQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlan
    * @return
    */
    public static ProductPlanQueryDto convertFrom(ProductPlan productPlan) {

        ProductPlanQueryDto productPlanQueryDto = new ProductPlanQueryDtoConvert().reverse().convert(productPlan);

        return productPlanQueryDto;

    }


    private static class ProductPlanQueryDtoConvert extends  Converter<ProductPlanQueryDto, ProductPlan> {


        @Override
        protected ProductPlan doForward(ProductPlanQueryDto productPlanQueryDto) {
            ProductPlan productPlan = new ProductPlan();
            BeanUtils.copyProperties(productPlanQueryDto, productPlan);
            return productPlan;
        }

        @Override
        protected ProductPlanQueryDto doBackward(ProductPlan productPlan) {
            ProductPlanQueryDto productPlanQueryDto = new ProductPlanQueryDto();
            BeanUtils.copyProperties(productPlan, productPlanQueryDto);
            return productPlanQueryDto;
        }
    }
}