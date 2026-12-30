package cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail;

import cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-04
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOrderDetailEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;


    @NotNull(message = "商品id不允许为空")
    @ApiModelProperty(value = "商品id", required = true)
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @NotBlank(message = "sku_sn不允许为空")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @NotNull(message = "销售价格不允许为空")
    @ApiModelProperty(value = "销售价格", required = true)
    private BigDecimal price;

    @NotNull(message = "销售数量不允许为空")
    @ApiModelProperty(value = "销售数量", required = true)
    @NotNull(message = "销售数量不允许为空")
    @DecimalMin(value = "0", inclusive = false, message = "销售数量必须大于0")
    @Digits(integer = 26, fraction = 4, message = "销售数量最多保留4位小数")
    private BigDecimal quantity;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "显示商品名称（给客户看，如打印页面）")
    private String displayGoodsName;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "外币价格")
    private BigDecimal foreignPrice;


    /**
    * 实体转dto
    *
    * @return
    */
    public SalesOrderDetail convertTo() {
        return  new SalesOrderDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param salesOrderDetail
    * @return
    */
    public static SalesOrderDetailEditDto convertFrom(SalesOrderDetail salesOrderDetail) {

        SalesOrderDetailEditDto salesOrderDetailEditDto = new SalesOrderDetailEditDtoConvert().reverse().convert(salesOrderDetail);

        return salesOrderDetailEditDto;

    }


    private static class SalesOrderDetailEditDtoConvert extends  Converter<SalesOrderDetailEditDto, SalesOrderDetail> {


        @Override
        protected SalesOrderDetail doForward(SalesOrderDetailEditDto salesOrderDetailEditDto) {
            SalesOrderDetail salesOrderDetail = new SalesOrderDetail();
            BeanUtils.copyProperties(salesOrderDetailEditDto, salesOrderDetail);
            return salesOrderDetail;
        }

        @Override
        protected SalesOrderDetailEditDto doBackward(SalesOrderDetail salesOrderDetail) {
            SalesOrderDetailEditDto salesOrderDetailEditDto = new SalesOrderDetailEditDto();
            BeanUtils.copyProperties(salesOrderDetail, salesOrderDetailEditDto);
            return salesOrderDetailEditDto;
        }
    }
}
