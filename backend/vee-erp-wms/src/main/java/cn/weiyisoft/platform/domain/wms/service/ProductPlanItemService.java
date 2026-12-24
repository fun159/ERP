package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanItemMapper;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.List;

/**
* @author lai
* @date 2020-02-28
*/
@Slf4j
@Service
@Transactional
public class ProductPlanItemService extends AbstractService<ProductPlanItem> {
    @Autowired
    private ProductPlanItemMapper productPlanItemMapper;

    @Autowired
    private InboundService inboundService;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private ProductPlanService productPlanService;

    @Transactional(readOnly = true)
    public List<ProductPlanItemDto> list(ProductPlanItemQueryDto productPlanItemQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.productPlanItemMapper.list(productPlanItemQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ProductPlanItemDto> list(ProductPlanItemQueryDto productPlanItemQueryDto) {
        return this.productPlanItemMapper.list(productPlanItemQueryDto);
    }

    public void deleteByPlanId(Long planId) {
        this.productPlanItemMapper.deleteByPlanId(planId);
    }

    public List<ProductPlanInboundDetailDto> waitForInboundList(Long productPlanId, Long storehouseId) {
        return this.productPlanItemMapper.waitForInboundList(productPlanId, storehouseId);
    }


    public void inbound(ProductInboundDto productInboundDto, Long userId) {
        // 1、子单上增加已入库
        productInboundDto.getInboundDetailList()
                .stream()
                .filter(item-> BigDecimalUtil.compareBigDecimal(item.getInboundQuantity(), BigDecimal.ZERO) > 0)
                .forEach(item->{
                    try {
                        RetryUtil.retry(() -> this.inbound(item), 3, 1, 10);
                    } catch (Exception e) {
                        throw new BusException("入库失败");
                    }

                });
        // 2、入库单与入库明细
        this.inboundService.inbound(productInboundDto);

        // 3、增加库存
        this.stockpileService.inbound(productInboundDto);

        // 4、判断主单上是否都已入库完成
        this.productPlanService.isInbound(productInboundDto.getOrderId(), userId);


    }

    private boolean inbound(InboundDetail item) {
        ProductPlanItem productPlanItem = this.findById(item.getProductPlanItemId());

        BigDecimal afterInboundQuantity = BigDecimalUtil.add(productPlanItem.getInboundQuantity(), item.getInboundQuantity());

        if (BigDecimalUtil.compareBigDecimal(productPlanItem.getQuantity(), afterInboundQuantity) < 0) {
            // 入库数量不允许大于采购数量
            throw new BusException("入库数量不允许大于计划数量！");
        }

        int updateCount = this.productPlanItemMapper.inbound(item.getProductPlanItemId(), afterInboundQuantity, productPlanItem.getInboundQuantity());
        return updateCount > 0;
    }

    public boolean allInbound(Long orderId) {
        SummaryInboundQuantityDto inboundQuantityDto = this.productPlanItemMapper.summaryInbound(orderId);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) == 0;

    }
}