package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.thread.ThreadUtil;
import cn.weiyisoft.platform.base.config.ws.CustomWebSocket;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.RetryUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.service.RoleUserService;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.*;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.OutboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemEditDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialOutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderStatusConst;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderStatusConst;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanMapper;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-28
*/
@Slf4j
@Service
@Transactional
public class ProductPlanService extends AbstractService<ProductPlan> {
    @Autowired
    private ProductPlanMapper productPlanMapper;


    @Autowired
    private ProductPlanItemService productPlanItemService;

    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;

    @Autowired
    private SpuService spuService;


    @Autowired
    private SkuService skuService;

    @Autowired
    private RedisService redisService;


    @Autowired
    private ProductConfigItemService productConfigItemService;


    @Autowired
    private OrderRelationService orderRelationService;

    @Autowired
    private TaskTodoService taskTodoService;

    @Autowired
    private TaskDoneService taskDoneService;


    @Autowired
    private RoleUserService roleUserService;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;





    @Transactional(readOnly = true)
    public List<ProductPlanDto> list(ProductPlanQueryDto productPlanQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.productPlanMapper.list(productPlanQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ProductPlanDto> list(ProductPlanQueryDto productPlanQueryDto) {
        return this.productPlanMapper.list(productPlanQueryDto);
    }

    public ProductPlanDto productPlanInfo(Long id) {

        ProductPlan productPlan = this.findById(id);
        if (Objects.isNull(productPlan)) {
            throw new BusException("生产计划不存在");
        }

        ProductPlanDto productPlanDto = ProductPlanDto.convertFrom(productPlan);

        ProductPlanItemQueryDto queryDto = ProductPlanItemQueryDto.builder().planId(id).build();
        List<ProductPlanItemDto> productPlanItemDtos = this.productPlanItemService.list(queryDto);
        // 获取对应的原材料
        productPlanItemDtos.forEach(item -> {
            ProductPlanMaterialQueryDto planMaterialQueryDto = ProductPlanMaterialQueryDto.builder().planItemId(item.getId()).build();
            List<ProductPlanMaterialDto> list = this.productPlanMaterialService.list(planMaterialQueryDto);

            /*list.forEach(materialDto -> {
                BigDecimal initQuantity = BigDecimalUtil.multiply(materialDto.getStandardQuantity(), item.getQuantity());
                materialDto.setAddQuantity(initQuantity);
                materialDto.setStandardQuantity(initQuantity);
            });*/


            item.setProductPlanMaterialDtoList(list);

            // 库存
            BigDecimal stock = this.stockpileService.getStockBySkuSn(item.getSkuSn(), item.getGoodsUnit());
            item.setStock(stock);

        });


        productPlanDto.setProductPlanItemDtoList(productPlanItemDtos);
        return productPlanDto;
    }

    public void create(ProductPlan productPlan, ProductPlanEditDto productPlanEditDto) {
        // 计算总额
        BigDecimal totalAmount = this.calTotalAmount(productPlanEditDto.getProductPlanItemEditDtoList());
        productPlan.setTotalAmount(totalAmount);

        productPlan.setStatus(ProductPlanStatusConst.DRAFT.getStatus());
        this.save(productPlan);
        this.batchSavePlanItems(productPlan, productPlanEditDto.getProductPlanItemEditDtoList(), false);

    }

    private void batchSavePlanItems(ProductPlan productPlan, List<ProductPlanItemEditDto> productPlanItemEditDtoList, boolean isModify) {
        if (isModify) {
            this.productPlanItemService.deleteByPlanId(productPlan.getId());
            this.productPlanMaterialService.deleteByOrderSn(productPlan.getOrderSn());
        }

//        List<ProductPlanItemEditDto> productPlanItemEditDtoList = productPlanEditDto.getProductPlanItemEditDtoList();
        if (CollectionUtils.isEmpty(productPlanItemEditDtoList)) {
            return;
        }

        List<ProductPlanItem> productPlanItems = productPlanItemEditDtoList.stream().map(item -> {
            ProductPlanItem productPlanItem = item.convertTo();
            productPlanItem.setOrderSn(productPlan.getOrderSn());
            Spu spu = this.spuService.findById(item.getSpuId());
            productPlanItem.setModel(spu.getModel());
            Sku sku = this.skuService.findBySkuSn(item.getSkuSn());
            productPlanItem.setSpecification(sku.getSpecification());
            productPlanItem.setTenantId(productPlan.getTenantId());
            productPlanItem.setPlanId(productPlan.getId());
            productPlanItem.setInboundQuantity(BigDecimal.ZERO);
            return productPlanItem;
        }).collect(Collectors.toList());

        this.productPlanItemService.save(productPlanItems);

        // 初始化原材料
        this.productPlanMaterialService.init(productPlanItems);
    }

    private BigDecimal calTotalAmount(List<ProductPlanItemEditDto> productPlanItemEditDtoList) {

        return productPlanItemEditDtoList.stream()
                .map(item -> BigDecimalUtil.multiply(item.getPrice(), item.getQuantity()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    }

    public void modify(ProductPlan productPlan, ProductPlanEditDto productPlanEditDto) {
        // 计算总额
        BigDecimal totalAmount = this.calTotalAmount(productPlanEditDto.getProductPlanItemEditDtoList());
        productPlan.setTotalAmount(totalAmount);
        
        this.update(productPlan);
        this.batchSavePlanItems(productPlan, productPlanEditDto.getProductPlanItemEditDtoList(), true);
    }

    public void genPlanDetail(List<GenProductPlanItemDto> genProductPlanItemDtos, Long userId) {
        // 1.修改采购量

        List<GenProductPlanItemMaterialDto> itemMaterialDtos = genProductPlanItemDtos.stream()
                .flatMap(item -> item.getProductPlanItemMaterialDtoList().stream())
                .collect(Collectors.toList());


        itemMaterialDtos.forEach(this.productPlanMaterialService::updateMaterial);

        // 2.采购列表
        List<GenProductPlanItemMaterialDto> purchaseMaterialList = itemMaterialDtos.stream()
                .filter(Objects::nonNull)
                .filter(item -> BigDecimalUtil.compareBigDecimal(item.getPurchaseQuantity(), BigDecimal.ZERO) > 0)
                .collect(Collectors.toList());

        ProductPlanItem productPlanItem = this.productPlanItemService
                .findById(genProductPlanItemDtos.get(0).getProductPlanItemId());

        ProductPlan productPlan = this.findById(productPlanItem.getPlanId());

        // 待办变已办
        TaskTodo todo = this.taskTodoService.findByOrderSn(productPlan.getOrderSn(), userId);
        if (Objects.nonNull(todo)) {
            this.taskTodoService.todoConvertToDone("同意", YesOrNo.YES.getYesOrNoInt(), todo);
        } else {
            // 没有待办,即创建一条已办（发起人环节）
            // 产生一条已办
            TaskDone taskDone = new TaskDone();
            taskDone.setHandleTime(MyDateUtil.currentTimestamp());
            taskDone.setIsReceived(1);
            taskDone.setReceiveTime(MyDateUtil.currentTimestamp());
            taskDone.setApprovalComment("提交审批");
            taskDone.setArriveTime(productPlan.getCreateTime());
            taskDone.setOrderSn(productPlan.getOrderSn());
            taskDone.setProcessInstanceName(String.format("生产计划单(%s)", productPlan.getOrderSn()));
            taskDone.setTenantId(productPlan.getTenantId());
            taskDone.setUserId(userId);
            taskDone.setUrl(String.format("productPlan/addProductPlan?id=%d", productPlan.getId()));

            taskDoneService.save(taskDone);
        }

        this.taskTodoService.deleteAllTodoByOrderSn(productPlan.getOrderSn());

        // @todo 生成采购
        if (CollectionUtils.isNotEmpty(purchaseMaterialList)) {
            // 需要采购，生成采购单以及待办
            productPlan.setStatus(ProductPlanStatusConst.PURCHASE_MATERIAL_ING.getStatus());

            // 生成采购单，采购明细，以及待办
            this.purchaseOrderService.autoCreate(productPlan, purchaseMaterialList, userId);

        } else {

            // 3.生成领料待办
            productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());
            List<Long> userIds = this.roleUserService.findUsersByPermission("PRODUCTPLAN_PICK_MATERIAL", productPlan.getTenantId(), userId);
            this.createTodo(productPlan, userIds, "生产领料");
        }

        // 4.修改计划单状态
        this.update(productPlan);
    }

    /**
     * 销售时，如果库存不足，自动发起生产计划
     *
     * @param salesOrder
     * @param productPlanItemEditDtos
     * @param userId
     */
    public void autoCreate(SalesOrder salesOrder, List<ProductPlanItemEditDto> productPlanItemEditDtos, Long userId) {
        // 1.生成生产计划
        ProductPlan productPlan = new ProductPlan();
        productPlan.setCreateTime(MyDateUtil.currentTimestamp());
        // @todo 确定发起人? 产生待办?
        productPlan.setCreateUserName(null);
        productPlan.setOrderSn(this.redisService.genOrderNo(salesOrder.getTenantId(), RedisService.OrderType.PRODUCT_PLAN_SN));
        productPlan.setPlanTime(null);
        productPlan.setProducer(null);
        productPlan.setProducerId(null);
        productPlan.setRemark("系统自动生成计划");
        productPlan.setStatus(ProductPlanStatusConst.DRAFT.getStatus());
        productPlan.setTenantId(salesOrder.getTenantId());

        this.save(productPlan);
        this.batchSavePlanItems(productPlan, productPlanItemEditDtos, false);

        List<Long> userIds = this.roleUserService.findUsersByPermission("PRODUCTPLAN_ADD", salesOrder.getTenantId(), userId);
        createTodo(productPlan, userIds, "发起生产计划");



        // 4、记录计划单与销售单间的关系
        OrderRelation orderRelation = new OrderRelation();
        orderRelation.setSourceOrderSn(salesOrder.getOrderSn());
        orderRelation.setRelateOrderSn(productPlan.getOrderSn());
        orderRelation.setType(1);
        orderRelation.setTenantId(salesOrder.getTenantId());
        this.orderRelationService.save(orderRelation);





    }

    public void createTodo(ProductPlan productPlan, List<Long> userIds, String taskName) {
        if (CollectionUtils.isEmpty(userIds)) {
            throw new BusException("请配置好生产入库");
        }
        List<TaskTodo> taskTodos = userIds.stream().map(item -> {
            TaskTodo taskTodo = new TaskTodo();
            taskTodo.setArriveTime(MyDateUtil.currentTimestamp());
            taskTodo.setUserId(item);
            taskTodo.setOrderSn(productPlan.getOrderSn());
            taskTodo.setUrl(String.format("productPlan/addProductPlan?id=%d", productPlan.getId()));
            taskTodo.setTenantId(productPlan.getTenantId());
            taskTodo.setProcessInstanceName(String.format("生产计划单(%s)", productPlan.getOrderSn()));
            taskTodo.setTaskName(taskName);
            return taskTodo;
        }).collect(Collectors.toList());

        this.taskTodoService.save(taskTodos);
        Map<Long, String> userIdTodoMap = taskTodos.stream().collect(Collectors.toMap(TaskTodo::getUserId, item -> new Gson().toJson(item)));

        // 推送通知（后面改成消息中间件 @todo）
        ThreadUtil.execute(()-> CustomWebSocket.sendMessageTo(userIdTodoMap));
    }

    public void pickMaterial(List<PickProductMaterialDto> request, Long userId, Long tenantId) {
        ProductPlanItem first = this.productPlanItemService.findById(request.get(0).getProductPlanItemId());
        if (first == null) {
            throw new BusException("生产计划明细不存在");
        }
        ProductPlan plan = this.lockById(first.getPlanId());
        requireAccessiblePlan(plan, tenantId);
        if (!Objects.equals(plan.getStatus(), ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus())) {
            throw new BusException("生产计划不处于待领料状态");
        }

        Map<Long, ProductPlanMaterialDto> materials = this.productPlanMaterialService.list(
                ProductPlanMaterialQueryDto.builder().orderSn(plan.getOrderSn()).tenantId(plan.getTenantId()).build())
                .stream().collect(Collectors.toMap(ProductPlanMaterialDto::getId, material -> material));
        boolean hasRequestedQuantity = false;
        for (PickProductMaterialDto line : request) {
            if (CollectionUtils.isEmpty(line.getPickProductMaterialDetailDtos())) {
                throw new BusException("领料明细不能为空");
            }
            for (PickProductMaterialDetailDto detail : line.getPickProductMaterialDetailDtos()) {
                ProductPlanMaterialDto material = materials.remove(detail.getProductPlanItemMaterialId());
                BigDecimal quantity = detail.getAddQuantity();
                if (material == null || !Objects.equals(material.getPlanItemId(), line.getProductPlanItemId())) {
                    throw new BusException("用料明细不存在、重复或不属于该生产计划");
                }
                if (quantity == null || quantity.signum() < 0 || quantity.scale() > 4
                        || quantity.precision() - quantity.scale() > 26) {
                    throw new BusException("申请数量必须是最多四位小数的非负数");
                }
                hasRequestedQuantity |= quantity.signum() > 0;
                this.productPlanMaterialService.updateAddQuantity(material.getId(), quantity);
            }
        }
        if (!hasRequestedQuantity || !materials.isEmpty()) {
            throw new BusException("请提交全部用料明细，且至少有一项申请数量大于零");
        }

        plan.setStatus(ProductPlanStatusConst.WAIT_MATERIAL_OUTBOUND.getStatus());
        plan.setOutboundStatus(0);
        this.update(plan);
        this.transitionProductionTodo(plan, userId, "PRODUCTPLAN_OUTBOUND", "确认生产领料出库");
    }

    void transitionProductionTodo(ProductPlan plan, Long userId, String permission, String taskName) {
        TaskTodo todo = this.taskTodoService.findByOrderSn(plan.getOrderSn(), userId);
        if (todo != null) {
            this.taskTodoService.todoConvertToDone("同意", YesOrNo.YES.getYesOrNoInt(), todo);
        }
        this.taskTodoService.deleteAllTodoByOrderSn(plan.getOrderSn());
        List<Long> userIds = this.roleUserService.findUsersByPermission(permission, plan.getTenantId(), userId);
        if (CollectionUtils.isNotEmpty(userIds)) {
            this.createTodo(plan, userIds, taskName);
        }
    }

    public ProductPlan lockById(Long id) {
        return this.productPlanMapper.lockById(id);
    }

    public ProductPlan findByOrderSn(String orderSn) {
        return this.productPlanMapper.findByOrderSn(orderSn);
    }

    public void isInbound(Long orderId, Long userId) {
        if (!this.productPlanItemService.allInbound(orderId)){
            return;

        }
        // 都已入库

        ProductPlan productPlan1 = this.findById(orderId);

        productPlan1.setStatus(PurchaseOrderStatusConst.FINISH.getStatus());
        productPlan1.setInboundStatus(YesOrNo.YES.getYesOrNoInt());
        this.update(productPlan1);


        // 2、处理待办
        TaskTodo todo = this.taskTodoService.findByOrderSn(productPlan1.getOrderSn(), userId);
        if (Objects.nonNull(todo)) {
            this.taskTodoService.todoConvertToDone("同意", YesOrNo.YES.getYesOrNoInt(), todo);
            this.taskTodoService.deleteAllTodoByOrderSn(productPlan1.getOrderSn());
        }
        // 3.触发销售待办 @todo

        OrderRelation orderRelation = this.orderRelationService.findByRelateOrderSn(productPlan1.getOrderSn());
        if (Objects.nonNull(orderRelation)) {
            List<Long> userIds = this.roleUserService.findUsersByPermission("SALESORDER_OUTBOUND", productPlan1.getTenantId(), userId);
            SalesOrder salesOrder = this.salesOrderService.findByOrderSn(orderRelation.getSourceOrderSn());

            this.salesOrderService.createTodo(salesOrder, userIds, "销售出库");

            salesOrder.setStatus(SalesOrderStatusConst.WAIT_DELIVERY.getStatus());
            this.salesOrderService.update(salesOrder);
        }

    }


    public List<ProductPlanMaterialOutboundDto> waitForOutboundList(Long id, Long storehouseId, Long tenantId) {
        ProductPlan plan = this.findById(id);
        requireMaterialOutbound(plan, tenantId);
        return this.productPlanMaterialService.waitForOutboundList(plan.getOrderSn(), storehouseId, plan.getTenantId());
    }

    void requireMaterialOutbound(ProductPlan plan, Long tenantId) {
        requireAccessiblePlan(plan, tenantId);
        if (!Objects.equals(plan.getStatus(), ProductPlanStatusConst.WAIT_MATERIAL_OUTBOUND.getStatus())) {
            throw new BusException("生产计划没有待确认的领料申请");
        }
    }

    private void requireAccessiblePlan(ProductPlan plan, Long tenantId) {
        if (plan == null || (tenantId != null && !Objects.equals(tenantId, plan.getTenantId()))) {
            throw new BusException("生产计划单不存在");
        }
    }

    public ProductPlanPrintDto productPlanPrint(Long id) {
        ProductPlan productPlan = this.findById(id);
        if (Objects.isNull(productPlan)) {
            throw new BusException("生产计划不存在");
        }

        ProductPlanPrintDto productPlanPrintDto = ProductPlanPrintDto.convertFrom(productPlan);

        ProductPlanItemQueryDto queryDto = ProductPlanItemQueryDto.builder().planId(id).build();
        List<ProductPlanItemDto> productPlanItemDtos = this.productPlanItemService.list(queryDto);
        // 获取对应的原材料
        Map<String,ProductPlanMaterialDto> materialMap = new HashMap<>();
        productPlanItemDtos.forEach(item -> {
            ProductPlanMaterialQueryDto planMaterialQueryDto = ProductPlanMaterialQueryDto.builder().planItemId(item.getId()).build();
            List<ProductPlanMaterialDto> list = this.productPlanMaterialService.printlist(planMaterialQueryDto);
            list.forEach(materialDto -> {
                if(Objects.isNull(materialMap.get(materialDto.getSkuSn()))){
                    materialMap.put(materialDto.getSkuSn(),materialDto);
                }else{
                    ProductPlanMaterialDto productPlanMaterialDto = materialMap.get(materialDto.getSkuSn());
                    productPlanMaterialDto.setAddQuantity(BigDecimalUtil.add(productPlanMaterialDto.getAddQuantity(),materialDto.getAddQuantity()));
                    materialMap.put(productPlanMaterialDto.getSkuSn(),productPlanMaterialDto);
                }
            });


            item.setProductPlanMaterialDtoList(list);


        });


        productPlanPrintDto.setProductPlanMaterialDtoList(new ArrayList<ProductPlanMaterialDto>(materialMap.values()));
        return productPlanPrintDto;
    }


    //----------------------------------------------------------------------------------------------------
//    public void outbound(ProductOutboundDto productOutboundDto, Long userId) {
//        //this.productPlanMaterialService.outbound(productOutboundDto,userId);
//        ProductPlan productPlan = this.findById(productOutboundDto.getOrderId());
//        if (Objects.isNull(productPlan)) {
//            throw new BusException("生产计划单不存在");
//        }
//        // 1、子单上增加已出库
//        productOutboundDto.getOutboundDetailList()
//                .stream()
//                .filter(item-> BigDecimalUtil.compareBigDecimal(item.getOutboundQuantity(), BigDecimal.ZERO) > 0)
//                .forEach(item->{
////                    try {
////                        RetryUtil.retry(() -> this.outbound(item), 3, 1, 10);
////                    } catch (Exception e) {
////                        throw new BusException("出库失败");
////                    }
//                    this.outbound(item);
//
//                });
//        // 2、出库单与出库明细
//        this.outboundService.outbound(productOutboundDto);
//
//        // 3、增加库存
//        this.stockpileService.outbound(productOutboundDto,productPlan.getTenantId());
//        if (this.productPlanMaterialService.allOutbound(productPlan.getOrderSn())){
//            log.info(">>>>>");
//        }
//
//        // 4、判断主单上是否都已出库完成
//        this.isOutbound(productPlan.getOrderSn(), productPlan,userId);
//
//
//
//    }
//
//    //判断主单上是否都已出库完成
//    public void isOutbound(String orderSn, ProductPlan productPlan ,Long userId) {
//
//        if (this.productPlanMaterialService.allOutbound(orderSn)){
//            // 1、都已出库，修改状态
//
//            productPlan.setOutboundStatus(1);
//            //productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());
//
//            this.update(productPlan);
//
//////             2、处理待办
////            TaskTodo todo = this.taskTodoService.findByOrderSn(productPlan.getOrderSn(), userId);
////            if (Objects.nonNull(todo)) {
////                this.taskTodoService.todoConvertToDone("已出库", YesOrNo.YES.getYesOrNoInt(), todo);
////                this.taskTodoService.deleteAllTodoByOrderSn(productPlan.getOrderSn());
////            }
////            // 3.生成领料待办
////            productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());
////            List<Long> userIds = this.roleUserService.findUsersByPermission("PRODUCTPLAN_PICK_MATERIAL", productPlan.getTenantId());
////            this.createTodo(productPlan, userIds, "生产领料");
//        }
//    }
//
//    private boolean outbound(OutboundDetail item) {
//        ProductPlanMaterial productPlanMaterial = this.productPlanMaterialService.findById(item.getProductPlanMaterialId());
//
//        BigDecimal afterOutboundQuantity = BigDecimalUtil.add(productPlanMaterial.getOutboundQuantity(), item.getOutboundQuantity());
//
//        if (BigDecimalUtil.compareBigDecimal(productPlanMaterial.getAddQuantity(), afterOutboundQuantity) < 0) {
//            // 出库数量不允许大于采购数量
//            throw new BusException("出库数量不允许大于计划数量！");
//        }
//
//        int updateCount = this.productPlanMaterialService.outbound(item.getProductPlanMaterialId(), afterOutboundQuantity, productPlanMaterial.getOutboundQuantity());
//        return updateCount > 0;
//    }
}
