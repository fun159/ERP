package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.SummaryInboundQuantityDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.*;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import cn.weiyisoft.platform.domain.wms.dao.SalesOrderDetailMapper;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/**
* @author lai
* @date 2020-03-04
*/
@Slf4j
@Service
@Transactional
public class SalesOrderDetailService extends AbstractService<SalesOrderDetail> {
    @Autowired
    private SalesOrderDetailMapper salesOrderDetailMapper;

    @Autowired
    private OutboundService outboundService;


    @Autowired
    private StockpileService stockpileService;


    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private ConfigService configService;

    @Transactional(readOnly = true)
    public List<SalesOrderDetailDto> list(SalesOrderDetailQueryDto salesOrderDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.salesOrderDetailMapper.list(salesOrderDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<SalesOrderDetailDto> list(SalesOrderDetailQueryDto salesOrderDetailQueryDto) {
        return this.salesOrderDetailMapper.list(salesOrderDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public SalesOrderDetailDto salesOrderDetailInfo(Long id) {
        SalesOrderDetail salesOrderDetail = this.findById(id);
        return SalesOrderDetailDto.convertFrom(salesOrderDetail);
    }

    public void deleteByOrderId(Long orderId) {
        this.salesOrderDetailMapper.deleteByOrderId(orderId);

    }

    public List<SalesOutboundDetailDto> waitForOutboundList(Long orderId, Long storehouseId) {
        return this.salesOrderDetailMapper.waitForOutboundList(orderId, storehouseId);

    }

    public void outbound(SalesOutboundDto outboundDto, Long userId, Long tenantId) {
        // 1、子单上增加已出库
        outboundDto.getOutboundDetailList()
                .stream()
                .filter(item-> BigDecimalUtil.compareBigDecimal(item.getOutboundQuantity(), BigDecimal.ZERO) > 0)
                .forEach(item->{
                    try {
                        RetryUtil.retry(() -> this.outbound(item,tenantId), 3, 1, 10);
                    } catch (Exception e) {
                        throw new BusException("出库失败,出库数量不允许大于销售数量");
                    }

                });
        // 2、出库单与出库明细
        this.outboundService.outbound(outboundDto);

        // 3、减少库存
        this.stockpileService.outbound(outboundDto, tenantId);

        // 4、判断主单上是否都已出库完成
        this.salesOrderService.isOutbound(outboundDto.getOrderId(), userId);



    }

    private boolean outbound(OutboundDetail item,Long tenantId) {

        SalesOrderDetail orderDetail = this.findById(item.getSalesDetailId());

        BigDecimal afterInboundQuantity = BigDecimalUtil.add(orderDetail.getOutboundQuantity(), item.getOutboundQuantity());

        ConfigQueryDto configQueryDto =new ConfigQueryDto();
        configQueryDto.setTenantId(tenantId);
        configQueryDto.setConfigKey(ConfigKeyConst.SPECIAL_CONF.name());
        List<ConfigDto> list = this.configService.list(configQueryDto);
        //系统配置：是否允许超库存出库
        boolean falg =false;
        if(Objects.nonNull(list) && list.size()>0){
            falg = list.stream().anyMatch(c->c.getSpecialConfigDto().getEnableOverstockDelivery()==true);
        }

        if (!falg && BigDecimalUtil.compareBigDecimal(orderDetail.getQuantity(), afterInboundQuantity) < 0) {
            // 入库数量不允许大于采购数量
            throw new BusException("出库数量不允许大于销售数量！");
        }

        int updateCount = this.salesOrderDetailMapper.outbound(item.getSalesDetailId(), afterInboundQuantity, orderDetail.getOutboundQuantity());

        if (updateCount <= 0) {
            throw new BusException("出库失败");
        }
        return true;

    }

    public boolean allOutbound(Long orderId) {
        SummaryInboundQuantityDto inboundQuantityDto = this.salesOrderDetailMapper.summaryOutbound(orderId);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) == 0;

    }

    public List<SalesOrderDetail> findByOrderSn(String orderSn) {

        return this.salesOrderDetailMapper.findByOrderSn(orderSn);

    }
}
