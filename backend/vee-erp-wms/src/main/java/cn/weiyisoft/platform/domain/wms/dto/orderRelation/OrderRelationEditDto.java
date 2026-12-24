package cn.weiyisoft.platform.domain.wms.dto.orderRelation;

import cn.weiyisoft.platform.domain.wms.entity.OrderRelation;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-04-09
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class OrderRelationEditDto implements Serializable {
    @ApiModelProperty(value = "订单间的关系id")
    private Long id;

    @ApiModelProperty(value = "源订单号")
    private String sourceOrderSn;

    @ApiModelProperty(value = "关联订单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "类型（1：销售_生产计划，2：生产计划_采购）")
    private Integer type;


    /**
    * 实体转dto
    *
    * @return
    */
    public OrderRelation convertTo() {
        return  new OrderRelationEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param orderRelation
    * @return
    */
    public static OrderRelationEditDto convertFrom(OrderRelation orderRelation) {

        OrderRelationEditDto orderRelationEditDto = new OrderRelationEditDtoConvert().reverse().convert(orderRelation);

        return orderRelationEditDto;

    }


    private static class OrderRelationEditDtoConvert extends  Converter<OrderRelationEditDto, OrderRelation> {


        @Override
        protected OrderRelation doForward(OrderRelationEditDto orderRelationEditDto) {
            OrderRelation orderRelation = new OrderRelation();
            BeanUtils.copyProperties(orderRelationEditDto, orderRelation);
            return orderRelation;
        }

        @Override
        protected OrderRelationEditDto doBackward(OrderRelation orderRelation) {
            OrderRelationEditDto orderRelationEditDto = new OrderRelationEditDto();
            BeanUtils.copyProperties(orderRelation, orderRelationEditDto);
            return orderRelationEditDto;
        }
    }
}