package cn.weiyisoft.platform.domain.wms.dto.inbound;

import cn.weiyisoft.platform.domain.wms.entity.Inbound;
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
public class InboundEditDto implements Serializable {
    @ApiModelProperty(value = "入库单id")
    private Long id;

    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "业务单id")
    private Long relateId;

    @ApiModelProperty(value = "业务单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "业务单类型（1：采购入库）")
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
    public Inbound convertTo() {
        return  new InboundEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inbound
    * @return
    */
    public static InboundEditDto convertFrom(Inbound inbound) {

        InboundEditDto inboundEditDto = new InboundEditDtoConvert().reverse().convert(inbound);

        return inboundEditDto;

    }


    private static class InboundEditDtoConvert extends  Converter<InboundEditDto, Inbound> {


        @Override
        protected Inbound doForward(InboundEditDto inboundEditDto) {
            Inbound inbound = new Inbound();
            BeanUtils.copyProperties(inboundEditDto, inbound);
            return inbound;
        }

        @Override
        protected InboundEditDto doBackward(Inbound inbound) {
            InboundEditDto inboundEditDto = new InboundEditDto();
            BeanUtils.copyProperties(inbound, inboundEditDto);
            return inboundEditDto;
        }
    }
}