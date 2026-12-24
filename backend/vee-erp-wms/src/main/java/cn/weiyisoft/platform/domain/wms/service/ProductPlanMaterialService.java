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

    public List<ProductPlanMaterialOutboundDto> waitForOutboundList(String orderSn, Long storehouseId) {
        return this.productPlanMaterialMapper.waitForOutboundList(orderSn,storehouseId);
    }

    public int outbound(Long productPlanMaterialId, BigDecimal afterOutboundQuantity, BigDecimal outboundQuantity) {
        return this.productPlanMaterialMapper.outbound(productPlanMaterialId, afterOutboundQuantity, outboundQuantity);
    }

    public boolean allOutbound(String orderSn) {
        SummaryInboundQuantityDto inboundQuantityDto = this.productPlanMaterialMapper.summaryOutbound(orderSn);

        return BigDecimalUtil.compareBigDecimal(inboundQuantityDto.getInboundQuantity(), inboundQuantityDto.getQuantity()) == 0;

    }

    //---------------------------------------------------------------------

    public void outbound(ProductOutboundDto productOutboundDto, Long userId) {
        //this.productPlanMaterialService.outbound(productOutboundDto,userId);
        ProductPlan productPlan = this.productPlanService.findById(productOutboundDto.getOrderId());
        if (Objects.isNull(productPlan)) {
            throw new BusException("生产计划单不存在");
        }
        // 1、子单上增加已出库
        productOutboundDto.getOutboundDetailList()
                .stream()
                .filter(item-> BigDecimalUtil.compareBigDecimal(item.getOutboundQuantity(), BigDecimal.ZERO) > 0)
                .forEach(item->{
//                    try {
//                        RetryUtil.retry(() -> this.outbound(item), 3, 1, 10);
//                    } catch (Exception e) {
//                        throw new BusException("出库失败");
//                    }
                    this.outbound(item);

                });
        // 2、出库单与出库明细
        this.outboundService.outbound(productOutboundDto);

        // 3、增加库存
        this.stockpileService.outbound(productOutboundDto,productPlan.getTenantId());

        // 4、判断主单上是否都已出库完成
        this.isOutbound(productPlan.getOrderSn(), productPlan,userId);



    }

    //判断主单上是否都已出库完成
    public void isOutbound(String orderSn, ProductPlan productPlan ,Long userId) {

        if (this.allOutbound(orderSn)){
            // 1、都已出库，修改状态

            productPlan.setOutboundStatus(1);
            //productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());

            this.productPlanService.update(productPlan);

////             2、处理待办
//            TaskTodo todo = this.taskTodoService.findByOrderSn(productPlan.getOrderSn(), userId);
//            if (Objects.nonNull(todo)) {
//                this.taskTodoService.todoConvertToDone("已出库", YesOrNo.YES.getYesOrNoInt(), todo);
//                this.taskTodoService.deleteAllTodoByOrderSn(productPlan.getOrderSn());
//            }
//            // 3.生成领料待办
//            productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());
//            List<Long> userIds = this.roleUserService.findUsersByPermission("PRODUCTPLAN_PICK_MATERIAL", productPlan.getTenantId());
//            this.createTodo(productPlan, userIds, "生产领料");
        }
    }

    private boolean outbound(OutboundDetail item) {
        ProductPlanMaterial productPlanMaterial = this.findById(item.getProductPlanMaterialId());

        BigDecimal afterOutboundQuantity = BigDecimalUtil.add(productPlanMaterial.getOutboundQuantity(), item.getOutboundQuantity());

        if (BigDecimalUtil.compareBigDecimal(productPlanMaterial.getAddQuantity(), afterOutboundQuantity) < 0) {
            // 出库数量不允许大于采购数量
            throw new BusException("出库数量不允许大于计划数量！");
        }

        int updateCount = this.outbound(item.getProductPlanMaterialId(), afterOutboundQuantity, productPlanMaterial.getOutboundQuantity());
        return updateCount > 0;
    }


    public List<ProductPlanMaterialDto> printlist(ProductPlanMaterialQueryDto planMaterialQueryDto) {
        return this.productPlanMaterialMapper.printlist(planMaterialQueryDto);
    }
}