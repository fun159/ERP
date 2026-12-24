package cn.weiyisoft.platform.domain.wms.dto.inboundDetail;

import cn.weiyisoft.platform.domain.wms.entity.InboundDetail;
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
public class InboundDetailEditDto implements Serializable {
    @ApiModelProperty(value = "入库单明细id")
    private Long id;

    @ApiModelProperty(value = "入库单id")
    private Long inboundId;

    @ApiModelProperty(value = "入库单号")
    private String orderSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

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
    public InboundDetail convertTo() {
        return  new InboundDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inboundDetail
    * @return
    */
    public static InboundDetailEditDto convertFrom(InboundDetail inboundDetail) {

        InboundDetailEditDto inboundDetailEditDto = new InboundDetailEditDtoConvert().reverse().convert(inboundDetail);

        return inboundDetailEditDto;

    }


    private static class InboundDetailEditDtoConvert extends  Converter<InboundDetailEditDto, InboundDetail> {


        @Override
        protected InboundDetail doForward(InboundDetailEditDto inboundDetailEditDto) {
            InboundDetail inboundDetail = new InboundDetail();
            BeanUtils.copyProperties(inboundDetailEditDto, inboundDetail);
            return inboundDetail;
        }

        @Override
        protected InboundDetailEditDto doBackward(InboundDetail inboundDetail) {
            InboundDetailEditDto inboundDetailEditDto = new InboundDetailEditDto();
            BeanUtils.copyProperties(inboundDetail, inboundDetailEditDto);
            return inboundDetailEditDto;
        }
    }
}