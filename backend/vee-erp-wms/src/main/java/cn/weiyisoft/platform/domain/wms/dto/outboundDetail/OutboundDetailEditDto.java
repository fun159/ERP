package cn.weiyisoft.platform.domain.wms.dto.outboundDetail;

import cn.weiyisoft.platform.domain.wms.entity.OutboundDetail;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class OutboundDetailEditDto implements Serializable {
    @ApiModelProperty(value = "出库单明细id")
    private Long id;

    @ApiModelProperty(value = "出库单id")
    private Long outboundId;

    @ApiModelProperty(value = "出库单号")
    private String orderSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;


    /**
    * 实体转dto
    *
    * @return
    */
    public OutboundDetail convertTo() {
        return  new OutboundDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param outboundDetail
    * @return
    */
    public static OutboundDetailEditDto convertFrom(OutboundDetail outboundDetail) {

        OutboundDetailEditDto outboundDetailEditDto = new OutboundDetailEditDtoConvert().reverse().convert(outboundDetail);

        return outboundDetailEditDto;

    }


    private static class OutboundDetailEditDtoConvert extends  Converter<OutboundDetailEditDto, OutboundDetail> {


        @Override
        protected OutboundDetail doForward(OutboundDetailEditDto outboundDetailEditDto) {
            OutboundDetail outboundDetail = new OutboundDetail();
            BeanUtils.copyProperties(outboundDetailEditDto, outboundDetail);
            return outboundDetail;
        }

        @Override
        protected OutboundDetailEditDto doBackward(OutboundDetail outboundDetail) {
            OutboundDetailEditDto outboundDetailEditDto = new OutboundDetailEditDto();
            BeanUtils.copyProperties(outboundDetail, outboundDetailEditDto);
            return outboundDetailEditDto;
        }
    }
}