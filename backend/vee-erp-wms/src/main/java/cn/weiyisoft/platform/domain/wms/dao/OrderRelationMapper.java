package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationDto;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.OrderRelation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-04-09
*/
@Mapper
public interface OrderRelationMapper extends CommonMapper<OrderRelation> {

    List<OrderRelationDto> list(OrderRelationQueryDto orderRelationQueryDto);

    @Select("select * from wms_order_relation where relate_order_sn = #{relateOrderSn}")
    OrderRelation findByRelateOrderSn(@Param("relateOrderSn") String relateOrderSn);


    @Select("select relate_order_sn from wms_order_relation where source_order_sn = #{orderSn}")
    String findBySourceOrderSn(@Param("orderSn") String orderSn);
}