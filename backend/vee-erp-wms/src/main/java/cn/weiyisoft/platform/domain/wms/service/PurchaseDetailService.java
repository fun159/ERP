package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.*;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import cn.weiyisoft.platform.domain.wms.dao.PurchaseDetailMapper;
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

    public void inbound(PurchaseInboundDto purchaseInboundDto, Long userId) {

        // 1、子单上增加已入库
        purchaseInboundDto.getInboundDetailList()
                .stream()
                .filter(item->BigDecimalUtil.compareBigDecimal(item.getInboundQuantity(), BigDecimal.ZERO) > 0)
                .forEach(item->{
                    try {
                        RetryUtil.retry(() -> this.inbound(item), 3, 1, 10);
                    } catch (Exception e) {
                        throw new BusException("入库失败");
                    }

                });
        // 2、入库单与入库明细
        this.inboundService.inbound(purchaseInboundDto);

        // 3、增加库存
        this.stockpileService.inbound(purchaseInboundDto);

        // 4、判断主单上是否都已入库完成
        this.purchaseOrderService.isInbound(purchaseInboundDto.getOrderId(), userId);

    }

    private boolean inbound(InboundDetail item) {
        PurchaseDetail purchaseDetail = this.findById(item.getPurchaseDetailId());

        BigDecimal afterInboundQuantity = BigDecimalUtil.add(purchaseDetail.getInboundQuantity(), item.getInboundQuantity());

//        if (BigDecimalUtil.compareBigDecimal(purchaseDetail.getQuantity(), afterInboundQuantity) < 0) {
//            // 入库数量不允许大于采购数量
//            throw new BusException("入库数量不允许大于采购数量！");
//        }

        int updateCount = this.purchaseDetailMapper.inbound(item.getPurchaseDetailId(), afterInboundQuantity, purchaseDetail.getInboundQuantity());
        return updateCount > 0;
    }

    public boolean allInbound(Long orderId) {
        SummaryInboundQuantityDto inboundQuantityDto = this.purchaseDetailMapper.summaryInbound(orderId);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) >= 0;
    }

    public void deleteByOrderId(Long orderId) {
        this.purchaseDetailMapper.deleteByOrderId(orderId);
    }


}
