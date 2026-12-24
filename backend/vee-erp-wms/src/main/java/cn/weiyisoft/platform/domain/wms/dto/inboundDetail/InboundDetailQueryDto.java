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

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class InboundDetailQueryDto implements Serializable {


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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public InboundDetail convertTo() {
        return  new InboundDetailQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inboundDetail
    * @return
    */
    public static InboundDetailQueryDto convertFrom(InboundDetail inboundDetail) {

        InboundDetailQueryDto inboundDetailQueryDto = new InboundDetailQueryDtoConvert().reverse().convert(inboundDetail);

        return inboundDetailQueryDto;

    }


    private static class InboundDetailQueryDtoConvert extends  Converter<InboundDetailQueryDto, InboundDetail> {


        @Override
        protected InboundDetail doForward(InboundDetailQueryDto inboundDetailQueryDto) {
            InboundDetail inboundDetail = new InboundDetail();
            BeanUtils.copyProperties(inboundDetailQueryDto, inboundDetail);
            return inboundDetail;
        }

        @Override
        protected InboundDetailQueryDto doBackward(InboundDetail inboundDetail) {
            InboundDetailQueryDto inboundDetailQueryDto = new InboundDetailQueryDto();
            BeanUtils.copyProperties(inboundDetail, inboundDetailQueryDto);
            return inboundDetailQueryDto;
        }
    }
}