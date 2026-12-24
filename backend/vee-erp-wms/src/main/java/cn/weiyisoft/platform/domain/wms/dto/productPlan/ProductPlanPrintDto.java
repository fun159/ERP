package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;


/**
 * @author lai
 * @date 2020-02-28
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanPrintDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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


    @ApiModelProperty(value = "总金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "入库状态（0：未入库，1：已入库）")
    private Integer inboundStatus;


    @ApiModelProperty(value = "计划明细")
    List<ProductPlanItemDto> productPlanItemDtoList = Lists.newArrayList();

    @ApiModelProperty(value = "出库状态（0：未出库，1：已出库）")
    private Integer outboundStatus;

    @ApiModelProperty(value = "原料明细")
    List<ProductPlanMaterialDto> productPlanMaterialDtoList = Lists.newArrayList();




    /**
     * 实体转dto
     *
     * @return
     */
    public ProductPlan convertTo() {
        return new ProductPlanDtoConvert().convert(this);
    }

    /**
     * dto转实体
     *
     * @param productPlan
     * @return
     */
    public static ProductPlanPrintDto convertFrom(ProductPlan productPlan) {

        ProductPlanPrintDto productPlanDto = new ProductPlanDtoConvert().reverse().convert(productPlan);

        return productPlanDto;

    }


    private static class ProductPlanDtoConvert extends Converter<ProductPlanPrintDto, ProductPlan> {


        @Override
        protected ProductPlan doForward(ProductPlanPrintDto productPlanDto) {
            ProductPlan productPlan = new ProductPlan();
            BeanUtils.copyProperties(productPlanDto, productPlan);
            return productPlan;
        }

        @Override
        protected ProductPlanPrintDto doBackward(ProductPlan productPlan) {
            ProductPlanPrintDto productPlanDto = new ProductPlanPrintDto();
            BeanUtils.copyProperties(productPlan, productPlanDto);
            return productPlanDto;
        }
    }
}