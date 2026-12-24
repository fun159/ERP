package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationDto;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.OrderRelation;
import cn.weiyisoft.platform.domain.wms.dao.OrderRelationMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-04-09
*/
@Slf4j
@Service
@Transactional
public class OrderRelationService extends AbstractService<OrderRelation> {
    @Autowired
    private OrderRelationMapper orderRelationMapper;

    @Transactional(readOnly = true)
    public List<OrderRelationDto> list(OrderRelationQueryDto orderRelationQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.orderRelationMapper.list(orderRelationQueryDto);
    }

    @Transactional(readOnly = true)
    public List<OrderRelationDto> list(OrderRelationQueryDto orderRelationQueryDto) {
        return this.orderRelationMapper.list(orderRelationQueryDto);
    }

    @Transactional(readOnly = true)
    public OrderRelationDto orderRelationInfo(Long id) {
        OrderRelation orderRelation = this.findById(id);
        return OrderRelationDto.convertFrom(orderRelation);
    }

    public OrderRelation findByRelateOrderSn(String relateOrderSn) {
        return this.orderRelationMapper.findByRelateOrderSn(relateOrderSn);
    }

    public String findBySourceOrderSn(String orderSn) {
        return this.orderRelationMapper.findBySourceOrderSn(orderSn);
    }

}