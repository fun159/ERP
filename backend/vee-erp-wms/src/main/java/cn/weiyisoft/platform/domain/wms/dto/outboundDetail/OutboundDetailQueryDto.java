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

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class OutboundDetailQueryDto implements Serializable {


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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public OutboundDetail convertTo() {
        return  new OutboundDetailQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param outboundDetail
    * @return
    */
    public static OutboundDetailQueryDto convertFrom(OutboundDetail outboundDetail) {

        OutboundDetailQueryDto outboundDetailQueryDto = new OutboundDetailQueryDtoConvert().reverse().convert(outboundDetail);

        return outboundDetailQueryDto;

    }


    private static class OutboundDetailQueryDtoConvert extends  Converter<OutboundDetailQueryDto, OutboundDetail> {


        @Override
        protected OutboundDetail doForward(OutboundDetailQueryDto outboundDetailQueryDto) {
            OutboundDetail outboundDetail = new OutboundDetail();
            BeanUtils.copyProperties(outboundDetailQueryDto, outboundDetail);
            return outboundDetail;
        }

        @Override
        protected OutboundDetailQueryDto doBackward(OutboundDetail outboundDetail) {
            OutboundDetailQueryDto outboundDetailQueryDto = new OutboundDetailQueryDto();
            BeanUtils.copyProperties(outboundDetail, outboundDetailQueryDto);
            return outboundDetailQueryDto;
        }
    }
}