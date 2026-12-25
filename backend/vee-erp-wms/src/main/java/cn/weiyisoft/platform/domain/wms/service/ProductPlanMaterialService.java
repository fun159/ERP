package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.GenProductPlanItemMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.OutboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanStatusConst;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanMaterialMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-28
*/
@Slf4j
@Service
@Transactional
public class ProductPlanMaterialService extends AbstractService<ProductPlanMaterial> {
    @Autowired
    private ProductPlanMaterialMapper productPlanMaterialMapper;

    @Autowired
    private ProductPlanService productPlanService;

    @Autowired
    private OutboundService outboundService;

    @Autowired
    private ProductConfigItemService productConfigItemService;

    @Autowired
    private StockpileService stockpileService;


    @Transactional(readOnly = true)
    public List<ProductPlanMaterialDto> list(ProductPlanMaterialQueryDto productPlanMaterialQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.productPlanMaterialMapper.list(productPlanMaterialQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ProductPlanMaterialDto> list(ProductPlanMaterialQueryDto productPlanMaterialQueryDto) {
        return this.productPlanMaterialMapper.list(productPlanMaterialQueryDto);
    }

    public void deleteByOrderSn(String orderSn) {
        this.productPlanMaterialMapper.deleteByOrderSn(orderSn);
    }

    public void init(List<ProductPlanItem> productPlanItems) {
        productPlanItems.forEach(this::init);
    }

    private void init(ProductPlanItem productPlanItem) {

        List<ProductConfigItemDto> configItemDtos = this.productConfigItemService.findConfigBySkuSn(productPlanItem.getSkuSn());

        List<ProductPlanMaterial> productPlanMaterials = configItemDtos.stream().map(item -> {
            // 查询库存
            BigDecimal stock = this.stockpileService.getStockBySkuSn(item.getSkuSn(), item.getSkuSn());

            // 所需的标准数量
            BigDecimal standardQuantity = BigDecimalUtil.multiply(item.getQuantity(), productPlanItem.getQuantity());

            // 需采购量
            BigDecimal purchaseQuantity = BigDecimalUtil.compareBigDecimal(standardQuantity, stock) > 0
                    ? BigDecimalUtil.subtract(standardQuantity, stock) : BigDecimal.ZERO;

            return ProductPlanMaterial.builder()
                    .goodsName(item.getGoodsName())
                    .goodsUnit(item.getGoodsUnit())
                    .orderSn(productPlanItem.getOrderSn())
                    .planItemId(productPlanItem.getId())
                    .skuSn(item.getSkuSn())
                    .specification(item.getSpecification())
                    .spuId(item.getSpuId())
                    .standardQuantity(standardQuantity)
                    .addQuantity(standardQuantity)
                    .technology(item.getTechnology())
                    .tenantId(productPlanItem.getTenantId())
                    .stock(stock)
                    .purchaseQuantity(purchaseQuantity)
                    .outboundQuantity(BigDecimal.ZERO)
                    .build();
        }).collect(Collectors.toList());

        if (CollectionUtils.isNotEmpty(productPlanMaterials)) {
            this.save(productPlanMaterials);
        }

    }

    public void updateMaterials(List<GenProductPlanItemMaterialDto> productPlanItemMaterialDtoList) {
        if (CollectionUtils.isEmpty(productPlanItemMaterialDtoList)) {
            return;
        }

        productPlanItemMaterialDtoList.forEach(this::updateMaterial);

    }

    public void updateMaterial(GenProductPlanItemMaterialDto productPlanItemMaterialDto) {
        this.productPlanMaterialMapper.updateMaterial(productPlanItemMaterialDto.getProductPlanItemMaterialId(), productPlanItemMaterialDto.getPurchaseQuantity());

    }

    public void updateAddQuantity(Long productPlanItemMaterialId, BigDecimal addQuantity) {

        this.productPlanMaterialMapper.updateAddQuantity(productPlanItemMaterialId, addQuantity);

    }

    public List<ProductPlanMaterialOutboundDto> waitForOutboundList(String orderSn, Long storehouseId, Long tenantId) {
        return this.productPlanMaterialMapper.waitForOutboundList(orderSn, storehouseId, tenantId);
    }

    public int outbound(Long productPlanMaterialId, BigDecimal afterOutboundQuantity, BigDecimal outboundQuantity) {
        return this.productPlanMaterialMapper.outbound(productPlanMaterialId, afterOutboundQuantity, outboundQuantity);
    }

    public boolean allOutbound(String orderSn, Long tenantId) {
        SummaryInboundQuantityDto inboundQuantityDto = this.productPlanMaterialMapper.summaryOutbound(orderSn, tenantId);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) == 0;

    }

    //---------------------------------------------------------------------

    public void outbound(ProductOutboundDto outbound, Long userId, Long tenantId) {
        ProductPlan plan = this.productPlanService.lockById(outbound.getOrderId());
        this.productPlanService.requireMaterialOutbound(plan, tenantId);
        List<OutboundDetail> details = outbound.getOutboundDetailList().stream()
                .filter(detail -> detail.getOutboundQuantity().signum() > 0)
                .collect(Collectors.toList());
        if (details.isEmpty()) {
            throw new BusException("请填写本次出库数量");
        }
        outbound.setOutboundDetailList(details);
        for (OutboundDetail detail : details) {
            confirmMaterialOutbound(plan, detail);
        }
        this.outboundService.outbound(outbound);
        this.stockpileService.outbound(outbound, plan.getTenantId());

        if (this.allOutbound(plan.getOrderSn(), plan.getTenantId())) {
            plan.setOutboundStatus(1);
            plan.setStatus(ProductPlanStatusConst.WAIT_DELIVERY.getStatus());
            this.productPlanService.update(plan);
            this.productPlanService.transitionProductionTodo(plan, userId, "PRODUCTPLAN_INBOUND", "成品质检，入库");
        }
    }

    private void confirmMaterialOutbound(ProductPlan plan, OutboundDetail detail) {
        ProductPlanMaterial material = this.findById(detail.getProductPlanMaterialId());
        if (material == null || !Objects.equals(plan.getOrderSn(), material.getOrderSn())
                || !Objects.equals(plan.getTenantId(), material.getTenantId())) {
            throw new BusException("出库明细不属于该生产计划");
        }
        BigDecimal previouslyIssued = material.getOutboundQuantity();
        if (detail.getExpectedOutboundQuantity() == null
                || detail.getExpectedOutboundQuantity().compareTo(previouslyIssued) != 0) {
            throw new BusException("已出库数量已变更，请刷新后确认");
        }
        BigDecimal total = previouslyIssued.add(detail.getOutboundQuantity());
        if (total.compareTo(material.getAddQuantity()) > 0) {
            throw new BusException("出库数量不允许大于申请剩余数量");
        }
        if (this.outbound(material.getId(), total, previouslyIssued) != 1) {
            throw new BusException("出库明细已变更，请刷新后确认");
        }
    }

    public List<ProductPlanMaterialDto> printlist(ProductPlanMaterialQueryDto planMaterialQueryDto) {
        return this.productPlanMaterialMapper.printlist(planMaterialQueryDto);
    }
}