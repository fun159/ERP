package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemEditDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.List;

import org.springframework.beans.BeanUtils;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "生产单号不允许为空")
    @ApiModelProperty(value = "生产单号", required = true)
    private String orderSn;

    @NotNull(message = "生产员id不允许为空")
    @ApiModelProperty(value = "生产员id", required = true)
    private Long producerId;

    @NotBlank(message = "生产员姓名不允许为空")
    @ApiModelProperty(value = "生产员姓名", required = true)
    private String producer;

    @NotNull(message = "计划时间不允许为空")
    @ApiModelProperty(value = "计划时间", required = true)
    private Timestamp planTime;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @NotNull(message = "排序不允许为空")
    @ApiModelProperty(value = "排序", required = true)
    private Integer sortBy;

    @Valid
    @NotEmpty(message = "计划明细列表不允许为空")
    @ApiModelProperty(value = "计划明细列表", required = true)
    List<ProductPlanItemEditDto> productPlanItemEditDtoList = Lists.newArrayList();

    @ApiModelProperty(value = "出库状态（0：未出库，1：已出库）")
    private Integer outboundStatus;


    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlan convertTo() {
        return  new ProductPlanEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlan
    * @return
    */
    public static ProductPlanEditDto convertFrom(ProductPlan productPlan) {

        ProductPlanEditDto productPlanEditDto = new ProductPlanEditDtoConvert().reverse().convert(productPlan);

        return productPlanEditDto;

    }


    private static class ProductPlanEditDtoConvert extends  Converter<ProductPlanEditDto, ProductPlan> {


        @Override
        protected ProductPlan doForward(ProductPlanEditDto productPlanEditDto) {
            ProductPlan productPlan = new ProductPlan();
            BeanUtils.copyProperties(productPlanEditDto, productPlan);
            return productPlan;
        }

        @Override
        protected ProductPlanEditDto doBackward(ProductPlan productPlan) {
            ProductPlanEditDto productPlanEditDto = new ProductPlanEditDto();
            BeanUtils.copyProperties(productPlan, productPlanEditDto);
            return productPlanEditDto;
        }
    }
}