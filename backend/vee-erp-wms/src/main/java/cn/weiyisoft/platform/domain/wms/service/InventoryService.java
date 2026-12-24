package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.domain.wms.dto.inventory.*;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.InventoryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author lai
 * @date 2020-07-21
 */
@Slf4j
@Service
@Transactional
public class InventoryService extends AbstractService<Inventory> {
    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private StorehouseService storehouseService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private SkuService skuService;

    @Autowired
    private SpuService spuService;

    @Autowired
    private InventoryDetailService inventoryDetailService;


    @Autowired
    private StockpileService stockpileService;


    @Autowired
    private StockpileLogService stockpileLogService;




    @Transactional(readOnly = true)
    public List<InventoryDto> list(InventoryQueryDto inventoryQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.inventoryMapper.list(inventoryQueryDto);
    }

    @Transactional(readOnly = true)
    public List<InventoryDto> list(InventoryQueryDto inventoryQueryDto) {
        return this.inventoryMapper.list(inventoryQueryDto);
    }

    @Transactional(readOnly = true)
    public InventoryDto inventoryInfo(Long id) {
        Inventory inventory = this.findById(id);
        return InventoryDto.convertFrom(inventory);
    }

    public InventoryResultDto create(InventoryCreateDto inventoryCreateDto, UserSession userSession) {
        // 1、创建主单
        Inventory inventory = new Inventory();
        inventory.setStorehouseId(inventoryCreateDto.getStorehouseId());
        Storehouse storehouse = this.storehouseService.findById(inventoryCreateDto.getStorehouseId());
        if (Objects.isNull(storehouse)) {
            throw new BusException("仓库不存在");
        }
        inventory.setStorehouseName(storehouse.getName());

        inventory.setInventorySn(redisService.genOrderNo(userSession.getTenantId(), RedisService.OrderType.INBOUND_ORDER_SN));
        inventory.setCreateby(userSession.getUserName());
        inventory.setCreatedate(new Timestamp(System.currentTimeMillis()));
        inventory.setRemark(inventoryCreateDto.getRemark());
        inventory.setStatus(0);
        inventory.setTenantId(userSession.getTenantId());
        this.save(inventory);

        //2、创建明细单
//        this.inventoryDetailService.create(inventory, inventoryCreateDto);
        List<InventoryDetailCreateDto> inventoryDetailCreateDtoList = inventoryCreateDto.getInventoryDetailCreateDtoList();
        List<InventoryDetail> inventoryDetailList = inventoryDetailCreateDtoList.stream().map(item -> this.convertDetail(item, inventory)).collect(Collectors.toList());
        this.inventoryDetailService.save(inventoryDetailList);

        return this.findByInventorySn(inventory.getInventorySn());

    }

    public InventoryResultDto findByInventorySn(String inventorySn) {
        Inventory inventory = this.findBy("inventorySn", inventorySn);
        InventoryResultDto resultDto = InventoryResultDto.convertFrom(inventory);
        Storehouse storehouse = this.storehouseService.findById(inventory.getStorehouseId());
        resultDto.setStorehouseName(storehouse.getName());

        List<InventoryDetailDto> inventoryDetailDtoList = this.inventoryDetailService.findByInventorySn(inventorySn);
        resultDto.setInventoryDetailDtoList(inventoryDetailDtoList);

        BigDecimal totalDiff = BigDecimal.ZERO;
        BigDecimal totalCostDiff = BigDecimal.ZERO;
        BigDecimal totalSalesDiff = BigDecimal.ZERO;
        boolean equaled = true;
        for (InventoryDetailDto inventoryDetailDto : inventoryDetailDtoList) {
            if (BigDecimalUtil.compareBigDecimal(inventoryDetailDto.getDifferent(), BigDecimal.ZERO) != 0) {
                equaled = false;
            }
            if (Objects.equals(inventoryDetailDto.getType(), 1)) {
                // 盘盈
                totalDiff = totalDiff.add(inventoryDetailDto.getDifferent());
                totalCostDiff = totalCostDiff.add(inventoryDetailDto.getCostDiff());
                totalSalesDiff = totalSalesDiff.add(inventoryDetailDto.getSalesDiff());
            } else {
                // 盘亏
                totalDiff = totalDiff.subtract(inventoryDetailDto.getDifferent());
                totalCostDiff = totalCostDiff.subtract(inventoryDetailDto.getCostDiff());
                totalSalesDiff = totalSalesDiff.subtract(inventoryDetailDto.getSalesDiff());
            }
        }
        if (BigDecimalUtil.compareBigDecimal(BigDecimal.ZERO, totalDiff) <= 0) {
            // 盘盈
            resultDto.setType(1);
        } else {
            resultDto.setType(0);
        }


        if (BigDecimalUtil.compareBigDecimal(BigDecimal.ZERO, totalCostDiff) <= 0) {
            resultDto.setCostType(1);
        } else {
            resultDto.setCostType(0);
        }
        if (BigDecimalUtil.compareBigDecimal(BigDecimal.ZERO, totalSalesDiff) <= 0) {
            resultDto.setSalesType(1);
        } else {
            resultDto.setSalesType(0);
        }

        resultDto.setDifferent(totalDiff.abs());
        resultDto.setCostDifferent(totalCostDiff.abs());
        resultDto.setSalesDifferent(totalSalesDiff.abs());
        resultDto.setEqualed(equaled);

        return resultDto;
    }

    private InventoryDetail convertDetail(InventoryDetailCreateDto detailCreateDto, Inventory inventory) {
        InventoryDetail inventoryDetail = detailCreateDto.convertTo();
        inventoryDetail.setInventoryId(inventory.getId());
        Sku sku = this.skuService.findBySkuSn(detailCreateDto.getSkuSn());
        if (Objects.isNull(sku)) {
            throw new BusException("商品不存在");
        }
        inventoryDetail.setSpecification(sku.getSpecification());
        Spu spu = this.spuService.findById(sku.getSpuId());
        if (Objects.isNull(spu)) {
            throw new BusException("商品不存在");
        }
        inventoryDetail.setGoodsSn(spu.getGoodsSn());
        inventoryDetail.setGoodsName(spu.getName());
        inventoryDetail.setSpuId(spu.getId());
        inventoryDetail.setStorehouseId(inventory.getStorehouseId());
        inventoryDetail.setStorehouseName(inventory.getStorehouseName());
        inventoryDetail.setTenantId(inventory.getTenantId());
        inventoryDetail.setInventorySn(inventory.getInventorySn());

        Stockpile stockpile = this.stockpileService.findByStorehouseIdAndSkuSn(inventory.getStorehouseId(), detailCreateDto.getSkuSn());
        if (Objects.isNull(stockpile)) {
            stockpile = new Stockpile();
            stockpile.setStock(BigDecimal.ZERO);
            stockpile.setTenantId(inventory.getTenantId());
            stockpile.setSkuSn(detailCreateDto.getSkuSn());
            stockpile.setGoodsUnit(spu.getGoodsUnit());
            stockpile.setCreateUserName(inventory.getCreateby());
            stockpile.setCreateTime(MyDateUtil.currentTimestamp());
            stockpile.setBarcode(sku.getBarcode());
            stockpile.setGoodsName(spu.getName());
            stockpile.setGoodsSn(spu.getGoodsSn());
            stockpile.setSpecification(sku.getSpecification());
            stockpile.setSpuId(spu.getId());
            stockpile.setStorehouseName(inventory.getStorehouseName());
            stockpile.setStorehouseId(inventory.getStorehouseId());
            this.stockpileService.save(stockpile);
        }

        inventoryDetail.setOriginQuantity(stockpile.getStock());

        // 比较库存与盘点数

        BigDecimal stock = detailCreateDto.getQuantity2();

//        if (Objects.nonNull(detailCreateDto.getUnit1()) && Objects.nonNull(detailCreateDto.getQuantity1())) {
//            // 有多单位,转成最小单位数量
//            BigDecimal convertStock = this.unitConversionService.convertStock(sku.getGoodsSn(), detailCreateDto.getQuantity1(), detailCreateDto.getUnit1(), stockpile.getUnit(), inventory.getTenantId());
//
//            stock = stock.add(convertStock);
//
//        }
        if (BigDecimalUtil.compareBigDecimal(stockpile.getStock(), stock) <= 0) {
            // 盘盈
            inventoryDetail.setType(1);

        } else {
            // 盘亏
            inventoryDetail.setType(0);
        }
        inventoryDetail.setDifferent(stock.subtract(stockpile.getStock()).abs());
        inventoryDetail.setSalesDiff(inventoryDetail.getDifferent().multiply(sku.getRetailPrice()));

        if (Objects.nonNull(sku.getBuyPrice())) {
            inventoryDetail.setCostDiff(inventoryDetail.getDifferent().multiply(sku.getBuyPrice()));
        } else {
            inventoryDetail.setCostDiff(BigDecimal.ZERO);
        }
        return inventoryDetail;
    }


    public List<InventoryReportDto> inventoryReport(PageParameter pageParameter, Integer status, Long tenantId) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.inventoryMapper.inventoryReport(status, tenantId);
    }

    public List<InventoryResultDto> dailyInventory(Integer status, String inventoryDate, Long tenantId) {
        List<Inventory> inventorys = this.inventoryMapper.dailyInventory(status, inventoryDate, tenantId);
        return inventorys.stream().map(item -> this.findByInventorySn(item.getInventorySn())).collect(Collectors.toList());

    }

    public void adjust(String inventorySn) {
        Inventory inventory = this.findBy("inventorySn", inventorySn);
        if (Objects.isNull(inventory)) {
            throw new BusException("盘点单不存在");
        }

        List<InventoryDetail> inventoryDetails = this.inventoryDetailService.findListBy("inventorySn", inventorySn);
        for (InventoryDetail inventoryDetail : inventoryDetails) {
            Stockpile stockpile = this.stockpileService.findByStorehouseIdAndSkuSn(inventoryDetail.getStorehouseId(), inventoryDetail.getSkuSn());
            if (Objects.equals(inventoryDetail.getType(), 1)) {
                // 盘盈
                stockpile.setStock(stockpile.getStock().add(inventoryDetail.getDifferent()));
            } else {
                stockpile.setStock(stockpile.getStock().subtract(inventoryDetail.getDifferent()));
            }
            this.stockpileService.update(stockpile);

            // 库存日志
            this.stockpileLogService.inventoryAdjust(stockpile, inventoryDetail.getDifferent(), inventoryDetail.getType(), inventory.getId());

        }

        inventory.setStatus(1);
        this.update(inventory);
    }
}