package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.weiyisoft.platform.base.config.ws.CustomWebSocket;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierFinanceInfo;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountLogService;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountService;
import cn.weiyisoft.platform.domain.sys.service.RoleUserService;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.GenProductPlanItemMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanStatusConst;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemEditDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.*;
import cn.weiyisoft.platform.domain.wms.dto.report.PayableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.PurchaseReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReportUnit;
import cn.weiyisoft.platform.domain.wms.entity.*;
import cn.weiyisoft.platform.domain.wms.dao.PurchaseOrderMapper;
import cn.weiyisoft.platform.gateway.ProcessInstanceApi;
import cn.weiyisoft.platform.gateway.TaskApi;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.sun.tools.javac.comp.Todo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-03-03
*/
@Slf4j
@Service
@Transactional
public class PurchaseOrderService extends AbstractService<PurchaseOrder> {
    @Autowired
    private PurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PurchaseDetailService purchaseDetailService;

    @Autowired
    private CapitalAccountService capitalAccountService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private CapitalAccountLogService capitalAccountLogService;

    @Autowired
    private TaskTodoService taskTodoService;

    @Autowired
    private TaskDoneService taskDoneService;

    @Autowired
    private RoleUserService roleUserService;

    @Autowired
    private OrderRelationService orderRelationService;

    @Autowired
    private ProductPlanService productPlanService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;


    @Autowired
    private SkuService skuService;


    @Autowired
    private ProcessInstanceApi processInstanceApi;

    @Autowired
    private TaskApi taskApi;



    @Transactional(readOnly = true)
    public List<PurchaseOrderDto> list(PurchaseOrderQueryDto purchaseOrderQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.purchaseOrderMapper.list(purchaseOrderQueryDto);
    }

    @Transactional(readOnly = true)
    public List<PurchaseOrderDto> list(PurchaseOrderQueryDto purchaseOrderQueryDto) {
        return this.purchaseOrderMapper.list(purchaseOrderQueryDto);
    }

    @Transactional(readOnly = true)
    public PurchaseOrderDto purchaseOrderInfo(Long id) {
        PurchaseOrder purchaseOrder = this.findById(id);
        if (Objects.isNull(purchaseOrder)) {
            throw new BusException("采购单不存在");
        }
        PurchaseOrderDto purchaseOrderDto = PurchaseOrderDto.convertFrom(purchaseOrder);


        PurchaseDetailQueryDto detailQueryDto = PurchaseDetailQueryDto.builder().orderId(id).build();

        List<PurchaseDetailDto> purchaseDetailDtos = this.purchaseDetailService.list(detailQueryDto);

        purchaseOrderDto.setPurchaseDetailDtoList(purchaseDetailDtos);

        return purchaseOrderDto;
    }

    public Long create(PurchaseOrder purchaseOrder, PurchaseOrderEditDto purchaseOrderEditDto, Long userId) {
        saveNewOrder(purchaseOrder, purchaseOrderEditDto, PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT);

        String processName = String.format("%s采购单(%s)", StringUtils.isBlank(purchaseOrder.getUserName()) ? "" : purchaseOrder.getUserName(), purchaseOrder.getOrderSn());

        String url = String.format("purchaseOrderSelf/purchaseOrderInfo?id=%d", purchaseOrder.getId());

        this.processInstanceApi.startProcessWithBusinessKey("Process_purchase",
                processName, "", url, purchaseOrder.getOrderSn() , userId);


        /*// 处理待办转已办
        TaskTodo todo = this.taskTodoService.findByOrderSn(purchaseOrder.getOrderSn(), userId);
        this.taskTodoService.todoConvertToDone("同意", 1, todo);

        // 如果没有待办，创建一条发起的已办
        if (Objects.isNull(todo)) {
            TaskDone taskDone = new TaskDone();
            taskDone.setHandleTime(MyDateUtil.currentTimestamp());
            taskDone.setIsReceived(1);
            taskDone.setReceiveTime(MyDateUtil.currentTimestamp());
            taskDone.setApprovalComment("提交审批");
            taskDone.setArriveTime(purchaseOrder.getCreateTime());
            taskDone.setOrderSn(purchaseOrder.getOrderSn());
            taskDone.setProcessInstanceName(String.format("%s采购单(%s)", StringUtils.isBlank(purchaseOrder.getUserName()) ? "" : purchaseOrder.getUserName(), purchaseOrder.getOrderSn()));
            taskDone.setTenantId(purchaseOrder.getTenantId());
            taskDone.setUserId(userId);
            taskDone.setUrl(url);
            taskDone.setTaskName("发起采购");
            taskDoneService.save(taskDone);
        }

        // 删除所有待办
        this.taskTodoService.deleteAllTodoByOrderSn(purchaseOrder.getOrderSn());

        // 生成新的待办
        List<Long> userIds = this.roleUserService.findUsersByPermission("PURCHASEORDER_AUDIT", purchaseOrder.getTenantId());
        createTodo(purchaseOrder, userIds, "发起采购");*/

        return purchaseOrder.getId();

    }

    public Long saveApprovalDraft(PurchaseOrder purchaseOrder, PurchaseOrderEditDto purchaseOrderEditDto) {
        saveNewOrder(purchaseOrder, purchaseOrderEditDto, PurchaseOrderStatusConst.DRAFT);
        return purchaseOrder.getId();
    }

    private void saveNewOrder(PurchaseOrder purchaseOrder, PurchaseOrderEditDto purchaseOrderEditDto,
                              PurchaseOrderStatusConst status) {
        purchaseOrder.setTotalAmount(calTotalAmount(purchaseOrderEditDto.getPurchaseDetailEditDtoList()));
        purchaseOrder.setStatus(status.getStatus());
        save(purchaseOrder);
        batchSaveDetail(purchaseOrder, purchaseOrderEditDto, false);
    }

    private void createTodo(PurchaseOrder purchaseOrder, List<Long> userIds, String taskName) {
        if (CollectionUtils.isEmpty(userIds)) {
            throw new BusException("请先配置好下一环节人员以及权限");
        }
        List<TaskTodo> todoList = userIds.stream().map(item -> {
            TaskTodo newTodo = new TaskTodo();
            newTodo.setArriveTime(MyDateUtil.currentTimestamp());
            newTodo.setUserId(item);
            newTodo.setOrderSn(purchaseOrder.getOrderSn());
            newTodo.setUrl(String.format("purchaseOrderSelf/purchaseOrderInfo?id=%d", purchaseOrder.getId()));
            newTodo.setTenantId(purchaseOrder.getTenantId());
            newTodo.setProcessInstanceName(String.format("%s采购单(%s)", StringUtils.isBlank(purchaseOrder.getUserName()) ? "" : purchaseOrder.getUserName(), purchaseOrder.getOrderSn()));
            newTodo.setTaskName(taskName);

            return newTodo;

        }).collect(Collectors.toList());

        this.taskTodoService.save(todoList);

        Map<Long, String> userIdTodoMap = todoList.stream().collect(Collectors.toMap(TaskTodo::getUserId, item -> new Gson().toJson(item)));

        // 推送通知（后面改成消息中间件 @todo）
        ThreadUtil.execute(()-> CustomWebSocket.sendMessageTo(userIdTodoMap));
    }

    private BigDecimal calTotalAmount(List<PurchaseDetailEditDto> purchaseDetailEditDtoList) {

        return purchaseDetailEditDtoList.stream()
                .map(item -> BigDecimalUtil.multiply(item.getPrice(), item.getQuantity()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    }

    private void batchSaveDetail(PurchaseOrder order, PurchaseOrderEditDto request, boolean editing) {
        Set<Long> existingIds = new HashSet<>();
        if (editing) {
            PurchaseDetailQueryDto query = PurchaseDetailQueryDto.builder().orderId(order.getId()).build();
            this.purchaseDetailService.list(query).forEach(detail -> existingIds.add(detail.getId()));
        }

        for (PurchaseDetailEditDto item : request.getPurchaseDetailEditDtoList()) {
            PurchaseDetail detail = item.convertTo();
            detail.setUpdateTime(MyDateUtil.currentTimestamp());
            detail.setTenantId(order.getTenantId());
            detail.setOrderId(order.getId());
            detail.setOrderSn(order.getOrderSn());

            if (detail.getId() == null) {
                detail.setCreateTime(detail.getUpdateTime());
                detail.setInboundQuantity(BigDecimal.ZERO);
                this.purchaseDetailService.save(detail);
            } else {
                if (!existingIds.remove(detail.getId())) {
                    throw new BusException("采购明细不属于当前草稿或填写重复");
                }
                this.purchaseDetailService.update(detail);
            }
        }
        existingIds.forEach(this.purchaseDetailService::deleteById);
    }

    public void modify(PurchaseOrder purchaseOrder, PurchaseOrderEditDto purchaseOrderEditDto, Long userId) {
        PurchaseOrder draft = this.lockByIdAndTenant(purchaseOrder.getId(), purchaseOrder.getTenantId());
        if (draft == null || !PurchaseOrderStatusConst.DRAFT.getStatus().equals(draft.getStatus())) {
            throw new BusException("只有草稿状态的采购单可以修改");
        }
        purchaseOrder.setOrderSn(draft.getOrderSn());
        // 计算订单总额
        BigDecimal totalAmount = this.calTotalAmount(purchaseOrderEditDto.getPurchaseDetailEditDtoList());
        purchaseOrder.setTotalAmount(totalAmount);

        // 待经理审批
        purchaseOrder.setStatus(PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus());

        this.update(purchaseOrder);

        this.batchSaveDetail(purchaseOrder, purchaseOrderEditDto, true);


        // 处理待办转已办
        TaskTodo todo = this.taskTodoService.findByOrderSn(purchaseOrder.getOrderSn(), userId);
        this.taskTodoService.todoConvertToDone("同意", 1, todo);

        // 删除所有待办
        this.taskTodoService.deleteAllTodoByOrderSn(purchaseOrder.getOrderSn());

        // 生成新的待办
        List<Long> userIds = this.roleUserService.findUsersByPermission("PURCHASEORDER_AUDIT", purchaseOrder.getTenantId(), userId);
        createTodo(purchaseOrder, userIds, "采购审核");
    }


    public PurchaseOrder lockByIdAndTenant(Long orderId, Long tenantId) {
        return this.purchaseOrderMapper.lockByIdAndTenant(orderId, tenantId);
    }

    public void isInbound(Long orderId, Long userId) {

        if (this.purchaseDetailService.allInbound(orderId)){
            // 都已入库

            PurchaseOrder purchaseOrder = this.findById(orderId);

            purchaseOrder.setStatus(PurchaseOrderStatusConst.FINISH.getStatus());
            purchaseOrder.setInboundStatus(1);
            this.update(purchaseOrder);


            // 2、处理待办
            TaskTodo todo = this.taskTodoService.findByOrderSn(purchaseOrder.getOrderSn(), userId);
            if (Objects.nonNull(todo)) {
                this.taskTodoService.todoConvertToDone("同意", YesOrNo.YES.getYesOrNoInt(), todo);
                this.taskTodoService.deleteAllTodoByOrderSn(purchaseOrder.getOrderSn());
            }
            // 3.触发生产计划待办 @todo

            OrderRelation orderRelation = this.orderRelationService.findByRelateOrderSn(purchaseOrder.getOrderSn());
            if (Objects.nonNull(orderRelation)) {
                List<Long> userIds = this.roleUserService.findUsersByPermission("PRODUCTPLAN_PICK_MATERIAL", purchaseOrder.getTenantId(), userId);
                ProductPlan productPlan = this.productPlanService.findByOrderSn(orderRelation.getSourceOrderSn());

                this.productPlanService.createTodo(productPlan, userIds, "生产领料");

                productPlan.setStatus(ProductPlanStatusConst.WAIT_PICK_MATERIAL.getStatus());
                this.productPlanService.update(productPlan);
            }

        }


    }

    public void pay(PaymentReqDto paymentReqDto) {
        PurchaseOrder purchaseOrder = this.findById(paymentReqDto.getPurchaseOrderId());
        // 1、校验金额
        BigDecimal oldPayedAmount = purchaseOrder.getPayedAmount();
        BigDecimal newPayedAmount = BigDecimalUtil.add(oldPayedAmount, paymentReqDto.getPayAmount());
        purchaseOrder.setPayedAmount(newPayedAmount);
        if (BigDecimalUtil.compareBigDecimal(purchaseOrder.getPayedAmount(), purchaseOrder.getTotalAmount()) > 0) {
            throw new BusException("付款金额不允许大于采购金额");
        }

        // 2、更新
        int updateCount = this.purchaseOrderMapper.pay(purchaseOrder.getId(), newPayedAmount, oldPayedAmount);
        if (updateCount <= 0) {
            throw new BusException("付款失败");
        }
        if (BigDecimalUtil.equal(newPayedAmount, purchaseOrder.getTotalAmount())) {
            purchaseOrder.setPaymentStatus(1);
            this.update(purchaseOrder);
        }



        // 3、修改资金账户
        CapitalAccount account = this.capitalAccountService.findById(paymentReqDto.getAccountId());
        if (Objects.isNull(account)) {
            throw new BusException("资金账户不存在");
        }
        BigDecimal newBalance = account.getBalance().subtract(paymentReqDto.getPayAmount());
        if (BigDecimalUtil.compareBigDecimal(newBalance, BigDecimal.ZERO) < 0) {
            throw new BusException("账户余额不足");
        }

        int accountUpdateCount = this.capitalAccountService.change(account.getId(), newBalance, account.getBalance());
        if (accountUpdateCount <= 0) {
            throw new BusException("修改资金账户失败");
        }


        // 4、资金账户明细记录
        CapitalAccountLog capitalAccountLog = new CapitalAccountLog();

        capitalAccountLog.setAccountId(account.getId());
        capitalAccountLog.setAccountName(account.getName());
        capitalAccountLog.setAccountType(account.getType());
        capitalAccountLog.setBalance(newBalance);
        capitalAccountLog.setChangeAmount(paymentReqDto.getPayAmount());
        capitalAccountLog.setDeptId(account.getDeptId());
        capitalAccountLog.setOperateTime(MyDateUtil.currentTimestamp());
        capitalAccountLog.setOperateType(0);
        capitalAccountLog.setRelateId(purchaseOrder.getId());
        capitalAccountLog.setRemark("采购付款");
        capitalAccountLog.setTenantId(account.getTenantId());
        this.capitalAccountLogService.save(capitalAccountLog);

        // 5、付款单
        Payment payment = new Payment();
        payment.setAccountId(account.getId());
        payment.setAccountName(account.getName());
        payment.setOccurTime(MyDateUtil.currentTimestamp());
        payment.setCreateTime(MyDateUtil.currentTimestamp());
//        payment.setCreateUserName();
        payment.setOccurAmount(paymentReqDto.getPayAmount());
        payment.setRelateId(purchaseOrder.getId());
        payment.setRelateOrderSn(purchaseOrder.getOrderSn());
        payment.setRelateType(0);
        payment.setRemark("采购付款");
        payment.setTenantId(account.getTenantId());
        this.paymentService.save(payment);
    }

    public BigDecimal monthOrderAmount(Long supplierId, Timestamp monthDateTime) {

        return this.purchaseOrderMapper.monthOrderAmount(supplierId, monthDateTime);
    }


    public PurchaseOrderDto earliestShouldPayOrder(Long supplierId) {

        return this.purchaseOrderMapper.earliestShouldPayOrder(supplierId);
    }

    public List<PurchaseOrderDto> shouldPayOrder(Long supplierId) {
        PurchaseOrderQueryDto orderQueryDto = PurchaseOrderQueryDto.builder()
                .supplierId(supplierId).paymentStatus(0).build();


        return this.list(orderQueryDto);

    }

    public void audit(Long id, String approvalComment, Integer isAgreed, Long userId, Integer newStatus, String taskInstanceId) {
        PurchaseOrder purchaseOrder = this.findById(id);
        if (Objects.isNull(purchaseOrder)) {
            throw new BusException("采购单不存在");
        }
        boolean checking = Objects.equals(newStatus, PurchaseOrderStatusConst.WAIT_INBOUND.getStatus());
        int expectedStatus = checking ? PurchaseOrderStatusConst.WAIT_CHECK.getStatus()
                : PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus();
        if (!Objects.equals(purchaseOrder.getStatus(), expectedStatus)) {
            throw new BusException("采购单已离开当前审核环节，请刷新后重试");
        }
        TaskTodo taskTodo = this.taskTodoService.findByOrderSn(purchaseOrder.getOrderSn(), userId);
        if (Objects.isNull(taskTodo)) {
            throw new BusException("当前环节中您没有审核权限");
        }
        boolean agreed = Objects.equals(isAgreed, YesOrNo.YES.getYesOrNoInt());
        purchaseOrder.setStatus(agreed ? newStatus : PurchaseOrderStatusConst.REJECT.getStatus());
        this.update(purchaseOrder);
        if (!StringUtils.isBlank(taskTodo.getTaskInstanceId())) {
            this.taskApi.completeTaskWithApproval(taskInstanceId, isAgreed, approvalComment, null);
            return;
        }

        this.taskTodoService.todoConvertToDone(approvalComment, isAgreed, taskTodo);
        this.taskTodoService.deleteAllTodoByOrderSn(purchaseOrder.getOrderSn());
        if (agreed) {
            String permission = checking ? "PURCHASEORDER_INBOUND" : "PURCHASEORDER_CHECK";
            List<Long> users = this.roleUserService.findUsersByPermission(permission, purchaseOrder.getTenantId());
            createTodo(purchaseOrder, users, checking ? "采购入库" : "原材料检测");
        }
    }

    public void autoCreate(ProductPlan productPlan, List<GenProductPlanItemMaterialDto> purchaseMaterialList, Long userId) {
        // 1.主单
        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setStatus(PurchaseOrderStatusConst.DRAFT.getStatus());
        purchaseOrder.setTenantId(productPlan.getTenantId());
        purchaseOrder.setCreateTime(MyDateUtil.currentTimestamp());
        purchaseOrder.setCreateUserName(productPlan.getCreateUserName());
        purchaseOrder.setOrderSn(this.redisService.genOrderNo(productPlan.getTenantId(), RedisService.OrderType.PURCHASE_ORDER_SN));
        purchaseOrder.setRemark("系统自动生成");
        purchaseOrder.setSortBy(99);
        this.save(purchaseOrder);
        // 2.子单
        List<PurchaseDetail> purchaseDetails = purchaseMaterialList.stream().map(item -> {
            ProductPlanMaterial material = this.productPlanMaterialService.findById(item.getProductPlanItemMaterialId());
            Sku sku = this.skuService.findBySkuSn(material.getSkuSn());

            if (Objects.isNull(sku)) {
                // 商品已删除
                return null;
            }


            PurchaseDetail purchaseDetail = new PurchaseDetail();
            purchaseDetail.setInboundQuantity(BigDecimal.ZERO);
            purchaseDetail.setOrderSn(purchaseOrder.getOrderSn());
            purchaseDetail.setOrderId(purchaseOrder.getId());
            purchaseDetail.setTenantId(purchaseOrder.getTenantId());
            purchaseDetail.setCreateTime(MyDateUtil.currentTimestamp());
            purchaseDetail.setUpdateTime(purchaseDetail.getCreateTime());
            purchaseDetail.setCreateUserName(purchaseOrder.getCreateUserName());
            purchaseDetail.setGoodsName(material.getGoodsName());
            purchaseDetail.setGoodsUnit(material.getGoodsUnit());
            purchaseDetail.setPrice(sku.getBuyPrice() == null ? BigDecimal.ZERO : sku.getBuyPrice());
            purchaseDetail.setQuantity(item.getPurchaseQuantity());
            purchaseDetail.setRemark(purchaseOrder.getRemark());
            purchaseDetail.setSkuSn(material.getSkuSn());
            purchaseDetail.setSpecification(material.getSpecification());
            purchaseDetail.setSpuId(material.getSpuId());
            return purchaseDetail;
        }).filter(Objects::nonNull).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(purchaseDetails)) {
            this.purchaseDetailService.save(purchaseDetails);
        }


        // 3.待办
        List<Long> userIds = this.roleUserService.findUsersByPermission("PURCHASEORDER_ADD", productPlan.getTenantId(), userId);
        if (CollectionUtils.isEmpty(userIds)) {
            throw new BusException("请配置好采购员及相关权限");
        }

        this.createTodo(purchaseOrder, userIds, "发起采购");

        // 4.建立关系
        OrderRelation orderRelation = new OrderRelation();
        orderRelation.setSourceOrderSn(productPlan.getOrderSn());
        orderRelation.setRelateOrderSn(purchaseOrder.getOrderSn());
        orderRelation.setType(2);
        orderRelation.setTenantId(productPlan.getTenantId());
        this.orderRelationService.save(orderRelation);





    }

    public List<PurchaseReportDto> purchaseReport(ReportUnit reportUnit, Long tenantId) {
        List<PurchaseReportDto> purchaseReportDtos = this.purchaseOrderMapper.purchaseReport(reportUnit.name(), tenantId);

        if (ReportUnit.DAILY == reportUnit) {
            // 日报
            purchaseReportDtos.forEach(item->{
                if (org.apache.commons.lang3.StringUtils.isNotBlank(item.getTitle())) {
                    DateTime beginDate = DateUtil.parse(String.format("%s 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
                    DateTime endDate = DateUtil.parse(String.format("%s 23:59:59", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
                    item.setBeginDate(new Timestamp(beginDate.getTime()));
                    item.setEndDate(new Timestamp(endDate.getTime()));
                }
            });

        } else if (ReportUnit.MONTHLY == reportUnit) {
            // 月报
            purchaseReportDtos.forEach(item->{
                if (org.apache.commons.lang3.StringUtils.isNotBlank(item.getTitle())) {
                    DateTime beginDate = DateUtil.parse(String.format("%s-01 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
                    DateTime endDate = DateUtil.endOfMonth(beginDate);

                    item.setBeginDate(new Timestamp(beginDate.getTime()));

                    item.setEndDate(new Timestamp(endDate.getTime()));
                }
            });
        } else {
            // 季报
            purchaseReportDtos.forEach(item->{
                String title = item.getTitle();
                if (org.apache.commons.lang3.StringUtils.isNotBlank(title)) {
                    if (Objects.equals(title, "第一季度")) {
                        DateTime beginDate = DateUtil.beginOfYear(new Date());
                        DateTime endDate = DateUtil.endOfQuarter(beginDate);

                        item.setBeginDate(new Timestamp(beginDate.getTime()));
                        item.setEndDate(new Timestamp(endDate.getTime()));

                    } else if (Objects.equals(title, "第二季度")) {
                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
                        DateTime beginDate = DateUtil.parse(String.format("%s-04-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
                        DateTime endDate = DateUtil.endOfQuarter(beginDate);

                        item.setBeginDate(new Timestamp(beginDate.getTime()));
                        item.setEndDate(new Timestamp(endDate.getTime()));

                    } else if (Objects.equals(title, "第三季度")) {
                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
                        DateTime beginDate = DateUtil.parse(String.format("%s-07-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
                        DateTime endDate = DateUtil.endOfQuarter(beginDate);

                        item.setBeginDate(new Timestamp(beginDate.getTime()));
                        item.setEndDate(new Timestamp(endDate.getTime()));

                    } else if (Objects.equals(title, "第四季度")) {
                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
                        DateTime beginDate = DateUtil.parse(String.format("%s-10-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
                        DateTime endDate = DateUtil.endOfQuarter(beginDate);

                        item.setBeginDate(new Timestamp(beginDate.getTime()));
                        item.setEndDate(new Timestamp(endDate.getTime()));

                    }


                }
            });

        }
        return purchaseReportDtos;

    }

    public List<PayableDto> payableReport(Long tenantId, String searchTxt) {

        return this.purchaseOrderMapper.payableReport(tenantId, searchTxt);
    }

    public SupplierFinanceInfo statisticCustomerFinanceInfo(Long supplierId) {
        return this.purchaseOrderMapper.statisticCustomerFinanceInfo(supplierId);
    }

    public List<PurchaseShouldPayDto> findHistoryBySupplierId(Long supplierId) {
        return this.purchaseOrderMapper.findHistoryBySupplierId(supplierId);
    }

    public BigDecimal monthlyAccountPayable(Long tenantId) {

        return this.purchaseOrderMapper.monthlyAccountPayable(tenantId);

    }
}
