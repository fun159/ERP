package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.wms.dto.report.*;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesSummaryDto;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderService;
import cn.weiyisoft.platform.domain.wms.service.StockpileService;
import com.google.common.collect.Maps;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/report")
@Api(value = "ReportController", tags = "ReportController", description = "报表模块")
public class ReportController {

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private StockpileService stockpileService;



    @AdminLog("销售台账")
    @GetMapping(value = "/salesSummary")
    @ApiOperation("销售台账")
    public Result<SalesSummaryDto> salesSummary() {

        return R.success(this.salesOrderService.salesSummary(AdminSessionHolder.getTenantId()));
    }



    @ApiOperation("今日销售额")
    @GetMapping(value = "/todaySalesAmount")
    public Result<String> todaySalesAmount(){

        BigDecimal totalAmount = salesOrderService.todaySalesAmount(AdminSessionHolder.getTenantId());

        return R.success(BigDecimalUtil.formatMoney(totalAmount));
    }


    @ApiOperation("销售报表")
    @GetMapping(value = "/salesReport")
    public Result<List<SalesReportDto>> salesReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam ReportUnit reportUnit,
    @ApiParam(name="beginDate", value = "销售起始时间") @RequestParam(required = false) String beginDate,
    @ApiParam(name="endDate", value = "销售截止时间") @RequestParam(required = false) String endDate,
    @ApiParam(name="currencyTypeId", value = "币种id",defaultValue = "0") @RequestParam(required = false) String currencyTypeId,
    @ApiParam(name="firstPinyin", value = "分公司首字母拼音") @RequestParam(required = false) String firstPinyin
    ) {
        Map<String, Object> parameters= Maps.newHashMap();
        if (StringUtils.isNotBlank(beginDate)) {
            parameters.put("beginDate", beginDate);
        }
        if (StringUtils.isNotBlank(endDate)) {
            parameters.put("endDate", endDate);
        }
        if (StringUtils.isNotBlank(String.valueOf(currencyTypeId))) {
            parameters.put("currencyTypeId", currencyTypeId);
        }
        if (StringUtils.isNotBlank(firstPinyin)) {
            String code=RedisService.OrderType.SALES_ORDER_SN.getCode();
            if(firstPinyin.length()>2){
                firstPinyin=firstPinyin.substring(0,2);
            }
            firstPinyin=code+firstPinyin.toUpperCase();

            parameters.put("firstPinyin", firstPinyin);
        }
        parameters.put("reportUnit", reportUnit);
        parameters.put("tenantId", AdminSessionHolder.getTenantId());
        List<SalesReportDto> result = this.salesOrderService.salesReportByParameters(parameters);

        return R.success(result);
    }

//
//
//
//    @ApiOperation("热销商品报表")
//    @GetMapping(value = "/hotSalesProductReport")
//    public Result<List<HotSalesProductReportDto>> hotSalesProductReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam HotSalesProductReportUnit reportUnit) {
//
//
//        List<HotSalesProductReportDto> result = this.salesOrderService.hotSalesProductReport(reportUnit, SessionHolder.getTenantId());
//        return R.success(result);
//    }
//
    @ApiOperation("应收报表")
    @GetMapping(value = "/receivableReport")
    public Result<List<ReceivableDto>> receivableReport(@ApiParam(name="searchTxt", value = "查询关键字(客户名称/手机号)") @RequestParam(required = false) String searchTxt,
                                                        @ApiParam(name="deptId", value = "部门id") @RequestParam(required = false) String deptId,
                                                        @ApiParam(name="userId", value = "销售员id") @RequestParam(required = false) String userId) {


        Map<String, Object> parameters= Maps.newHashMap();
        if (StringUtils.isNotBlank(deptId)) {
            parameters.put("deptId", deptId);
        }
        if (StringUtils.isNotBlank(userId)) {
            parameters.put("userId", userId);
        }
        if (StringUtils.isNotBlank(searchTxt)) {
            parameters.put("searchTxt", searchTxt);
        }

        parameters.put("tenantId", AdminSessionHolder.getTenantId());


        List<ReceivableDto> receivableDtos = this.salesOrderService.receivableReport(parameters);
        return R.success(receivableDtos);
    }

//    @ApiOperation("个人业绩")
//    @GetMapping(value = "/achievementReport")
//    public Result<List<AchievementDto>> achievementReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam HotSalesProductReportUnit reportUnit) {
//
//
//        Map<String, Object> params = Maps.newHashMap();
//
//        params.put("tenantId", SessionHolder.getTenantId());
//        params.put("reportUnit", reportUnit.name());
//
//        //查询列表数据
//        SqlUtil.setParameters(params, this.roleService.findRoleNames(SessionHolder.getUserId()), SessionHolder.getUser());
//
//        List<AchievementDto> result = this.salesOrderService.achievementReport(params);
//        return R.success(result);
//    }
//
//
//    @ApiOperation("客户统计")
//    @GetMapping(value = "/customerReport")
//    public Result<CustomerReportResponse> customerReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam HotSalesProductReportUnit reportUnit) {
//
//
//        Map<String, Object> params = Maps.newHashMap();
//
//        params.put("tenantId", SessionHolder.getTenantId());
//        params.put("reportUnit", reportUnit.name());
//
//        //查询列表数据
//        SqlUtil.setParameters(params, this.roleService.findRoleNames(SessionHolder.getUserId()), SessionHolder.getUser());
//
//        List<CustomerReportDto> result = this.salesOrderService.customerReport(params);
//        CustomerReportResponse customerReportResponse = new CustomerReportResponse();
//        customerReportResponse.setCustomerReportDtoList(result);
//
//        return R.success(customerReportResponse);
//    }
//
//
//
//    @ApiOperation("供应商统计")
//    @GetMapping(value = "/supplierReport")
//    public Result<SupplierReportResponse> supplierReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam HotSalesProductReportUnit reportUnit) {
//
//
//        Map<String, Object> params = Maps.newHashMap();
//
//        params.put("tenantId", SessionHolder.getTenantId());
//        params.put("reportUnit", reportUnit.name());
//
//
//        List<SupplierReportDto> result = this.purchaseOrderService.supplierReport( params);
//        SupplierReportResponse supplierReportResponse = new SupplierReportResponse();
//        supplierReportResponse.setSupplierReportDtoList(result);
//
//        return R.success(supplierReportResponse);
//    }
//
//    @ApiOperation("现金流量统计")
//    @GetMapping(value = "/capitalReport")
//    public Result<CapitalReportResponse> capitalReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam HotSalesProductReportUnit reportUnit) {
//
//
//        Map<String, Object> params = Maps.newHashMap();
//
//        params.put("tenantId", SessionHolder.getTenantId());
//        params.put("reportUnit", reportUnit.name());
//
//
//
//        List<CapitalReportDto> incomes = this.salesOrderReceiveService.incomeList(params);
//        List<CapitalReportDto> payList = this.purchaseOrderPayService.payList(params);
//
//
//        CapitalReportResponse response = new CapitalReportResponse();
//        response.setIncomeList(incomes);
//        response.setPayList(payList);
//
//        return R.success(response);
//    }
//
//
    @ApiOperation("采购报表")
    @GetMapping(value = "/purchaseReport")
    public Result<List<PurchaseReportDto>> purchaseReport(@ApiParam(name="reportUnit", value = "报表类型", required = true) @NotNull(message = "报表类型不允许为空") @RequestParam ReportUnit reportUnit) {
        Map<String, Object> params = Maps.newHashMap();


        List<PurchaseReportDto> result = this.purchaseOrderService.purchaseReport(reportUnit, AdminSessionHolder.getTenantId());
        return R.success(result);
    }
//
//
    @ApiOperation("应付报表")
    @GetMapping(value = "/payableReport")
    public Result<List<PayableDto>> payableReport(@ApiParam(name="searchTxt", value = "查询关键字(供应商名称/手机号)") @RequestParam(required = false) String searchTxt) {


        List<PayableDto> receivableDtos = this.purchaseOrderService.payableReport(AdminSessionHolder.getTenantId(), searchTxt);
        return R.success(receivableDtos);
    }


    @ApiOperation("库存统计")
    @GetMapping(value = "/stockReport")
    public Result<StockReportDto> stockReport() {

        StockReportDto stockReportDto = this.stockpileService.stockReport(AdminSessionHolder.getTenantId());

        return R.success(stockReportDto);
    }






}
