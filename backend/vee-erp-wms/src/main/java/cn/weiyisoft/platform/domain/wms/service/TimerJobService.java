package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerQueryDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CustomerService;
import cn.weiyisoft.platform.domain.maindata.service.SupplierService;
//import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.income.SalesIncomeDto;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderDto;
import cn.weiyisoft.platform.domain.wms.entity.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class TimerJobService {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private AccountReceivableService accountReceivableService;

    @Autowired
    private IncomeService incomeService;

    @Autowired
    private AccountReceivableDetailService accountReceivableDetailService;

    @Autowired
    private SupplierService supplierService;


    @Autowired
    private AccountPayableService accountPayableService;


    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private AccountPayableDetailService accountPayableDetailService;








    /**
     * 每月1号2点出上个月的应收报表
     * 0 0 2 1 * ?
     */
    public void accountReceivableReport(String testCurrentMonth) {
        // 所有客户
        List<CustomerDto> list = this.customerService.list(CustomerQueryDto.builder().build());

        // 当前统计月份
        DateTime currentMonthDateTime = DateUtil.offsetMonth(DateUtil.date(), -1);
        if (Objects.equals(testCurrentMonth, "test")) {
            currentMonthDateTime = DateUtil.offsetMonth(DateUtil.offsetMonth(DateUtil.date(), 1), -1);

            // 删除应收
            this.accountReceivableDetailService.deleteByPeriod(currentMonthDateTime);
            this.accountReceivableService.deleteByPeriod(currentMonthDateTime);

        }

        list.forEach(item->this.calcReceivable(item, testCurrentMonth));



    }

    private void calcReceivable(CustomerDto customerDto, String testCurrentMonth) {

        AccountReceivable accountReceivable = new AccountReceivable();
        accountReceivable.setAdjustAccount(BigDecimal.ZERO);
        accountReceivable.setContactPhone(customerDto.getPhone());
        accountReceivable.setContactUserName(customerDto.getContactPeople());
        accountReceivable.setCreateTime(MyDateUtil.currentTimestamp());
        accountReceivable.setCreateUserName("");
        accountReceivable.setCustomerId(customerDto.getId());
        accountReceivable.setCustomerName(customerDto.getName());
        accountReceivable.setPerioDays(customerDto.getAccountPeriod());
        accountReceivable.setRemark("");
        accountReceivable.setSalesId(null);
        accountReceivable.setSalesUserName("");
        accountReceivable.setTenantId(customerDto.getTenantId());

        // 当前统计月份
        DateTime currentMonthDateTime = DateUtil.offsetMonth(DateUtil.date(), -1);
        if (Objects.equals(testCurrentMonth, "test")) {
            currentMonthDateTime = DateUtil.offsetMonth(DateUtil.offsetMonth(DateUtil.date(), 1), -1);
        }

        // 上一月份
        DateTime preMonthDateTime = DateUtil.offsetMonth(currentMonthDateTime, -1);

        accountReceivable.setAccountPeriod(currentMonthDateTime.toTimestamp());

        AccountReceivableQueryDto accountReceivableQueryDto = AccountReceivableQueryDto
                .builder()
                .customerId(customerDto.getId())
                .accountPeriod(preMonthDateTime.toTimestamp())
                .build();

        // 上月应收
        List<AccountReceivableDto> accountReceivableDtos = this.accountReceivableService.list(accountReceivableQueryDto);
        if (CollectionUtils.isNotEmpty(accountReceivableDtos)) {
            accountReceivable.setOpenBalance(accountReceivableDtos.get(0).getCloseBalance());
        } else {
            accountReceivable.setOpenBalance(BigDecimal.ZERO);
        }

        // 本期收款
        BigDecimal currentMonthReceive = this.incomeService.monthReceive(customerDto.getId(), currentMonthDateTime.toTimestamp());
        accountReceivable.setCurrentReceive(currentMonthReceive);

        // 最长超期的订单
        SalesOrder salesOrder = this.salesOrderService.earliestShouldPayOrder(customerDto.getId());

        accountReceivable.setOverPeriodDays(0);
        if (Objects.nonNull(salesOrder)) {
            long betweenDays = DateUtil.betweenDay(salesOrder.getCreateTime(), DateUtil.date(), false);

            if (betweenDays > customerDto.getAccountPeriod()) {
                // 超出数期
                long overPeriodDays = betweenDays - customerDto.getAccountPeriod();

                // 最长超期数(未完成付款，且已过数期)
                accountReceivable.setOverPeriodDays((int)overPeriodDays);

            }

        }


//        SalesOrderQueryDto orderQueryDto = SalesOrderQueryDto.builder()
//                .customerId(customerDto.getId())
//                .createTime(currentMonthDateTime.toTimestamp())
//                .build();

        // 本期内产生的销售订单,以及往期未完成收款的订单
        List<SalesOrderDto> salesOrderDtos = this.salesOrderService.customerSalesOrder(customerDto.getId(), currentMonthDateTime.toTimestamp());

        BigDecimal salesAmount = salesOrderDtos.stream().map(SalesOrderDto::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        // 本期销货
        accountReceivable.setSalesAmount(salesAmount);

        // 月初欠款 + 本期销货 + 调账 - 本期收款
        BigDecimal closeBalance = BigDecimalUtil.subtract(BigDecimalUtil.add(accountReceivable.getOpenBalance(), salesAmount), currentMonthReceive);
        if (closeBalance.compareTo(BigDecimal.ZERO) < 0) {
            closeBalance = BigDecimal.ZERO;
        }

        accountReceivable.setCloseBalance(closeBalance);

        // 客户授信额 - 月末欠款
        accountReceivable.setRemainAmount(BigDecimalUtil.subtract(customerDto.getCreditAmount(), closeBalance));


        this.accountReceivableService.save(accountReceivable);

        // 本期有收款的销售订单
        List<SalesIncomeDto> salesIncomeDtos = this.incomeService.receiveSalesOrders(customerDto.getId(), currentMonthDateTime.toTimestamp());


        // 报表明细
        Map<String, AccountReceivableDetail> accountReceivableDetailMap = salesOrderDtos.stream()
                .map(item -> this.convertToReceivableDetail(item, customerDto))
                .collect(Collectors.toMap(AccountReceivableDetail::getOrderSn, item -> item));

        salesIncomeDtos.forEach(item -> {
            String orderSn = item.getOrderSn();
            if (!accountReceivableDetailMap.containsKey(orderSn)) {

                // 未有订单，添加进来
                SalesOrderDto salesOrderDto = new SalesOrderDto();
                BeanUtils.copyProperties(item, salesOrderDto);
                salesOrderDto.setPayedAmount(item.getOccurAmount());
                AccountReceivableDetail accountReceivableDetail = this.convertToReceivableDetail(salesOrderDto, customerDto);
                accountReceivableDetailMap.put(accountReceivableDetail.getOrderSn(), accountReceivableDetail);

            }
        });

        Collection<AccountReceivableDetail> values = accountReceivableDetailMap.values();
        if (CollectionUtils.isNotEmpty(values)) {
            this.accountReceivableDetailService.save(new ArrayList<>(values));
        }

    }

    private AccountReceivableDetail convertToReceivableDetail(SalesOrderDto orderDto, CustomerDto customerDto) {

        AccountReceivableDetail accountReceivableDetail = new AccountReceivableDetail();
        accountReceivableDetail.setAccountPeriod(orderDto.getCreateTime());
        accountReceivableDetail.setAdjustAccount(BigDecimal.ZERO);
        accountReceivableDetail.setContactPhone(customerDto.getContactPeople());
        accountReceivableDetail.setContactUserName(customerDto.getContactPeople());
        accountReceivableDetail.setCreateTime(MyDateUtil.currentTimestamp());
        accountReceivableDetail.setCurrentReceive(orderDto.getPayedAmount());
        accountReceivableDetail.setCustomerId(customerDto.getId());
        accountReceivableDetail.setCustomerName(customerDto.getName());
        accountReceivableDetail.setOrderDateTime(orderDto.getOccurTime());
        accountReceivableDetail.setOrderSn(orderDto.getOrderSn());
        accountReceivableDetail.setOverPeriodDays(0);
        accountReceivableDetail.setPerioDays(customerDto.getAccountPeriod());
        accountReceivableDetail.setRemark("");
        accountReceivableDetail.setTenantId(customerDto.getTenantId());
        accountReceivableDetail.setSalesUserName(orderDto.getUserName());
        accountReceivableDetail.setSalesId(orderDto.getUserId());
        accountReceivableDetail.setSalesAmount(orderDto.getTotalAmount());
        DateTime receivable = DateUtil.offsetDay(orderDto.getCreateTime(), customerDto.getAccountPeriod());
        accountReceivableDetail.setReceivableDateTime(new Timestamp(receivable.getTime()));

//        accountReceivableDetail.setRemainAmount();

        return accountReceivableDetail;
    }


    /**
     * 每月1号2点出上个月的应付报表
     */
    public void accountPayableReport(String testCurrentMonth) {
        // 当前统计月份
        DateTime currentMonthDateTime = DateUtil.offsetMonth(DateUtil.date(), -1);
        if (Objects.equals(testCurrentMonth, "test")) {
            currentMonthDateTime = DateUtil.offsetMonth(DateUtil.offsetMonth(DateUtil.date(), 1), -1);

            // 删除

            this.accountPayableDetailService.deleteByPeriodAccount(currentMonthDateTime);
            this.accountPayableService.deleteByPeriodAccount(currentMonthDateTime);
        }

        // 所有客户
        List<SupplierDto> list = this.supplierService.list(SupplierQueryDto.builder().build());

        list.forEach(item ->this.calcPayable(item, testCurrentMonth));
    }

    private void calcPayable(SupplierDto supplierDto, String testCurrentMonth) {
        AccountPayable accountPayable = new AccountPayable();
        accountPayable.setAdjustAccount(BigDecimal.ZERO);
        accountPayable.setContactPhone(supplierDto.getPhone());
        accountPayable.setContactUserName(supplierDto.getContactPeople());
        accountPayable.setCreateTime(MyDateUtil.currentTimestamp());
        accountPayable.setRemark("");
        accountPayable.setSupplierId(supplierDto.getId());
        accountPayable.setSupplierName(supplierDto.getName());
        accountPayable.setTenantId(supplierDto.getTenantId());


        // 当前统计月份
        DateTime currentMonthDateTime = DateUtil.offsetMonth(DateUtil.date(), -1);
        if (Objects.equals(testCurrentMonth, "test")) {
            currentMonthDateTime = DateUtil.offsetMonth(DateUtil.offsetMonth(DateUtil.date(), 1), -1);

        }

        // 上一月份
        DateTime preMonthDateTime = DateUtil.offsetMonth(currentMonthDateTime, -1);


        accountPayable.setAccountPeriod(currentMonthDateTime.toTimestamp());

        AccountPayableQueryDto payableQueryDto = AccountPayableQueryDto.builder()
                .supplierId(supplierDto.getId())
                .accountPeriod(preMonthDateTime.toTimestamp())
                .build();
        List<AccountPayableDto> preMonthAccountPayables = this.accountPayableService.list(payableQueryDto);
        accountPayable.setOpenBalance(BigDecimal.ZERO);
        if (CollectionUtils.isNotEmpty(preMonthAccountPayables)) {
            accountPayable.setOpenBalance(preMonthAccountPayables.get(0).getCloseBalance());
        }


        // 本期采购
        BigDecimal purchaseAmount = this.purchaseOrderService.monthOrderAmount(supplierDto.getId(), currentMonthDateTime.toTimestamp());
        accountPayable.setPurchaseAmount(purchaseAmount);


        // 超欠款期（天）
        PurchaseOrderDto purchaseOrderDto = this.purchaseOrderService.earliestShouldPayOrder(supplierDto.getId());
        accountPayable.setOverPeriodMonth(0);
        if (Objects.nonNull(purchaseOrderDto)) {
            Timestamp createTime = purchaseOrderDto.getCreateTime();
            long betweenDay = DateUtil.betweenDay(createTime, MyDateUtil.currentTimestamp(), false);
            if (betweenDay > supplierDto.getPeriodMonths()) {
                accountPayable.setOverPeriodMonth((int) (betweenDay - supplierDto.getPeriodMonths()));
            }

        }

        // 查询所有未付款订单
        List<PurchaseOrderDto> purchaseOrderDtos = this.purchaseOrderService.shouldPayOrder(supplierDto.getId());

        BigDecimal currentPayable = purchaseOrderDtos.stream()
                .filter(item -> judger(supplierDto.getPeriodMonths(), item.getCreateTime(), 0))
                .map(PurchaseOrderDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal twoMonthPayable = purchaseOrderDtos.stream()
                .filter(item -> judger(supplierDto.getPeriodMonths(), item.getCreateTime(), 1))
                .map(PurchaseOrderDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal threeMonthPayable = purchaseOrderDtos.stream()
                .filter(item -> judger(supplierDto.getPeriodMonths(), item.getCreateTime(), 2))
                .map(PurchaseOrderDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);



        accountPayable.setCurrentPayable(currentPayable);
        accountPayable.setTwoMonthPayable(twoMonthPayable);
        accountPayable.setThreeMonthPayable(threeMonthPayable);
//        accountPayable.setCloseBalance();

        // 数期
        accountPayable.setPeriodMonths(supplierDto.getPeriodMonths());


        this.accountPayableService.save(accountPayable);


        List<AccountPayableDetail> accountPayableDetails
                = this.accountPayableDetailService.detailReport(supplierDto.getId(), currentMonthDateTime.toTimestamp());

        if (CollectionUtils.isNotEmpty(accountPayableDetails)) {
            DateTime finalCurrentMonthDateTime = currentMonthDateTime;
            accountPayableDetails.forEach(item->{
                item.setPeriodMonths(supplierDto.getPeriodMonths());
                item.setAdjustAccount(BigDecimal.ZERO);

                item.setOverPeriodMonth(0);
                long betweenDay = DateUtil.betweenDay(item.getCreateTime(), DateUtil.date(), false);
                if (betweenDay - supplierDto.getPeriodMonths() > 0) {
                    item.setOverPeriodMonth((int)(betweenDay - supplierDto.getPeriodMonths()));
                }

                item.setPayableDateTime(DateUtil.offsetDay(MyDateUtil.currentTimestamp(), supplierDto.getPeriodMonths()).toTimestamp());

                item.setAccountPeriod(finalCurrentMonthDateTime.toTimestamp());
                item.setCreateTime(MyDateUtil.currentTimestamp());
                item.setTenantId(supplierDto.getTenantId());
            });
            this.accountPayableDetailService.save(accountPayableDetails);
        }





    }

    private boolean judger(Integer periodMonths, Timestamp createTime, int offSetMonth) {
        DateTime endDate = DateUtil.offsetDay(createTime, periodMonths);
        DateTime overTime = DateUtil.date();
        overTime = DateUtil.offsetMonth(overTime, offSetMonth);
        return endDate.before(DateUtil.endOfMonth(overTime));
    }

}
