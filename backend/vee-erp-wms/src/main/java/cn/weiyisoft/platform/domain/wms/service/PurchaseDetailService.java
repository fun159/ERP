package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderStatusConst;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.*;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import cn.weiyisoft.platform.domain.wms.dao.PurchaseDetailMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-03-03
*/
@Slf4j
@Service
@Transactional
public class PurchaseDetailService extends AbstractService<PurchaseDetail> {
    @Autowired
    private PurchaseDetailMapper purchaseDetailMapper;

    @Autowired
    private InboundService inboundService;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private StorehouseService storehouseService;

    @Transactional(readOnly = true)
    public List<PurchaseDetailDto> list(PurchaseDetailQueryDto purchaseDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.purchaseDetailMapper.list(purchaseDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<PurchaseDetailDto> list(PurchaseDetailQueryDto purchaseDetailQueryDto) {
        return this.purchaseDetailMapper.list(purchaseDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public PurchaseDetailDto purchaseDetailInfo(Long id) {
        PurchaseDetail purchaseDetail = this.findById(id);
        return PurchaseDetailDto.convertFrom(purchaseDetail);
    }

    public List<PurchaseInboundDetailDto> waitForInboundList(Long purchaseOrderId, Long storehouseId) {
        return this.purchaseDetailMapper.waitForInboundList(purchaseOrderId, storehouseId);
    }

    public void inbound(PurchaseInboundDto request, Long userId, Long tenantId) {
        // Serialise receipts for the same order so completion and stock changes agree.
        PurchaseOrder order = this.purchaseOrderService.lockByIdAndTenant(request.getOrderId(), tenantId);
        if (order == null || !PurchaseOrderStatusConst.WAIT_INBOUND.getStatus().equals(order.getStatus())) {
            throw new BusException("采购单不存在或当前状态不可入库");
        }

        Storehouse warehouse = this.storehouseService.findById(request.getStorehouseId());
        if (warehouse == null || !Objects.equals(warehouse.getTenantId(), tenantId)) {
            throw new BusException("请选择当前单位的仓库");
        }
        Set<Long> detailIds = new HashSet<>();
        for (InboundDetail item : request.getInboundDetailList()) {
            if (!detailIds.add(item.getPurchaseDetailId())) {
                throw new BusException("采购入库明细不能重复");
            }
            if (item.getInboundQuantity().signum() < 0 || item.getInboundQuantity().stripTrailingZeros().scale() > 4) {
                throw new BusException("入库数量不能为负数，最多保留4位小数");
            }
        }
        List<InboundDetail> details = request.getInboundDetailList().stream()
                .filter(item -> item.getInboundQuantity().signum() > 0)
                .collect(Collectors.toList());
        if (details.isEmpty()) {
            throw new BusException("请填写本次入库数量");
        }

        for (InboundDetail item : details) {
            PurchaseDetail detail = this.findById(item.getPurchaseDetailId());
            if (detail == null || !Objects.equals(detail.getOrderId(), order.getId())
                    || !Objects.equals(detail.getTenantId(), tenantId)) {
                throw new BusException("采购明细不属于当前采购单");
            }
            BigDecimal received = detail.getInboundQuantity() == null ? BigDecimal.ZERO : detail.getInboundQuantity();
            BigDecimal totalReceived = BigDecimalUtil.add(received, item.getInboundQuantity());
            if (totalReceived.compareTo(detail.getQuantity()) > 0) {
                throw new BusException("入库数量不能超过剩余待入库数量");
            }
            if (this.purchaseDetailMapper.inbound(detail.getId(), totalReceived, received) != 1) {
                throw new BusException("采购明细已更新，请刷新后重试");
            }
        }

        request.setInboundDetailList(details);
        this.inboundService.inbound(request);
        this.stockpileService.inbound(request);
        this.purchaseOrderService.isInbound(order.getId(), userId);
    }

    public boolean allInbound(Long orderId) {
        return this.purchaseDetailMapper.countPendingInbound(orderId) == 0;
    }


}
