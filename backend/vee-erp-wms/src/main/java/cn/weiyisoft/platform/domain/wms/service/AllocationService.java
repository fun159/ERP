package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.wms.dao.AllocationMapper;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationDto;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationEditDto;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Allocation;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * @author lhs
 * @date 2020-12-05
 */
@Slf4j
@Service
@Transactional
public class AllocationService extends AbstractService<Allocation> {
    @Autowired
    private AllocationMapper allocationMapper;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private StockpileLogService stockpileLogService;

    @Transactional(readOnly = true)
    public List<AllocationDto> list(AllocationQueryDto allocationQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.allocationMapper.list(allocationQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AllocationDto> list(AllocationQueryDto allocationQueryDto) {
        return this.allocationMapper.list(allocationQueryDto);
    }

    @Transactional(readOnly = true)
    public AllocationDto allocationInfo(Long id) {
        Allocation allocation = this.findById(id);
        return AllocationDto.convertFrom(allocation);
    }

    public void create(Allocation allocation, AllocationEditDto allocationEditDto) {

        this.save(allocation);

        // 移库
        Stockpile outStockpile = this.stockpileService.findByStorehouseIdAndSkuSn(allocation.getOutStorehouseId(), allocation.getSkuSn());
        if (Objects.isNull(outStockpile)) {
            // 没有库存
            throw new BusException("没有库存");
        }

        if (BigDecimalUtil.compareBigDecimal(outStockpile.getStock(), allocation.getAllocation()) < 0) {
            throw new BusException("库存不足！");
        }

        // 扣减出库库存
        outStockpile.setStock(BigDecimalUtil.subtract(outStockpile.getStock(), allocation.getAllocation()));
        this.stockpileService.update(outStockpile);

        // 记录出库明细
        this.stockpileLogService.changeLog(outStockpile, allocation.getId(), allocation.getAllocation(), false, "调拨出库");


        // 增加入库库存
        Stockpile inStockpile = this.stockpileService.findByStorehouseIdAndSkuSn(allocation.getInStorehouseId(), allocation.getSkuSn());
        if (Objects.isNull(inStockpile)) {
            inStockpile = new Stockpile();
            BeanUtils.copyProperties(outStockpile, inStockpile);

            inStockpile.setId(null);
            inStockpile.setStorehouseId(allocation.getInStorehouseId());
            inStockpile.setCreateTime(MyDateUtil.currentTimestamp());
            inStockpile.setStock(BigDecimal.ZERO);
            this.stockpileService.save(inStockpile);
        }
        inStockpile.setStock(BigDecimalUtil.add(inStockpile.getStock(), allocation.getAllocation()));
        this.stockpileService.update(inStockpile);
        // 记录入库明细

        this.stockpileLogService.changeLog(inStockpile, allocation.getId(), allocation.getAllocation(), true, "调拨入库");


















    }
}