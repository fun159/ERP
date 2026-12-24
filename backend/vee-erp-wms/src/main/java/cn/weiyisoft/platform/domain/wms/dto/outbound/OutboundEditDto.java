package cn.weiyisoft.platform.domain.wms.dto.outbound;

import cn.weiyisoft.platform.domain.wms.entity.Outbound;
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
public class OutboundEditDto implements Serializable {
    @ApiModelProperty(value = "出库单id")
    private Long id;

    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "业务单id")
    private Long relateId;

    @ApiModelProperty(value = "业务单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "业务单类型（1：销售出库）")
    private Integer relateType;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @ApiModelProperty(value = "入库时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occourTime;


    /**
    * 实体转dto
    *
    * @return
    */
    public Outbound convertTo() {
        return  new OutboundEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param outbound
    * @return
    */
    public static OutboundEditDto convertFrom(Outbound outbound) {

        OutboundEditDto outboundEditDto = new OutboundEditDtoConvert().reverse().convert(outbound);

        return outboundEditDto;

    }


    private static class OutboundEditDtoConvert extends  Converter<OutboundEditDto, Outbound> {


        @Override
        protected Outbound doForward(OutboundEditDto outboundEditDto) {
            Outbound outbound = new Outbound();
            BeanUtils.copyProperties(outboundEditDto, outbound);
            return outbound;
        }

        @Override
        protected OutboundEditDto doBackward(Outbound outbound) {
            OutboundEditDto outboundEditDto = new OutboundEditDto();
            BeanUtils.copyProperties(outbound, outboundEditDto);
            return outboundEditDto;
        }
    }
}