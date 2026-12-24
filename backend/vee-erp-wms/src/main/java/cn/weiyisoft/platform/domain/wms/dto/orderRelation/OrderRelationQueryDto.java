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

/**
* @author lai
* @date 2020-04-09
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class OrderRelationQueryDto implements Serializable {


    @ApiModelProperty(value = "源订单号")
    private String sourceOrderSn;

    @ApiModelProperty(value = "关联订单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "类型（1：销售_生产计划，2：生产计划_采购）")
    private Integer type;

    @ApiModelProperty(value = "商户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public OrderRelation convertTo() {
        return  new OrderRelationQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param orderRelation
    * @return
    */
    public static OrderRelationQueryDto convertFrom(OrderRelation orderRelation) {

        OrderRelationQueryDto orderRelationQueryDto = new OrderRelationQueryDtoConvert().reverse().convert(orderRelation);

        return orderRelationQueryDto;

    }


    private static class OrderRelationQueryDtoConvert extends  Converter<OrderRelationQueryDto, OrderRelation> {


        @Override
        protected OrderRelation doForward(OrderRelationQueryDto orderRelationQueryDto) {
            OrderRelation orderRelation = new OrderRelation();
            BeanUtils.copyProperties(orderRelationQueryDto, orderRelation);
            return orderRelation;
        }

        @Override
        protected OrderRelationQueryDto doBackward(OrderRelation orderRelation) {
            OrderRelationQueryDto orderRelationQueryDto = new OrderRelationQueryDto();
            BeanUtils.copyProperties(orderRelation, orderRelationQueryDto);
            return orderRelationQueryDto;
        }
    }
}