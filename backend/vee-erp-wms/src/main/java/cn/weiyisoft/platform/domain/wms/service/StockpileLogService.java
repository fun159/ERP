package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import cn.weiyisoft.platform.domain.wms.entity.StockpileLog;
import cn.weiyisoft.platform.domain.wms.dao.StockpileLogMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-26
*/
@Slf4j
@Service
@Transactional
public class StockpileLogService extends AbstractService<StockpileLog> {
    @Autowired
    private StockpileLogMapper stockpileLogMapper;

    @Transactional(readOnly = true)
    public List<StockpileLogDto> list(StockpileLogQueryDto stockpileLogQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.stockpileLogMapper.list(stockpileLogQueryDto);
    }

    @Transactional(readOnly = true)
    public List<StockpileLogDto> list(StockpileLogQueryDto stockpileLogQueryDto) {
        return this.stockpileLogMapper.list(stockpileLogQueryDto);
    }

    public void inventoryAdjust(Stockpile stockpile, BigDecimal different, Integer type, Long relateId) {
        StockpileLog stockpileLog = new StockpileLog();
        stockpileLog.setStockpileId(stockpile.getId());
        stockpileLog.setStorehouseId(stockpile.getStorehouseId());
        stockpileLog.setStorehouseName(stockpile.getStorehouseName());
        stockpileLog.setSpuId(stockpile.getSpuId());
        stockpileLog.setGoodsSn(stockpile.getGoodsSn());
        stockpileLog.setGoodsName(stockpile.getGoodsName());
        stockpileLog.setBatchSn(stockpile.getBatchSn());
        stockpileLog.setGoodsUnit(stockpile.getGoodsUnit());
        stockpileLog.setSkuSn(stockpile.getSkuSn());
        stockpileLog.setBarcode(stockpile.getBarcode());
        stockpileLog.setSpecification(stockpile.getSpecification());
        stockpileLog.setChangeStock(different);
        stockpileLog.setStock(stockpile.getStock());
        stockpileLog.setOperateType(type);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRelateId(relateId);
        if (Objects.equals(type, YesOrNo.YES.getYesOrNoInt())) {
            // 盘盈
            stockpileLog.setRemark("盘盈");

        } else {

            stockpileLog.setRemark("盘亏");
        }
        stockpileLog.setTenantId(stockpile.getTenantId());

        this.save(stockpileLog);

    }

    /**
     * 库存变更
     *
     * @param stockpile
     * @param relateId
     * @param changeStock
     * @param isInbound
     * @param remark
     */
    public void changeLog(Stockpile stockpile, Long relateId, BigDecimal changeStock, boolean isInbound, String remark) {
        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(stockpile, stockpileLog);
        stockpileLog.setId(null);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setOperateType(isInbound ? 1 : 0);
        stockpileLog.setRelateId(relateId);
        stockpileLog.setRemark(remark);
        stockpileLog.setChangeStock(changeStock);

        this.save(stockpileLog);
    }
}