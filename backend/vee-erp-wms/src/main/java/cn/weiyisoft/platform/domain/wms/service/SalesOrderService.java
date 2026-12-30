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
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerFinanceInfoDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import cn.weiyisoft.platform.domain.maindata.entity.CurrencyType;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountLogService;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountService;
import cn.weiyisoft.platform.domain.maindata.service.CurrencyTypeService;
import cn.weiyisoft.platform.domain.maindata.service.CustomerService;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.RoleUserService;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import cn.weiyisoft.platform.domain.wms.dao.SalesOrderMapper;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemEditDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.report.ReportUnit;
import cn.weiyisoft.platform.domain.wms.dto.report.SalesReportDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.*;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailEditDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Income;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import cn.weiyisoft.platform.domain.wms.entity.Sku;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-03-04
*/
@Slf4j
@Service
@Transactional
public class SalesOrderService extends AbstractService<SalesOrder> {
    @Autowired
    private SalesOrderMapper salesOrderMapper;

    @Autowired
    private CapitalAccountService capitalAccountService;

    @Autowired
    private CapitalAccountLogService capitalAccountLogService;

    @Autowired
    private IncomeService incomeService;


    @Autowired
    private SalesOrderDetailService salesOrderDetailService;

    @Autowired
    private TaskTodoService taskTodoService;


    @Autowired
    private RoleUserService roleUserService;


    @Autowired
    private TaskDoneService taskDoneService;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private ProductPlanService productPlanService;


    @Autowired
    private SkuService skuService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;


    @Autowired
    private UserService userService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CurrencyTypeService currencyTypeService;


    @Transactional(readOnly = true)
    public List<SalesOrderDto> list(SalesOrderQueryDto salesOrderQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));

        List<SalesOrderDto> list  = this.salesOrderMapper.list(salesOrderQueryDto);

        list.stream().forEach(item -> item.setTotalAmountStr(BigDecimalUtil.formatMoney(item.getTotalAmount())));

        return list;
    }

    @Transactional(readOnly = true)
    public List<SalesOrderDto> list(SalesOrderQueryDto salesOrderQueryDto) {
        return this.salesOrderMapper.list(salesOrderQueryDto);
    }

    @Transactional(readOnly = true)
    public SalesOrderDto salesOrderInfo(Long id) {
        SalesOrder salesOrder = this.findById(id);
        SalesOrderDto salesOrderDto = SalesOrderDto.convertFrom(salesOrder);

        SalesOrderDetailQueryDto detailQueryDto = SalesOrderDetailQueryDto.builder().orderId(id).build();

        List<SalesOrderDetailDto> orderDetailDtos = salesOrderDetailService.list(detailQueryDto);

        salesOrderDto.setSalesOrderDetailDtoList(orderDetailDtos);

        // 订单商品总金额
        BigDecimal totalAmount = orderDetailDtos.stream()
                .map(item -> item.getPrice().multiply(item.getQuantity()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        User user = this.userService.findById(salesOrder.getUserId());
        if (Objects.nonNull(user)) {
            salesOrderDto.setRealName(user.getRealName());
        }

        Customer customer = this.customerService.findById(salesOrder.getCustomerId());
        if (Objects.nonNull(customer)) {
            salesOrderDto.setCustomerName(customer.getName());
            salesOrderDto.setCustomerPhone(customer.getPhone());
        }

        if (Objects.nonNull(salesOrderDto.getCurrencyTypeId())) {
            CurrencyType currencyType = this.currencyTypeService.findById(salesOrderDto.getCurrencyTypeId());

            if (Objects.nonNull(currencyType)) {
                salesOrderDto.setCurrencyTypeName(currencyType.getName());

            }
        }


        return salesOrderDto;
    }

    public void create(SalesOrder salesOrder, SalesOrderEditDto salesOrderEditDto, Long userId) {
        // 计算订单总额
        BigDecimal totalAmount = this.calTotalAmount(salesOrderEditDto.getSalesOrderDetailEditDtoList());
        salesOrder.setTotalAmount(totalAmount);
        salesOrder.setStatus(SalesOrderStatusConst.WAIT_FINANCE_AUDIT.getStatus());

        User sales = this.userService.findById(salesOrder.getUserId());
        if (Objects.isNull(sales)) {
            throw new BusException("销售员不存在");
        }
        salesOrder.setUserName(sales.getRealNameOrElseUserName());

        Customer customer = this.customerService.findById(salesOrder.getCustomerId());
        if (Objects.isNull(customer)) {
            throw new BusException("客户不存在");
        }
        salesOrder.setCustomerName(customer.getName());

        this.save(salesOrder);

        this.batSaveDetail(salesOrder, salesOrderEditDto, false);

        // 产生一条已办
        TaskDone taskDone = new TaskDone();
        taskDone.setHandleTime(MyDateUtil.currentTimestamp());
        taskDone.setIsReceived(1);
        taskDone.setReceiveTime(MyDateUtil.currentTimestamp());
        taskDone.setApprovalComment("提交审批");
        taskDone.setArriveTime(salesOrder.getCreateTime());
        taskDone.setOrderSn(salesOrder.getOrderSn());
        taskDone.setProcessInstanceName(String.format("%s销售单(%s)", salesOrder.getCustomerName(), salesOrder.getOrderSn()));
        taskDone.setTenantId(salesOrder.getTenantId());
        taskDone.setUserId(userId);
        taskDone.setTaskName("发起销售单");
        taskDone.setUrl(String.format("salesOrderSelf/salesOrderInfo?id=%d", salesOrder.getId()));

        taskDoneService.save(taskDone);

        // 插入待办
        // 查找当前商户下，且具有审核权限的人员

        List<Long> userIds = roleUserService.findUsersByPermission("SALESORDER_FINANCE_AUDIT", salesOrder.getTenantId());
        createTodo(salesOrder, userIds, "财务经理审核");
    }

    public void createTodo(SalesOrder salesOrder, List<Long> userIds, String taskName) {
        if (CollectionUtils.isEmpty(userIds)) {
            throw new BusException("请先配置好下一环节审核人");
        }

        List<TaskTodo> taskTodoList = userIds.stream().map(item -> {

            TaskTodo taskTodo = new TaskTodo();
            taskTodo.setArriveTime(MyDateUtil.currentTimestamp());
            taskTodo.setProcessInstanceName(String.format("%s销售单(%s)", salesOrder.getCustomerName(), salesOrder.getOrderSn()));
            taskTodo.setTenantId(salesOrder.getTenantId());
            taskTodo.setUrl(String.format("salesOrderSelf/salesOrderInfo?id=%d", salesOrder.getId()));
            taskTodo.setUserId(item);
            taskTodo.setOrderSn(salesOrder.getOrderSn());
            taskTodo.setTaskName(taskName);
            return taskTodo;

        }).collect(Collectors.toList());

        this.taskTodoService.save(taskTodoList);

        Map<Long, String> userIdTodoMap = taskTodoList.stream().collect(Collectors.toMap(TaskTodo::getUserId, item -> new Gson().toJson(item)));

        // 推送通知（后面改成消息中间件 @todo）
        ThreadUtil.execute(()-> CustomWebSocket.sendMessageTo(userIdTodoMap));
    }

    private BigDecimal calTotalAmount(List<SalesOrderDetailEditDto> orderDetailEditDtos) {
        if (CollectionUtils.isEmpty(orderDetailEditDtos)) {
            throw new BusException("请新增商品或配料");
        }
        for (SalesOrderDetailEditDto detail : orderDetailEditDtos) {
            BigDecimal quantity = detail.getQuantity();
            if (quantity == null || quantity.signum() <= 0
                    || quantity.stripTrailingZeros().scale() > 4) {
                throw new BusException("销售数量必须大于0，最多保留4位小数");
            }
        }

        return orderDetailEditDtos.stream()
                .map(item -> BigDecimalUtil.multiply(item.getPrice(), item.getQuantity()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    }

    private void batSaveDetail(SalesOrder salesOrder, SalesOrderEditDto salesOrderEditDto, boolean isModify) {
        if (isModify) {
            this.salesOrderDetailService.deleteByOrderId(salesOrder.getId());
        }
        List<SalesOrderDetailEditDto> salesOrderDetailEditDtoList = salesOrderEditDto.getSalesOrderDetailEditDtoList();
        List<SalesOrderDetail> orderDetails = salesOrderDetailEditDtoList.stream().map(item -> {
            SalesOrderDetail salesOrderDetail = item.convertTo();
            salesOrderDetail.setCreateTime(MyDateUtil.currentTimestamp());
            salesOrderDetail.setUpdateTime(salesOrderDetail.getCreateTime());
            salesOrderDetail.setOrderId(salesOrder.getId());
            salesOrderDetail.setOrderSn(salesOrder.getOrderSn());
            salesOrderDetail.setTenantId(salesOrder.getTenantId());
            salesOrderDetail.setOutboundQuantity(BigDecimal.ZERO);


            Sku sku = this.skuService.findBySkuSn(salesOrderDetail.getSkuSn());
            if (Objects.nonNull(sku)) {
                salesOrderDetail.setCostPrice(sku.getBuyPrice());
                salesOrderDetail.setSpuId(sku.getSpuId());
            }

            return salesOrderDetail;
        }).collect(Collectors.toList());

        if (CollectionUtils.isNotEmpty(orderDetails)) {
            this.salesOrderDetailService.save(orderDetails);
        }
    }

    public void modify(SalesOrder salesOrder, SalesOrderEditDto salesOrderEditDto) {
        // 计算订单总额
        BigDecimal totalAmount = this.calTotalAmount(salesOrderEditDto.getSalesOrderDetailEditDtoList());
        salesOrder.setTotalAmount(totalAmount);

        this.update(salesOrder);
        this.batSaveDetail(salesOrder, salesOrderEditDto, true);
    }


    public void isOutbound(Long orderId, Long userId) {

        if (this.salesOrderDetailService.allOutbound(orderId)){
            // 1、都已出库，修改状态

            SalesOrder salesOrder = this.findById(orderId);

            // Warehouse shipment updates fulfillment. Customer sign-off closes the order.
            salesOrder.setOutboundStatus(1);

            this.update(salesOrder);

            // 2、处理待办
            TaskTodo todo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);
            if (Objects.nonNull(todo)) {
                this.taskTodoService.todoConvertToDone("同意", YesOrNo.YES.getYesOrNoInt(), todo);
                this.taskTodoService.deleteAllTodoByOrderSn(salesOrder.getOrderSn());
            }
        }
    }

    public void income(IncomeReqDto incomeReqDto) {
        SalesOrder salesOrder = this.findById(incomeReqDto.getSalesOrderId());

        // 1、校验金额
        BigDecimal oldPayedAmount = salesOrder.getPayedAmount();
        BigDecimal newPayedAmount = BigDecimalUtil.add(oldPayedAmount, incomeReqDto.getPayAmount());
        salesOrder.setPayedAmount(newPayedAmount);

        if (BigDecimalUtil.compareBigDecimal(newPayedAmount, salesOrder.getTotalAmount()) > 0) {
            throw new BusException("收款金额不允许大于销售金额");
        }

        // 2、更新
        int updateCount = this.salesOrderMapper.pay(salesOrder.getId(), newPayedAmount, oldPayedAmount);
        if (updateCount <= 0) {
            throw new BusException("收款失败");
        }

        if (BigDecimalUtil.equal(newPayedAmount, salesOrder.getTotalAmount())) {
            salesOrder.setPaymentStatus(1);
            this.update(salesOrder);
        }

        // 3、修改资金账户
        CapitalAccount account = this.capitalAccountService.findById(incomeReqDto.getAccountId());
        if (Objects.isNull(account)) {
            throw new BusException("资金账户不存在");
        }
        BigDecimal newBalance = account.getBalance().add(incomeReqDto.getPayAmount());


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
        capitalAccountLog.setChangeAmount(incomeReqDto.getPayAmount());
        capitalAccountLog.setDeptId(account.getDeptId());
        capitalAccountLog.setOperateTime(MyDateUtil.currentTimestamp());
        capitalAccountLog.setOperateType(1);
        capitalAccountLog.setRelateId(salesOrder.getId());
        capitalAccountLog.setRemark("销售收款");
        capitalAccountLog.setTenantId(account.getTenantId());
        this.capitalAccountLogService.save(capitalAccountLog);

        // 5、付款单
        Income income = new Income();
        income.setAccountId(account.getId());
        income.setAccountName(account.getName());
        income.setOccurTime(MyDateUtil.currentTimestamp());
        income.setCreateTime(MyDateUtil.currentTimestamp());
        income.setOccurAmount(incomeReqDto.getPayAmount());
        income.setRelateId(salesOrder.getId());
        income.setRelateOrderSn(salesOrder.getOrderSn());
        income.setRelateType(0);
        income.setRemark("销售收款");
        income.setTenantId(account.getTenantId());
        this.incomeService.save(income);

    }

    public SalesOrder earliestShouldPayOrder(Long customerId) {
        return salesOrderMapper.earliestShouldPayOrder(customerId);
    }

    public List<SalesOrderDto> customerSalesOrder(Long customerId, Timestamp reportMonth) {

        return this.salesOrderMapper.customerSalesOrder(customerId, reportMonth);
    }


    public void audit(Long id, String approvalComment, Integer isAgreed, Long userId) {
        SalesOrder salesOrder = this.findById(id);
        if (Objects.isNull(salesOrder)) {
            throw new BusException("销售单不存在");
        }

        // 不同意
        if (Objects.equals(isAgreed, YesOrNo.NO.getYesOrNoInt())) {
            // 订单状态
            salesOrder.setStatus(SalesOrderStatusConst.REJECT.getStatus());

            // 待办变成已办
            TaskTodo taskTodo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);
            this.taskTodoService.todoConvertToDone(approvalComment, isAgreed, taskTodo);
            // 删除所有待办
            this.taskTodoService.deleteAllTodoByOrderSn(salesOrder.getOrderSn());

        } else {
            // 同意，判断库存是否足够
            List<SalesOrderDetail> salesOrderDetails = this.salesOrderDetailService.findByOrderSn(salesOrder.getOrderSn());
            // 待生产商品(库存不足)列表
            List<ProductPlanItemEditDto> productPlanItemEditDtos = this.stockpileService.notEnoughSku(salesOrderDetails);


            // 当前待办
            TaskTodo taskTodo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);

            // 删除所有待办
            this.taskTodoService.deleteAllTodoByOrderSn(salesOrder.getOrderSn());

            // 待办变已办
            this.taskTodoService.todoConvertToDone(approvalComment, isAgreed, taskTodo);

            if (CollectionUtils.isEmpty(productPlanItemEditDtos)) {
                // 库存足够，

                // 订单状态
                salesOrder.setStatus(SalesOrderStatusConst.WAIT_DELIVERY.getStatus());

                // 生成新的待办
                List<Long> outboundUsers = this.roleUserService.findUsersByPermission("SALESORDER_OUTBOUND", taskTodo.getTenantId());
                createTodo(taskTodo, outboundUsers, "出库");
            } else {
                // 库存不足，生成生产计划
                this.productPlanService.autoCreate(salesOrder, productPlanItemEditDtos, userId);

                salesOrder.setStatus(SalesOrderStatusConst.PURCHASING.getStatus());

            }

        }

        // 更新销售单
        this.update(salesOrder);

    }

    /**
     * 签收结单
     * 前置条件：出库单已由仓库确认（outbound_status = 1），且订单尚未完成
     * 采用带条件更新，重复签收与并发签收均只会成功一次
     */
    public void sign(Long id, Long userId) {
        SalesOrder salesOrder = this.findById(id);
        if (Objects.isNull(salesOrder)) {
            throw new BusException("销售单不存在");
        }
        if (!Objects.equals(salesOrder.getOutboundStatus(), 1)) {
            throw new BusException("订单尚未出库，不能签收结单");
        }
        if (Objects.equals(salesOrder.getStatus(), SalesOrderStatusConst.FINISH.getStatus())) {
            throw new BusException("订单已完成，请勿重复签收");
        }

        User user = this.userService.findById(userId);
        String signUserName = Objects.nonNull(user) ? user.getRealNameOrElseUserName() : null;

        int updateCount = this.salesOrderMapper.signOff(id, SalesOrderStatusConst.FINISH.getStatus(),
                MyDateUtil.currentTimestamp(), signUserName);
        if (updateCount <= 0) {
            throw new BusException("签收失败，订单状态已被其他操作变更，请刷新后重试");
        }
    }

    /**
     * 订单详情页的关联单据：由本销售单派生的生产计划 + 销售出库单
     */
    public List<RelatedBillDto> relatedBills(String orderSn) {
        List<RelatedBillDto> relatedBills = new ArrayList<>();
        if (StringUtils.isBlank(orderSn)) {
            return relatedBills;
        }
        relatedBills.addAll(this.salesOrderMapper.findRelatedPlan(orderSn));
        relatedBills.addAll(this.salesOrderMapper.findRelatedOutbound(orderSn));
        return relatedBills;
    }

    private void createTodo(TaskTodo taskTodo, List<Long> outboundUsers, String taskName) {
        if (CollectionUtils.isEmpty(outboundUsers)) {
            throw new BusException("请先配置好下一环节处理人以及相关的权限");
        }

        List<TaskTodo> taskTodos = outboundUsers.stream().map(item -> {
            TaskTodo newTodo = new TaskTodo();
            BeanUtils.copyProperties(taskTodo, newTodo);
            newTodo.setId(null);
            newTodo.setUserId(item);
            newTodo.setArriveTime(MyDateUtil.currentTimestamp());
            newTodo.setTaskName(taskName);
            return newTodo;
        }).collect(Collectors.toList());

        this.taskTodoService.save(taskTodos);

        Map<Long, String> userIdTodoMap = taskTodos.stream().collect(Collectors.toMap(TaskTodo::getUserId, item -> new Gson().toJson(item)));

        // 推送通知（后面改成消息中间件 @todo）
        ThreadUtil.execute(()-> CustomWebSocket.sendMessageTo(userIdTodoMap));
    }


    public SalesOrder findByOrderSn(String orderSn) {

        return this.salesOrderMapper.findByOrderSn(orderSn);
    }


    public CustomerFinanceInfoDto statisticCustomerFinanceInfo(Long customerId) {

        return this.salesOrderMapper.statisticCustomerFinanceInfo(customerId);
    }


    public BigDecimal todaySalesAmount(Long tenantId) {
        return salesOrderMapper.todaySalesAmount(tenantId);

    }

//    public List<SalesReportDto> salesReport(ReportUnit reportUnit, Long tenantId) {
//        List<SalesReportDto> salesReportDtos;
//        if (ReportUnit.DAILY == reportUnit) {
//            // 日报
//            salesReportDtos = this.salesOrderMapper.dailyReport(tenantId);
//            salesReportDtos.forEach(item->{
//                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
//                if (StringUtils.isNotBlank(item.getTitle())) {
//                    DateTime beginDate = DateUtil.parse(String.format("%s 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
//                    DateTime endDate = DateUtil.parse(String.format("%s 23:59:59", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
//
//                    item.setBeginDate(new Timestamp(beginDate.getTime()));
//
//                    item.setEndDate(new Timestamp(endDate.getTime()));
//                }
//            });
//
//        } else if (ReportUnit.MONTHLY == reportUnit) {
//            // 月报
//            salesReportDtos = this.salesOrderMapper.monthlyReport(tenantId);
//            salesReportDtos.forEach(item->{
//                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
//                if (StringUtils.isNotBlank(item.getTitle())) {
//                    DateTime beginDate = DateUtil.parse(String.format("%s-01 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
//                    DateTime endDate = DateUtil.endOfMonth(beginDate);
//
//                    item.setBeginDate(new Timestamp(beginDate.getTime()));
//
//                    item.setEndDate(new Timestamp(endDate.getTime()));
//                }
//            });
//        } else {
//            // 季报
//            salesReportDtos = this.salesOrderMapper.quarterReport(tenantId);
//            salesReportDtos.forEach(item->{
//                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
//                String title = item.getTitle();
//                if (StringUtils.isNotBlank(title)) {
//                    if (Objects.equals(title, "第一季度")) {
//                        DateTime beginDate = DateUtil.beginOfYear(new Date());
//                        DateTime endDate = DateUtil.endOfQuarter(beginDate);
//
//                        item.setBeginDate(new Timestamp(beginDate.getTime()));
//                        item.setEndDate(new Timestamp(endDate.getTime()));
//
//                    } else if (Objects.equals(title, "第二季度")) {
//                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
//                        DateTime beginDate = DateUtil.parse(String.format("%s-04-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
//                        DateTime endDate = DateUtil.endOfQuarter(beginDate);
//
//                        item.setBeginDate(new Timestamp(beginDate.getTime()));
//                        item.setEndDate(new Timestamp(endDate.getTime()));
//
//                    } else if (Objects.equals(title, "第三季度")) {
//                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
//                        DateTime beginDate = DateUtil.parse(String.format("%s-07-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
//                        DateTime endDate = DateUtil.endOfQuarter(beginDate);
//
//                        item.setBeginDate(new Timestamp(beginDate.getTime()));
//                        item.setEndDate(new Timestamp(endDate.getTime()));
//
//                    } else if (Objects.equals(title, "第四季度")) {
//                        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
//                        DateTime beginDate = DateUtil.parse(String.format("%s-10-01 00:00:00", currentYear), "yyyy-MM-dd HH:mm:ss");
//                        DateTime endDate = DateUtil.endOfQuarter(beginDate);
//
//                        item.setBeginDate(new Timestamp(beginDate.getTime()));
//                        item.setEndDate(new Timestamp(endDate.getTime()));
//
//                    }
//
//
//                }
//            });
//
//        }
//
//
//
//        return salesReportDtos;
//    }

    public List<ReceivableDto> receivableReport(Map<String, Object> parameters) {

        return this.salesOrderMapper.receivableReport(parameters);
    }

    public SalesSummaryDto salesSummary(Long tenantId) {
        Long salesOrderCount = this.salesOrderMapper.monthlySalesOrderCount(tenantId);

        BigDecimal income = this.incomeService.monthlySalesIncome(tenantId);

        BigDecimal currentDateSales = this.salesOrderMapper.currentDateSales(tenantId);

        BigDecimal accountReceivable = salesOrderMapper.monthlyAccountReceivable(tenantId);

        BigDecimal accountPayable = this.purchaseOrderService.monthlyAccountPayable(tenantId);



        return SalesSummaryDto.builder()
                .salesOrderCount(salesOrderCount)
                .salesIncomeAmount(income)
                .currentDateSalesAmount(currentDateSales)
                .accountReceivable(accountReceivable)
                .accountPayable(accountPayable)
                .build();


    }

    public List<SalesOrderDto> findHistoryByCustomerId(Long customerId) {
        List<SalesOrderDto> salesOrders = this.salesOrderMapper.findHistoryByCustomerId(customerId);
        salesOrders.forEach(item -> item.setTotalAmountStr(BigDecimalUtil.formatMoney(item.getTotalAmount())));
        return salesOrders;
    }

    public void salesManagerAudit(Long id, String approvalComment, Integer isAgreed, Long userId) {
        SalesOrder salesOrder = this.findById(id);
        if (Objects.isNull(salesOrder)) {
            throw new BusException("销售单不存在");
        }

        TaskTodo taskTodo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);
        if(Objects.isNull(taskTodo)){
            throw new BusException("当前环节中您没有审核权限");
        }

        // 不同意
        if (Objects.equals(isAgreed, YesOrNo.NO.getYesOrNoInt())) {
            // 订单状态
            salesOrder.setStatus(SalesOrderStatusConst.REJECT.getStatus());

            // 待办变成已办
            //TaskTodo taskTodo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);
            this.taskTodoService.todoConvertToDone(approvalComment, isAgreed, taskTodo);
            // 删除所有待办
            this.taskTodoService.deleteAllTodoByOrderSn(salesOrder.getOrderSn());

        } else {
            // 同意
            salesOrder.setStatus(SalesOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus());

            // 当前待办
            //TaskTodo taskTodo = this.taskTodoService.findByOrderSn(salesOrder.getOrderSn(), userId);

            // 删除所有待办
            this.taskTodoService.deleteAllTodoByOrderSn(salesOrder.getOrderSn());

            // 待办变已办
            this.taskTodoService.todoConvertToDone(approvalComment, isAgreed, taskTodo);

            // 生成新的待办
            List<Long> financeUserIds = this.roleUserService.findUsersByPermission("SALESORDER_AUDIT", taskTodo.getTenantId());

            createTodo(taskTodo, financeUserIds, "销售经理审核");

        }

        // 更新销售单
        this.update(salesOrder);

    }

    public List<SalesReportDto> salesReportByParameters(Map<String, Object> parameters) {
        ReportUnit reportUnit = (ReportUnit) parameters.get("reportUnit");

        List<SalesReportDto> salesReportDtos;
        if (ReportUnit.DAILY == reportUnit) {
            // 日报
            salesReportDtos = this.salesOrderMapper.dailyReportByParameters(parameters);
            salesReportDtos.forEach(item->{
                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
                if (StringUtils.isNotBlank(item.getTitle())) {
                    DateTime beginDate = DateUtil.parse(String.format("%s 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
                    DateTime endDate = DateUtil.parse(String.format("%s 23:59:59", item.getTitle()), "yyyy-MM-dd HH:mm:ss");

                    item.setBeginDate(new Timestamp(beginDate.getTime()));

                    item.setEndDate(new Timestamp(endDate.getTime()));
                }
            });

        } else if (ReportUnit.MONTHLY == reportUnit) {
            // 月报
            salesReportDtos = this.salesOrderMapper.monthlyReportByParameters(parameters);
            salesReportDtos.forEach(item->{
                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
                if (StringUtils.isNotBlank(item.getTitle())) {
                    DateTime beginDate = DateUtil.parse(String.format("%s-01 00:00:00", item.getTitle()), "yyyy-MM-dd HH:mm:ss");
                    DateTime endDate = DateUtil.endOfMonth(beginDate);

                    item.setBeginDate(new Timestamp(beginDate.getTime()));

                    item.setEndDate(new Timestamp(endDate.getTime()));
                }
            });
        } else {
            // 季报
            salesReportDtos = this.salesOrderMapper.quarterReportParameters(parameters);
            salesReportDtos.forEach(item->{
                item.setProfitAmount(item.getSalesAmount().subtract(item.getTotalCost()).subtract(item.getTotalFee()));
                String title = item.getTitle();
                if (StringUtils.isNotBlank(title)) {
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



        return salesReportDtos;
    }
}
