package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundDto;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundTypeConst;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDto;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.InboundMapper;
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
public class InboundService extends AbstractService<Inbound> {
    @Autowired
    private InboundMapper inboundMapper;

    @Autowired
    private InboundDetailService inboundDetailService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private PurchaseDetailService purchaseDetailService;

    @Autowired
    private ProductPlanService productPlanService;

    @Autowired
    private ProductPlanItemService productPlanItemService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private SpuService spuService;

    @Transactional(readOnly = true)
    public List<InboundDto> list(InboundQueryDto inboundQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.inboundMapper.list(inboundQueryDto);
    }

    @Transactional(readOnly = true)
    public List<InboundDto> list(InboundQueryDto inboundQueryDto) {
        return this.inboundMapper.list(inboundQueryDto);
    }

    @Transactional(readOnly = true)
    public InboundDto inboundInfo(Long id) {
        Inbound inbound = this.findById(id);
        return InboundDto.convertFrom(inbound);
    }

    public void inbound(PurchaseInboundDto purchaseInboundDto) {

        PurchaseOrder purchaseOrder = this.purchaseOrderService.findById(purchaseInboundDto.getOrderId());
        if (Objects.isNull(purchaseOrder)) {
            throw new BusException("采购单不存在");
        }

        Inbound inbound = new Inbound();
        inbound.setCreateTime(MyDateUtil.currentTimestamp());
        inbound.setDeptId(purchaseOrder.getDeptId());
        inbound.setOrderSn(redisService.genOrderNo(purchaseOrder.getTenantId(), RedisService.OrderType.INBOUND_ORDER_SN));
        inbound.setOccourTime(purchaseInboundDto.getInboundTime());
        inbound.setRelateId(purchaseOrder.getId());
        inbound.setRelateOrderSn(purchaseOrder.getOrderSn());
        inbound.setStorehouseId(purchaseInboundDto.getStorehouseId());
        inbound.setRelateType(InboundTypeConst.PURCHASE.getType());
        inbound.setTenantId(purchaseOrder.getTenantId());

        this.save(inbound);

        List<InboundDetail> inboundDetails = purchaseInboundDto.getInboundDetailList().stream()
                .map(item -> {
                    PurchaseDetail purchaseDetail = this.purchaseDetailService.findById(item.getPurchaseDetailId());
                    InboundDetail inboundDetail = new InboundDetail();
                    inboundDetail.setGoodsName(purchaseDetail.getGoodsName());
//                    inboundDetail.setGoodsSn();
                    inboundDetail.setGoodsUnit(purchaseDetail.getGoodsUnit());
                    inboundDetail.setInboundId(inbound.getId());
                    inboundDetail.setOrderSn(inbound.getOrderSn());
                    inboundDetail.setQuantity(item.getInboundQuantity());
                    inboundDetail.setSpecification(purchaseDetail.getSpecification());
                    inboundDetail.setSpuId(purchaseDetail.getSpuId());
                    inboundDetail.setSkuSn(purchaseDetail.getSkuSn());
                    inboundDetail.setStorehouseId(purchaseInboundDto.getStorehouseId());
                    inboundDetail.setTenantId(purchaseDetail.getTenantId());
                    return inboundDetail;
                }).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(inboundDetails)) {
            this.inboundDetailService.save(inboundDetails);
        }
    }

    /**
     * 生产入库
     *
     * @param productInboundDto
     */
    public void inbound(ProductInboundDto productInboundDto) {
        ProductPlan productPlan = this.productPlanService.findById(productInboundDto.getOrderId());
        if (Objects.isNull(productPlan)) {
            throw new BusException("生产单不存在");
        }

        Inbound inbound = new Inbound();
        inbound.setCreateTime(MyDateUtil.currentTimestamp());
        inbound.setDeptId(productPlan.getDeptId());
        inbound.setOrderSn(redisService.genOrderNo(productPlan.getTenantId(), RedisService.OrderType.INBOUND_ORDER_SN));
        inbound.setOccourTime(productInboundDto.getInboundTime());
        inbound.setRelateId(productPlan.getId());
        inbound.setRelateOrderSn(productPlan.getOrderSn());
        inbound.setStorehouseId(productInboundDto.getStorehouseId());
        inbound.setRelateType(InboundTypeConst.PRODUCT.getType());
        inbound.setTenantId(productPlan.getTenantId());

        this.save(inbound);

        List<InboundDetail> inboundDetails = productInboundDto.getInboundDetailList().stream()
                .map(item -> {
                    ProductPlanItem productPlanItem = this.productPlanItemService.findById(item.getProductPlanItemId());
                    Spu spu = this.spuService.findById(productPlanItem.getSpuId());
                    InboundDetail inboundDetail = new InboundDetail();
                    inboundDetail.setGoodsName(spu.getName());
                    inboundDetail.setGoodsSn(spu.getGoodsSn());
                    inboundDetail.setGoodsUnit(productPlanItem.getGoodsUnit());
                    inboundDetail.setInboundId(inbound.getId());
                    inboundDetail.setOrderSn(inbound.getOrderSn());
                    inboundDetail.setQuantity(item.getInboundQuantity());
                    inboundDetail.setSpecification(productPlanItem.getSpecification());
                    inboundDetail.setSpuId(productPlanItem.getSpuId());
                    inboundDetail.setSkuSn(productPlanItem.getSkuSn());
                    inboundDetail.setStorehouseId(productInboundDto.getStorehouseId());
                    inboundDetail.setTenantId(productPlanItem.getTenantId());
                    return inboundDetail;
                }).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(inboundDetails)) {
            this.inboundDetailService.save(inboundDetails);
        }

    }
}