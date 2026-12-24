package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOutboundDto;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.OutboundMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Service
@Transactional
public class OutboundService extends AbstractService<Outbound> {
    @Autowired
    private OutboundMapper outboundMapper;

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private ProductPlanService productPlanService;

    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;


    @Autowired
    private SalesOrderDetailService salesOrderDetailService;

    @Autowired
    private OutboundDetailService outboundDetailService;


    @Autowired
    private RedisService redisService;


    @Transactional(readOnly = true)
    public List<OutboundDto> list(OutboundQueryDto outboundQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.outboundMapper.list(outboundQueryDto);
    }

    @Transactional(readOnly = true)
    public List<OutboundDto> list(OutboundQueryDto outboundQueryDto) {
        return this.outboundMapper.list(outboundQueryDto);
    }

    @Transactional(readOnly = true)
    public OutboundDto outboundInfo(Long id) {
        Outbound outbound = this.findById(id);
        return OutboundDto.convertFrom(outbound);
    }

    public void outbound(SalesOutboundDto outboundDto) {

        SalesOrder salesOrder = this.salesOrderService.findById(outboundDto.getOrderId());

        if (Objects.isNull(salesOrder)) {
            throw new BusException("销售单不存在");
        }

        Outbound outbound = new Outbound();
        outbound.setCreateTime(MyDateUtil.currentTimestamp());
        outbound.setCreateUserName(salesOrder.getCreateUserName());
        outbound.setDeptId(salesOrder.getDeptId());
        outbound.setOccourTime(outboundDto.getOutboundTime());
        outbound.setOrderSn(redisService.genOrderNo(salesOrder.getTenantId(), RedisService.OrderType.OUTBOUND_ORDER_SN));

        outbound.setRelateId(salesOrder.getId());
        outbound.setRelateOrderSn(salesOrder.getOrderSn());
        outbound.setRelateType(1);
        outbound.setStorehouseId(outboundDto.getStorehouseId());

        outbound.setTenantId(salesOrder.getTenantId());


        this.save(outbound);

        List<OutboundDetail> outboundDetails = outboundDto.getOutboundDetailList().stream()
                .map(item -> {
                    SalesOrderDetail salesOrderDetail = this.salesOrderDetailService.findById(item.getSalesDetailId());
                    OutboundDetail inboundDetail = new OutboundDetail();
                    inboundDetail.setGoodsName(salesOrderDetail.getGoodsName());
//                    inboundDetail.setGoodsSn();
                    inboundDetail.setGoodsUnit(salesOrderDetail.getGoodsUnit());
                    inboundDetail.setOutboundId(outbound.getId());
                    inboundDetail.setOrderSn(outbound.getOrderSn());
                    inboundDetail.setQuantity(item.getOutboundQuantity());
                    inboundDetail.setSpecification(salesOrderDetail.getSpecification());
                    inboundDetail.setSpuId(salesOrderDetail.getSpuId());
                    inboundDetail.setSkuSn(salesOrderDetail.getSkuSn());
                    inboundDetail.setStorehouseId(outboundDto.getStorehouseId());
                    inboundDetail.setTenantId(salesOrderDetail.getTenantId());
                    return inboundDetail;
                }).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(outboundDetails)) {
            this.outboundDetailService.save(outboundDetails);
        }

    }

    /*
    * 生产出库
     */
    public void outbound(ProductOutboundDto outboundDto) {
//        SalesOrder salesOrder =
        ProductPlan productPlan = this.productPlanService.findById(outboundDto.getOrderId());

        if (Objects.isNull(productPlan)) {
            throw new BusException("生产计划单不存在");
        }

        Outbound outbound = new Outbound();
        outbound.setCreateTime(MyDateUtil.currentTimestamp());
        outbound.setCreateUserName(productPlan.getCreateUserName());
        outbound.setDeptId(productPlan.getDeptId());
        outbound.setOccourTime(outboundDto.getOutboundTime());
        outbound.setOrderSn(redisService.genOrderNo(productPlan.getTenantId(), RedisService.OrderType.OUTBOUND_ORDER_SN));

        outbound.setRelateId(productPlan.getId());
        outbound.setRelateOrderSn(productPlan.getOrderSn());
        outbound.setRelateType(3); //生产计划类型 3
        outbound.setStorehouseId(outboundDto.getStorehouseId());

        outbound.setTenantId(productPlan.getTenantId());


        this.save(outbound);

        List<OutboundDetail> outboundDetails = outboundDto.getOutboundDetailList().stream()
                .map(item -> {
                    ProductPlanMaterial productPlanMaterial = this.productPlanMaterialService.findById(item.getProductPlanMaterialId());
                    OutboundDetail inboundDetail = new OutboundDetail();
                    inboundDetail.setGoodsName(productPlanMaterial.getGoodsName());
//                    inboundDetail.setGoodsSn();
                    inboundDetail.setGoodsUnit(productPlanMaterial.getGoodsUnit());
                    inboundDetail.setOutboundId(outbound.getId());
                    inboundDetail.setOrderSn(outbound.getOrderSn());
                    inboundDetail.setQuantity(item.getOutboundQuantity());
                    inboundDetail.setSpecification(productPlanMaterial.getSpecification());
                    inboundDetail.setSpuId(productPlanMaterial.getSpuId());
                    inboundDetail.setSkuSn(productPlanMaterial.getSkuSn());
                    inboundDetail.setStorehouseId(outboundDto.getStorehouseId());
                    inboundDetail.setTenantId(productPlanMaterial.getTenantId());
                    return inboundDetail;
                }).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(outboundDetails)) {
            this.outboundDetailService.save(outboundDetails);
        }

    }
}