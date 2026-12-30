package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dao.ProductInboundRequestMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductInboundRequestDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanStatusConst;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanResultDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanItemMapper;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanResultMapper;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Objects;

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
    private ProductPlanResultMapper productPlanResultMapper;

    @Autowired
    private ProductInboundRequestMapper productInboundRequestMapper;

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

    @Transactional(readOnly = true)
    public ProductPlanResultDto findProductionResult(Long itemId, Long tenantId) {
        ProductPlanItem item = this.findById(itemId);
        requireAccessibleItem(item, tenantId);
        ProductPlanResultDto result = this.productPlanResultMapper.findByItemId(itemId);
        if (result != null) {
            result.setInboundQuantity(item.getInboundQuantity());
        }
        return result;
    }

    public void saveProductionResult(ProductPlanResultDto result, Long tenantId) {
        ProductPlanItem item = this.productPlanItemMapper.lockById(result.getProductPlanItemId());
        requireAccessibleItem(item, tenantId);
        ProductPlan plan = this.productPlanService.findById(item.getPlanId());
        if (plan == null || !Objects.equals(plan.getStatus(), ProductPlanStatusConst.WAIT_DELIVERY.getStatus())) {
            throw new BusException("生产计划需处于待入库状态才能登记质检");
        }

        BigDecimal actual = result.getActualQuantity();
        BigDecimal qualified = result.getQualifiedQuantity();
        BigDecimal rejected = result.getRejectedQuantity();
        if (actual.signum() <= 0 || qualified.signum() < 0 || rejected.signum() < 0
                || qualified.add(rejected).compareTo(actual) != 0) {
            throw new BusException("合格数与不合格数之和必须等于实际产量");
        }
        if (item.getInboundQuantity() != null && qualified.compareTo(item.getInboundQuantity()) < 0) {
            throw new BusException("合格数量不能小于已入库数量");
        }

        ProductInboundRequestDto request = this.productInboundRequestMapper.latest(item.getId());
        if (request != null && request.getConfirmedAt() == null
                && qualified.compareTo(item.getInboundQuantity().add(request.getQuantity())) < 0) {
            throw new BusException("合格数量不能小于已入库与待确认数量之和");
        }
        this.productPlanResultMapper.save(result);
    }

    @Transactional(readOnly = true)
    public ProductInboundRequestDto findInboundRequest(Long itemId, Long tenantId) {
        requireAccessibleItem(this.findById(itemId), tenantId);
        return this.productInboundRequestMapper.latest(itemId);
    }

    public ProductInboundRequestDto requestInbound(ProductInboundRequestDto.Submission submission,
                                                    Long tenantId, Long userId) {
        ProductPlanItem item = this.productPlanItemMapper.lockById(submission.getProductPlanItemId());
        requireAccessibleItem(item, tenantId);
        ProductPlan plan = this.productPlanService.findById(item.getPlanId());
        if (plan == null || !Objects.equals(plan.getStatus(), ProductPlanStatusConst.WAIT_DELIVERY.getStatus())) {
            throw new BusException("生产计划需处于待入库状态才能发起申请");
        }
        ProductPlanResultDto result = this.productPlanResultMapper.findByItemId(item.getId());
        if (result == null) {
            throw new BusException("请先保存生产质检记录");
        }
        BigDecimal quantity = submission.getQuantity();
        BigDecimal available = result.getQualifiedQuantity().min(item.getQuantity()).subtract(item.getInboundQuantity());
        if (quantity.signum() <= 0 || quantity.compareTo(available) > 0) {
            throw new BusException("申请数量不能超过可申请数量");
        }

        ProductInboundRequestDto pending = this.productInboundRequestMapper.latest(item.getId());
        if (pending != null && pending.getConfirmedAt() == null) {
            if (pending.getQuantity().compareTo(quantity) == 0) {
                return pending;
            }
            throw new BusException("已有待仓库确认的入库申请");
        }
        this.productInboundRequestMapper.create(item.getId(), quantity, result.getQualifiedQuantity(), userId);
        return this.productInboundRequestMapper.latest(item.getId());
    }

    private void requireAccessibleItem(ProductPlanItem item, Long tenantId) {
        if (item == null || (tenantId != null && !Objects.equals(tenantId, item.getTenantId()))) {
            throw new BusException("生产计划明细不存在");
        }
    }

    public void deleteByPlanId(Long planId) {
        this.productPlanItemMapper.deleteByPlanId(planId);
    }

    @Transactional(readOnly = true)
    public List<ProductPlanInboundDetailDto> waitForInboundList(Long planId, Long storehouseId, Long tenantId) {
        requireAccessiblePlan(this.productPlanService.findById(planId), tenantId);
        return this.productPlanItemMapper.waitForInboundList(planId, storehouseId);
    }

    public void inbound(ProductInboundDto inbound, Long userId, Long tenantId) {
        ProductPlan plan = this.productPlanService.lockById(inbound.getOrderId());
        requireAccessiblePlan(plan, tenantId);
        if (!Objects.equals(plan.getStatus(), ProductPlanStatusConst.WAIT_DELIVERY.getStatus())) {
            throw new BusException("生产计划需处于待入库状态");
        }
        List<InboundDetail> details = inbound.getInboundDetailList().stream()
                .filter(detail -> detail.getInboundQuantity().signum() > 0)
                .sorted(Comparator.comparing(InboundDetail::getProductPlanItemId))
                .collect(Collectors.toList());
        if (details.isEmpty()) {
            throw new BusException("请填写本次入库数量");
        }
        inbound.setInboundDetailList(details);
        for (InboundDetail detail : details) {
            confirmInboundDetail(detail, plan.getId(), tenantId);
        }
        this.inboundService.inbound(inbound);
        this.stockpileService.inbound(inbound);
        this.productPlanService.isInbound(plan.getId(), userId);
    }

    private void confirmInboundDetail(InboundDetail detail, Long planId, Long tenantId) {
        ProductPlanItem item = this.productPlanItemMapper.lockById(detail.getProductPlanItemId());
        requireAccessibleItem(item, tenantId);
        if (!Objects.equals(planId, item.getPlanId())) {
            throw new BusException("入库明细不属于该生产计划");
        }
        BigDecimal quantity = detail.getInboundQuantity();
        BigDecimal total = item.getInboundQuantity().add(quantity);
        if (total.compareTo(item.getQuantity()) > 0) {
            throw new BusException("入库数量不允许大于计划数量");
        }
        ProductPlanResultDto result = this.productPlanResultMapper.findByItemId(item.getId());
        if (result != null) {
            ProductInboundRequestDto pending = this.productInboundRequestMapper.latest(item.getId());
            if (pending == null || pending.getConfirmedAt() != null
                    || !Objects.equals(pending.getId(), detail.getInboundRequestId())
                    || pending.getQuantity().compareTo(quantity) != 0
                    || total.compareTo(result.getQualifiedQuantity()) > 0
                    || this.productInboundRequestMapper.confirm(pending.getId()) != 1) {
                throw new BusException("入库数量和申请编号必须匹配待确认申请");
            }
        }
        if (this.productPlanItemMapper.inbound(item.getId(), total, item.getInboundQuantity()) != 1) {
            throw new BusException("入库失败，请刷新后重试");
        }
    }

    private void requireAccessiblePlan(ProductPlan plan, Long tenantId) {
        if (plan == null || (tenantId != null && !Objects.equals(tenantId, plan.getTenantId()))) {
            throw new BusException("生产计划不存在");
        }
    }

    public boolean allInbound(Long orderId) {
        SummaryInboundQuantityDto inboundQuantityDto = this.productPlanItemMapper.summaryInbound(orderId);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) == 0;

    }
}