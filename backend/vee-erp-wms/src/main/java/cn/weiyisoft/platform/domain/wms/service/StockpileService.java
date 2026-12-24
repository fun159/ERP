package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.PickProductMaterialDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemEditDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseInboundDto;
import cn.weiyisoft.platform.domain.wms.dto.report.StockReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.StockReportTopDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.OutboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.MinMaxPriceDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockBySpuDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.StockpileMapper;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-26
*/
@Slf4j
@Service
@Transactional
public class StockpileService extends AbstractService<Stockpile> {
    @Autowired
    private StockpileMapper stockpileMapper;

    @Autowired
    private PurchaseDetailService purchaseDetailService;

    @Autowired
    private StockpileLogService stockpileLogService;

    @Autowired
    private SkuService skuService;

    @Autowired
    private SpuService spuService;

    @Autowired
    private StorehouseService storehouseService;


    @Autowired
    private SalesOrderDetailService salesOrderDetailService;

    @Autowired
    private ProductPlanItemService productPlanItemService;

    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;

    @Autowired
    private ConfigService configService;





    @Transactional(readOnly = true)
    public List<StockpileDto> list(StockpileQueryDto stockpileQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.stockpileMapper.list(stockpileQueryDto);
    }

    @Transactional(readOnly = true)
    public List<StockpileDto> list(StockpileQueryDto stockpileQueryDto) {
        return this.stockpileMapper.list(stockpileQueryDto);
    }

    /**
     * 采购入库
     *
     * @param purchaseInboundDto
     */
    public void inbound(PurchaseInboundDto purchaseInboundDto) {

        List<StockpileLog> stockpileLogs = Lists.newArrayList();
        purchaseInboundDto.getInboundDetailList().forEach(item ->{

            PurchaseDetail detail = this.purchaseDetailService.findById(item.getPurchaseDetailId());
            try {
                StockpileLog stockpileLog = RetryUtil.retry(() -> inbound(purchaseInboundDto, item, detail), 3, 1, 10);
                stockpileLogs.add(stockpileLog);
            } catch (Exception e) {
                throw new BusException("入库失败");
            }
        });

        if (CollectionUtils.isNotEmpty(stockpileLogs)) {
            this.stockpileLogService.save(stockpileLogs);
        }

    }

    /**
     * 采购入库
     *
     * @param purchaseInboundDto
     * @param item
     * @param detail
     * @return
     */
    private StockpileLog inbound(PurchaseInboundDto purchaseInboundDto, InboundDetail item, PurchaseDetail detail) {
        // @todo 处理多单位
        Stockpile stockpile = this.findByStorehouseIdAndSkuSn(purchaseInboundDto.getStorehouseId(), detail.getSkuSn());

        if (Objects.isNull(stockpile)) {
            stockpile = new Stockpile();
            stockpile.setStock(BigDecimal.ZERO);

            Sku sku = this.skuService.findBySkuSn(detail.getSkuSn());

            Spu spu = this.spuService.findById(detail.getSpuId());

            Storehouse storehouse = this.storehouseService.findById(purchaseInboundDto.getStorehouseId());

            stockpile.setBarcode(sku.getBarcode());
            // @todo
//            stockpile.setBatchSn();
//            stockpile.setBatchTime();
            stockpile.setGoodsName(detail.getGoodsName());
            stockpile.setGoodsSn(spu.getGoodsSn());
            stockpile.setGoodsUnit(detail.getGoodsUnit());
            stockpile.setRemark("");
            stockpile.setSkuSn(detail.getSkuSn());
            stockpile.setSpecification(detail.getSpecification());
            stockpile.setSpuId(detail.getSpuId());
            stockpile.setStorehouseId(purchaseInboundDto.getStorehouseId());
            stockpile.setStorehouseName(storehouse.getName());
            stockpile.setTenantId(detail.getTenantId());

            this.save(stockpile);
        }

        BigDecimal newStock = BigDecimalUtil.add(stockpile.getStock(), item.getInboundQuantity());
        BigDecimal oleStock = stockpile.getStock();

        stockpile.setStock(newStock);

        int updateCount = this.stockpileMapper.changeStock(stockpile.getId(), newStock, oleStock);
        if (Objects.equals(updateCount, 0)) {
            throw new BusException("更新库存失败");

        }

        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(stockpile, stockpileLog);
        stockpileLog.setChangeStock(item.getInboundQuantity());
        stockpileLog.setOperateType(1);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRelateId(detail.getId());
        stockpileLog.setRemark("采购入库");

        return stockpileLog;

    }

    public Stockpile findByStorehouseIdAndSkuSn(Long storehouseId, String skuSn) {

        return this.stockpileMapper.findByStorehouseIdAndSkuSn(storehouseId, skuSn);
    }

    public void outbound(SalesOutboundDto outboundDto, Long tenantId) {

        ConfigDto config = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.SPECIAL_CONF, tenantId);

        boolean canOverStock = false;

        if (Objects.nonNull(config) && Objects.nonNull(config.getSpecialConfigDto())) {
            canOverStock = config.getSpecialConfigDto().getEnableOverstockDelivery();
        }

        List<StockpileLog> stockpileLogs = Lists.newArrayList();
        boolean finalCanOverStock = canOverStock;
        outboundDto.getOutboundDetailList().forEach(item ->{
            SalesOrderDetail detail = this.salesOrderDetailService.findById(item.getSalesDetailId());
            try {
                StockpileLog stockpileLog = RetryUtil.retry(() -> outbound(outboundDto, item, detail, finalCanOverStock), 3, 1, 10);
                stockpileLogs.add(stockpileLog);
            } catch (Exception e) {
                throw new BusException("出库失败");
            }
        });

        if (CollectionUtils.isNotEmpty(stockpileLogs)) {
            this.stockpileLogService.save(stockpileLogs);
        }
    }

    private StockpileLog outbound(SalesOutboundDto outboundDto, OutboundDetail item, SalesOrderDetail detail, boolean canOverStock) {
        // @todo 处理多单位
        Stockpile stockpile = this.findByStorehouseIdAndSkuSn(outboundDto.getStorehouseId(), detail.getSkuSn());

        if (Objects.isNull(stockpile)) {
            stockpile = new Stockpile();
            stockpile.setStock(BigDecimal.ZERO);

            Sku sku = this.skuService.findBySkuSn(detail.getSkuSn());

            Spu spu = this.spuService.findById(detail.getSpuId());

            Storehouse storehouse = this.storehouseService.findById(outboundDto.getStorehouseId());

            stockpile.setBarcode(sku.getBarcode());
            // @todo
//            stockpile.setBatchSn();
//            stockpile.setBatchTime();
            stockpile.setGoodsName(detail.getGoodsName());
            stockpile.setGoodsSn(spu.getGoodsSn());
            stockpile.setGoodsUnit(detail.getGoodsUnit());
            stockpile.setRemark("");
            stockpile.setSkuSn(detail.getSkuSn());
            stockpile.setSpecification(detail.getSpecification());
            stockpile.setSpuId(detail.getSpuId());
            stockpile.setStorehouseId(outboundDto.getStorehouseId());
            stockpile.setStorehouseName(storehouse.getName());
            stockpile.setTenantId(detail.getTenantId());

            this.save(stockpile);
        }

        BigDecimal newStock = BigDecimalUtil.subtract(stockpile.getStock(), item.getOutboundQuantity());
        BigDecimal oldStock = stockpile.getStock();

        stockpile.setStock(newStock);

        if (!canOverStock && BigDecimalUtil.compareBigDecimal(newStock, BigDecimal.ZERO) < 0) {
            throw new BusException("您好，库存不足");
        }



        int updateCount = this.stockpileMapper.changeStock(stockpile.getId(), newStock, oldStock);
        if (Objects.equals(updateCount, 0)) {
            throw new BusException("更新库存失败");

        }

        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(stockpile, stockpileLog);
        stockpileLog.setChangeStock(item.getOutboundQuantity());
        stockpileLog.setOperateType(0);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRelateId(detail.getId());
        stockpileLog.setRemark("销售出库");

        return stockpileLog;
    }

    /*
    *   生产出库库存记录
    * */
    private StockpileLog outbound(ProductOutboundDto outboundDto, cn.weiyisoft.platform.domain.wms.dto.productPlan.OutboundDetail item, ProductPlanMaterial detail, boolean canOverStock) {
        // @todo 处理多单位
        Stockpile stockpile = this.findByStorehouseIdAndSkuSn(outboundDto.getStorehouseId(), detail.getSkuSn());

        if (Objects.isNull(stockpile)) {
            stockpile = new Stockpile();
            stockpile.setStock(BigDecimal.ZERO);

            Sku sku = this.skuService.findBySkuSn(detail.getSkuSn());

            Spu spu = this.spuService.findById(detail.getSpuId());

            Storehouse storehouse = this.storehouseService.findById(outboundDto.getStorehouseId());

            stockpile.setBarcode(sku.getBarcode());
            // @todo
//            stockpile.setBatchSn();
//            stockpile.setBatchTime();
            stockpile.setGoodsName(detail.getGoodsName());
            stockpile.setGoodsSn(spu.getGoodsSn());
            stockpile.setGoodsUnit(detail.getGoodsUnit());
            stockpile.setRemark("");
            stockpile.setSkuSn(detail.getSkuSn());
            stockpile.setSpecification(detail.getSpecification());
            stockpile.setSpuId(detail.getSpuId());
            stockpile.setStorehouseId(outboundDto.getStorehouseId());
            stockpile.setStorehouseName(storehouse.getName());
            stockpile.setTenantId(detail.getTenantId());

            this.save(stockpile);
        }

        BigDecimal newStock = BigDecimalUtil.subtract(stockpile.getStock(), item.getOutboundQuantity());
        BigDecimal oldStock = stockpile.getStock();

        stockpile.setStock(newStock);

        if (!canOverStock && BigDecimalUtil.compareBigDecimal(newStock, BigDecimal.ZERO) < 0) {
            throw new BusException("您好，库存不足");
        }



        int updateCount = this.stockpileMapper.changeStock(stockpile.getId(), newStock, oldStock);
        if (Objects.equals(updateCount, 0)) {
            throw new BusException("更新库存失败");

        }

        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(stockpile, stockpileLog);
        stockpileLog.setChangeStock(item.getOutboundQuantity());
        stockpileLog.setOperateType(0);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRelateId(detail.getId());
        stockpileLog.setRemark("生产出库");

        return stockpileLog;
    }

    public List<ProductPlanItemEditDto> notEnoughSku(List<SalesOrderDetail> salesOrderDetails) {
        if (CollectionUtils.isEmpty(salesOrderDetails)) {
            return Lists.newArrayList();
        }

        return salesOrderDetails.stream()
                .map(this::notEnoughSku)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    private ProductPlanItemEditDto notEnoughSku(SalesOrderDetail salesOrderDetail) {

        List<Stockpile> stockpiles = this.findBySkuSn(salesOrderDetail.getSkuSn());
        // @todo 单位问题
        BigDecimal totalStock = stockpiles.stream().map(Stockpile::getStock).reduce(BigDecimal.ZERO, BigDecimal::add);
        if (BigDecimalUtil.compareBigDecimal(salesOrderDetail.getQuantity(), totalStock) <= 0) {
            // 库存足够
            return null;
        } else {
            return ProductPlanItemEditDto.builder()
                    .goodsUnit(salesOrderDetail.getGoodsUnit())
                    .price(salesOrderDetail.getPrice())
                    .quantity(BigDecimalUtil.subtract(salesOrderDetail.getQuantity(), totalStock))
                    .skuSn(salesOrderDetail.getSkuSn())
                    .spuId(salesOrderDetail.getSpuId())
                    .build();
        }




    }

    private List<Stockpile> findBySkuSn(String skuSn) {

        return this.stockpileMapper.findBySkuSn(skuSn);
    }

    public BigDecimal getStockBySkuSn(String skuSn, String goodsUnit) {
        // @todo 需要考虑多单位情况
        List<Stockpile> stockpiles = this.findBySkuSn(skuSn);
        // @todo 单位问题
        BigDecimal totalStock = stockpiles.stream().map(Stockpile::getStock).reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalStock;
    }

    /**
     * 生产入库
     *
     * @param productInboundDto
     */
    public void inbound(ProductInboundDto productInboundDto) {
        // @todo
        List<StockpileLog> stockpileLogs = Lists.newArrayList();
        productInboundDto.getInboundDetailList().forEach(item ->{

            ProductPlanItem detail = this.productPlanItemService.findById(item.getProductPlanItemId());
            try {
                StockpileLog stockpileLog = RetryUtil.retry(() -> inbound(productInboundDto, item, detail), 3, 1, 10);
                stockpileLogs.add(stockpileLog);
            } catch (Exception e) {
                throw new BusException("入库失败");
            }
        });

        if (CollectionUtils.isNotEmpty(stockpileLogs)) {
            this.stockpileLogService.save(stockpileLogs);
        }

    }

    /**
     * 生产出库
     */
    public void outbound(ProductOutboundDto outboundDto,Long tenantId) {

        ConfigDto config = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.SPECIAL_CONF, tenantId);

        boolean canOverStock = false;

        if (Objects.nonNull(config) && Objects.nonNull(config.getSpecialConfigDto())) {
            canOverStock = config.getSpecialConfigDto().getEnableOverstockDelivery();
        }

        List<StockpileLog> stockpileLogs = Lists.newArrayList();
        boolean finalCanOverStock = canOverStock;
        outboundDto.getOutboundDetailList().forEach(item ->{
            ProductPlanMaterial productPlanMaterial = this.productPlanMaterialService.findById(item.getProductPlanMaterialId());
            try {
                StockpileLog stockpileLog = RetryUtil.retry(() -> outbound(outboundDto, item, productPlanMaterial, finalCanOverStock), 3, 1, 10);
                stockpileLogs.add(stockpileLog);
            } catch (Exception e) {
                throw new BusException("出库失败");
            }
        });

        if (CollectionUtils.isNotEmpty(stockpileLogs)) {
            this.stockpileLogService.save(stockpileLogs);
        }


    }

    /**
     * 生产入库
     *
     * @param productInboundDto
     * @param item
     * @param detail
     * @return
     */
    private StockpileLog inbound(ProductInboundDto productInboundDto, cn.weiyisoft.platform.domain.wms.dto.productPlan.InboundDetail item, ProductPlanItem detail) {
        // @todo 处理多单位
        Stockpile stockpile = this.findByStorehouseIdAndSkuSn(productInboundDto.getStorehouseId(), detail.getSkuSn());

        if (Objects.isNull(stockpile)) {
            stockpile = new Stockpile();
            stockpile.setStock(BigDecimal.ZERO);

            Sku sku = this.skuService.findBySkuSn(detail.getSkuSn());

            Spu spu = this.spuService.findById(detail.getSpuId());

            Storehouse storehouse = this.storehouseService.findById(productInboundDto.getStorehouseId());

            stockpile.setBarcode(sku.getBarcode());
            // @todo
//            stockpile.setBatchSn();
//            stockpile.setBatchTime();
            stockpile.setGoodsName(spu.getName());
            stockpile.setGoodsSn(spu.getGoodsSn());
            stockpile.setGoodsUnit(detail.getGoodsUnit());
            stockpile.setRemark("");
            stockpile.setSkuSn(detail.getSkuSn());
            stockpile.setSpecification(detail.getSpecification());
            stockpile.setSpuId(detail.getSpuId());
            stockpile.setStorehouseId(productInboundDto.getStorehouseId());
            stockpile.setStorehouseName(storehouse.getName());
            stockpile.setTenantId(detail.getTenantId());

            this.save(stockpile);
        }

        BigDecimal newStock = BigDecimalUtil.add(stockpile.getStock(), item.getInboundQuantity());
        BigDecimal oleStock = stockpile.getStock();

        stockpile.setStock(newStock);

        int updateCount = this.stockpileMapper.changeStock(stockpile.getId(), newStock, oleStock);
        if (Objects.equals(updateCount, 0)) {
            throw new BusException("更新库存失败");

        }

        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(stockpile, stockpileLog);
        stockpileLog.setChangeStock(item.getInboundQuantity());
        stockpileLog.setOperateType(1);
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRelateId(detail.getId());
        stockpileLog.setRemark("生产入库");

        return stockpileLog;

    }

    public StockReportDto stockReport(Long tenantId) {
        StockReportDto stockReportDto = this.stockpileMapper.stockReport(tenantId);

//        stockReportDto.setStockWarningNum(this.stockpileMapper.stockWarningNum(tenantId));

        List<StockReportTopDto> stockReportTopDtos = this.stockpileMapper.topCost(tenantId);
        for (StockReportTopDto dto : stockReportTopDtos) {
            Spu spu = this.spuService.findById(dto.getSpuId());
            dto.setGoodsName(spu.getName());
            dto.setPic(spu.getImgUrl());

            // @todo 多单位

            dto.setQuantityStr(String.join("", dto.getQuantity().toString(), spu.getGoodsUnit()));

//            dto.setQuantityStr(this.unitConversionService.formatQuantityStr(dto.getGoodsSn(), dto.getQuantity(), spu.getGoodsUnit()));
        }

        stockReportDto.setStockReportTopDtoList(stockReportTopDtos);

        return stockReportDto;

    }

    public List<StockBySpuDto> searchBySpu(Map<String, Object> parameters, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));

        List<StockBySpuDto> stockBySpuDtos = this.stockpileMapper.searchBySpu(parameters);
        stockBySpuDtos.forEach(item->{
//            item.setQuantityStr(this.unitConversionService.formatQuantityStr(item.getGoodsSn(), item.getQuantity(), item.getGoodsUnit()));
            MinMaxPriceDto minMaxPriceDto = this.skuService.findMinMaxPrice(item.getSpuId());
            if (Objects.nonNull(minMaxPriceDto)) {
                if (BigDecimalUtil.equal(minMaxPriceDto.getMaxPrice(), minMaxPriceDto.getMinPrice())) {
                    // 价格一样
                    item.setPriceRange(BigDecimalUtil.formatMoney(minMaxPriceDto.getMaxPrice()));
                } else {
                    item.setPriceRange(String.join("-",BigDecimalUtil.formatMoney(minMaxPriceDto.getMinPrice()), BigDecimalUtil.formatMoney(minMaxPriceDto.getMaxPrice())));
                }
            }
        });

        return stockBySpuDtos;
    }

    /**
     * 领料扣减库存
     *
     * @param pickProductMaterialDetailDto
     */
    public void outbound(PickProductMaterialDetailDto pickProductMaterialDetailDto) {
        // 生产计划明细物料id
        Long productPlanItemMaterialId = pickProductMaterialDetailDto.getProductPlanItemMaterialId();

        // 添加量
        BigDecimal addQuantity = pickProductMaterialDetailDto.getAddQuantity();
        addQuantity = Objects.isNull(addQuantity) ? BigDecimal.ZERO : addQuantity;

        if (Objects.isNull(productPlanItemMaterialId)
                && Objects.isNull(addQuantity)) {
            return;
        }

        List<Stockpile> stockpiles = this.findBySkuSn(pickProductMaterialDetailDto.getSkuSn());

        if (CollectionUtils.isEmpty(stockpiles)) {
            throw new BusException("您好，库存不足");
        }



        // @todo 处理多单位
        Stockpile stockpile = stockpile = stockpiles.get(0);
        if (Objects.nonNull(productPlanItemMaterialId)) {
            // 领料（按配方+添加量）
            ProductPlanMaterial material = this.productPlanMaterialService.findById(productPlanItemMaterialId);

            BigDecimal oldStock = stockpile.getStock();

            // 总出库量,添加量
//            BigDecimal outBoundStock = BigDecimalUtil.add(material.getAddQuantity(), material.getStandardQuantity());

            BigDecimal newStock = BigDecimalUtil.subtract(stockpile.getStock(), material.getAddQuantity());

            stockpile.setStock(newStock);

            int updateCount = this.stockpileMapper.changeStock(stockpile.getId(), newStock, oldStock);
            if (Objects.equals(updateCount, 0)) {
                throw new BusException("更新库存失败");

            }

            StockpileLog stockpileLog = new StockpileLog();
            BeanUtils.copyProperties(stockpile, stockpileLog);
            stockpileLog.setId(null);
            stockpileLog.setChangeStock( material.getAddQuantity());
            stockpileLog.setOperateType(0);
            stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
            stockpileLog.setRelateId(productPlanItemMaterialId);
            stockpileLog.setRemark("生产领料出库");

            this.stockpileLogService.save(stockpileLog);
        }




    }

    public void updateSpuInfo(Set<String> skuSnSet) {
        this.stockpileMapper.updateSpuInfo(skuSnSet);
    }

    /**
     * 修改库存数量
     *
     * @param stockpile
     */
    public void updateByStock(Stockpile stockpile) {
        Stockpile oldStockpile = findById(stockpile.getId());
        if(Objects.isNull(oldStockpile)){ throw new BusException("该库存记录不存在"); }
        BigDecimal newChangeStock = BigDecimalUtil.subtract(stockpile.getStock(), oldStockpile.getStock());
        boolean operateType = newChangeStock.compareTo(BigDecimal.ZERO.stripTrailingZeros())>=0;

        StockpileLog stockpileLog = new StockpileLog();
        BeanUtils.copyProperties(oldStockpile, stockpileLog);
        stockpileLog.setId(null);
        stockpileLog.setChangeStock(newChangeStock.abs());
        stockpileLog.setStock(stockpile.getStock());
        if (operateType){stockpileLog.setOperateType(1);}
        else{stockpileLog.setOperateType(0);}
        stockpileLog.setOperateTime(MyDateUtil.currentTimestamp());
        stockpileLog.setRemark("手动修改库存数量");

        this.update(stockpile);
        stockpileLogService.save(stockpileLog);

    }

    public void updateStorehouse(Long storehouseId, String storehouseName) {
        this.stockpileMapper.updateStorehouse(storehouseId, storehouseName);

    }
}