package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.dao.CurrencyTypeMapper;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.maindata.entity.Company;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import cn.weiyisoft.platform.domain.maindata.service.CompanyService;
import cn.weiyisoft.platform.domain.maindata.service.CustomerService;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.IncomeReqDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.RelatedBillDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderEditDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOutboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOutboundDto;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.salesOrder.SalesOrderDto;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author lai
 * @date 2020-03-04
 */
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/salesOrder")
@Api(value = "SalesOrderController", tags = "SalesOrderController", description = "销售单模块")
public class SalesOrderController {

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private SalesOrderDetailService salesOrderDetailService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private RedisService redisService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private UserService userService;

    @Autowired
    private DeptService deptService;

    @Autowired
    private CurrencyTypeMapper currencyTypeMapper;


    @Autowired
    private CompanyService companyService;


    @AdminLog("查询销售单")
    @GetMapping(value = "/salesOrderList")
    @ApiOperation("查询销售单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<SalesOrderDto>> salesOrderList(
            @Validated PageParameter pageParameter,
            @Validated SalesOrderQueryDto salesOrderQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            salesOrderQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        // 是否老板层级的角色

        boolean isBoss = this.roleService.isBoss(AdminSessionHolder.getUserId());
        if (!isBoss) {
            // 不是boss级别的人员，只能看到自己的客户以及公共的客户
            salesOrderQueryDto.setIsBoss(0);
            salesOrderQueryDto.setCurrentUserId(AdminSessionHolder.getUserId());
            salesOrderQueryDto.setCurrentUserName(AdminSessionHolder.getUserName());
        }

        PageInfo<SalesOrderDto> salesOrderPageInfo = new PageInfo<>(this.salesOrderService.list(salesOrderQueryDto, pageParameter));
        return R.success(salesOrderPageInfo);
    }

    @AdminLog("销售单详情信息")
    @GetMapping(value = "/salesOrderInfo")
    @ApiOperation("销售单详情信息")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_SELECT"}, logical = Logical.OR)
    public Result<SalesOrderDto> salesOrderInfo(
            @ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id
    ) {
        SalesOrderDto salesOrderDto = this.salesOrderService.salesOrderInfo(id);
        Customer customer = customerService.findById(salesOrderDto.getCustomerId());
        salesOrderDto.setContactPeople(customer.getContactPeople());
        salesOrderDto.setAddress(customer.getAddress());
        User user = userService.findById(salesOrderDto.getUserId());
        salesOrderDto.setSalePhone(Objects.nonNull(user)? user.getPhone():null);

        if (Objects.nonNull(salesOrderDto.getCompanyId())) {
            Company company = this.companyService.findById(salesOrderDto.getCompanyId());
            if (Objects.nonNull(company)) {
                salesOrderDto.setCompanyDto(CompanyDto.convertFrom(company));
            }
        }

        return R.success(salesOrderDto);
    }

    public DeptDto getParentLabelObject(DeptDto label, List<DeptDto> list) {
        if (label.getPid() == 0) {
            return label;
        }

        DeptDto l = list.stream().filter(
                x -> Objects.equals(x.getId(), label.getPid())
        ).findFirst().get();

        return getParentLabelObject(l, list);
    }

    public List<DeptDto> getParentCategoryObject(List<DeptDto> deptList, long id) {


        List<DeptDto> collect = deptList
                .stream()
                .filter(m -> m.getId() == id)
                .collect(Collectors.toList());

        return collect;
    }

    @AdminLog("新增销售单")
    @PostMapping(value = "/add")
    @ApiOperation("新增销售单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_ADD"}, logical = Logical.OR)
    public Result<SalesOrder> create(@Validated @RequestBody SalesOrderEditDto salesOrderEditDto) {
        if (Objects.nonNull(salesOrderEditDto.getId())) {
            throw new BusException("该记录已存在");
        }

        // 订单号生成
        if (Objects.isNull(salesOrderEditDto.getOrderSn())) {
            salesOrderEditDto.setOrderSn(this.redisService.genOrderNo(AdminSessionHolder.getTenantId(), RedisService.OrderType.SALES_ORDER_SN));
        }

        // 销售人员
        if (Objects.isNull(salesOrderEditDto.getUserId())) {
            salesOrderEditDto.setUserId(AdminSessionHolder.getUserId());
            salesOrderEditDto.setUserName(AdminSessionHolder.getUserName());
        }

        SalesOrder salesOrder = salesOrderEditDto.convertTo();
        salesOrder.setCreateTime(MyDateUtil.currentTimestamp());
        salesOrder.setCreateUserName(AdminSessionHolder.getUserName());
        salesOrder.setTenantId(AdminSessionHolder.getTenantId());
        salesOrder.setOccurTime(MyDateUtil.currentTimestamp());

        this.salesOrderService.create(salesOrder, salesOrderEditDto, AdminSessionHolder.getUserId());

        //修改币种汇率
        if(Objects.nonNull(salesOrder.getCurrencyTypeId()) && Objects.nonNull(salesOrder.getExchangerate())){
            this.currencyTypeMapper.updateExchangerateById(salesOrder.getCurrencyTypeId(),salesOrder.getExchangerate());
        }

        return R.success(salesOrder);
    }

    @AdminLog("修改销售单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改销售单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody SalesOrderEditDto salesOrderEditDto) {
        if (Objects.isNull(salesOrderEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        SalesOrder salesOrder = salesOrderEditDto.convertTo();
        salesOrder.setUpdateTime(MyDateUtil.currentTimestamp());
        salesOrder.setUpdateUserName(AdminSessionHolder.getUserName());
        salesOrder.setTenantId(AdminSessionHolder.getTenantId());

        salesOrderService.modify(salesOrder, salesOrderEditDto);

        //修改币种汇率
        if(Objects.nonNull(salesOrder.getCurrencyTypeId()) && Objects.nonNull(salesOrder.getExchangerate())){
            this.currencyTypeMapper.updateExchangerateById(salesOrder.getCurrencyTypeId(),salesOrder.getExchangerate());
        }
        return R.success();
    }

    @AdminLog("批量删除销售单")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除销售单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids) {
        salesOrderService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除销售单")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除销售单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id) {
        salesOrderService.deleteById(id);
        return R.success();
    }


    @AdminLog("销售经理审核")
    @PostMapping(value = "/salesManagerAudit")
    @ApiOperation("销售经理审核")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_AUDIT"}, logical = Logical.OR)
    public Result<String> approveAsSalesManager(
            @ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "approvalComment", value = "审核意见", required = true, example = "同意") @NotBlank(message = "审核意见不允许为空") @RequestParam String approvalComment,
            @ApiParam(name = "isAgreed", value = "是否同意（1：是，0：不同意）", required = true, example = "1") @NotNull(message = "是否同意不允许为空") @RequestParam Integer isAgreed
    ) {
        salesOrderService.audit(id, approvalComment, isAgreed, AdminSessionHolder.getUserId());

        return R.success();
    }


    @AdminLog("财务审核")
    @PostMapping(value = "/audit")
    @ApiOperation("财务审核")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_FINANCE_AUDIT"}, logical = Logical.OR)
    public Result<String> approveAsFinance(
            @ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "approvalComment", value = "审核意见", required = true, example = "同意") @NotBlank(message = "审核意见不允许为空") @RequestParam String approvalComment,
            @ApiParam(name = "isAgreed", value = "是否同意（1：是，0：不同意）", required = true, example = "1") @NotNull(message = "是否同意不允许为空") @RequestParam Integer isAgreed
    ) {

        salesOrderService.salesManagerAudit(id, approvalComment, isAgreed, AdminSessionHolder.getUserId());
        return R.success();
    }

    @AdminLog("签收结单")
    @PostMapping(value = "/sign")
    @ApiOperation("签收结单")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_SELECT"}, logical = Logical.OR)
    public Result<String> sign(
            @ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id
    ) {
        this.salesOrderService.sign(id, AdminSessionHolder.getUserId());
        return R.success();
    }


    @AdminLog("查询关联单据")
    @GetMapping(value = "/relatedOrders")
    @ApiOperation("查询关联单据")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_SELECT"}, logical = Logical.OR)
    public Result<List<RelatedBillDto>> relatedOrders(
            @ApiParam(name = "orderSn", value = "销售单号", required = true, example = "XS202412250001") @NotBlank(message = "销售单号不允许为空") @RequestParam String orderSn
    ) {
        return R.success(this.salesOrderService.relatedBills(orderSn));
    }


    @AdminLog("生成销售单号")
    @GetMapping(value = "/genOrderSn")
    @ApiOperation("生成销售单号")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_ADD"}, logical = Logical.OR)
    public Result<String> genOrderSn() {
        DeptQueryDto deptQueryDto = DeptQueryDto.builder().build();
        List<DeptDto> deptList = this.deptService.list(deptQueryDto);
        List<DeptDto> parentIds = new ArrayList<>();
        List<DeptDto> deptDtos = getParentTaxCompanyIds(deptList, AdminSessionHolder.getDeptId(), parentIds).stream().filter(s -> s.getLevel() == 2).collect(Collectors.toList());
        String firstPinyin="";
        if (Objects.nonNull(deptDtos) && deptDtos.size() > 0) {
            firstPinyin=deptDtos.get(0).getFirstPinyin();
            if(Objects.nonNull(firstPinyin) && firstPinyin.length()>2){
                firstPinyin=deptDtos.get(0).getFirstPinyin().substring(0,2);
            }
            firstPinyin=firstPinyin.toUpperCase();
        }
        String orderNo = this.redisService.genOrderNo(AdminSessionHolder.getTenantId(), RedisService.OrderType.SALES_ORDER_SN);
        StringBuffer stringBuffer = new StringBuffer(orderNo);
        orderNo=stringBuffer.insert(2, firstPinyin).toString();
        return R.success(orderNo);
    }


    @AdminLog("待出库列表")
    @GetMapping(value = "/waitForOutboundList")
    @ApiOperation("待出库列表")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_OUTBOUND"}, logical = Logical.OR)
    public Result<List<SalesOutboundDetailDto>> waitForOutboundList(
            @ApiParam(name = "id", value = "销售单id", required = true, example = "1") @NotNull(message = "销售单id不允许为空") @RequestParam Long id,
            @ApiParam(name = "storehouseId", value = "仓库id", required = true, example = "1") @NotNull(message = "仓库id不允许为空") @RequestParam Long storehouseId
    ) {
        List<SalesOutboundDetailDto> salesOutboundDetailDtos = this.salesOrderDetailService.waitForOutboundList(id, storehouseId);
        return R.success(salesOutboundDetailDtos);
    }


    @AdminLog("出库")
    @PostMapping(value = "/outbound")
    @ApiOperation("出库")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_OUTBOUND"}, logical = Logical.OR)
    public Result<String> outbound(@Validated @RequestBody SalesOutboundDto outboundDto) {

        this.salesOrderDetailService.outbound(outboundDto, AdminSessionHolder.getUserId(), AdminSessionHolder.getTenantId());

        return R.success();
    }


    @AdminLog("收款")
    @PostMapping(value = "/income")
    @ApiOperation("收款")
    @RequiresPermissions(value = {"ADMIN", "SALESORDER_PAY"}, logical = Logical.OR)
    public Result<String> income(@Validated @RequestBody IncomeReqDto incomeReqDto) {

        this.salesOrderService.income(incomeReqDto);

        return R.success();
    }

    @ApiOperation("历史订单列表")
    @GetMapping(value = "/historyOrderList")
    public Result<List<SalesOrderDto>> historyOrderList(@ApiParam(name = "id", value = "客户id", required = true) @NotNull(message = "id不允许为空") @RequestParam Long id) {

        List<SalesOrderDto> salesOrderDtos = this.salesOrderService.findHistoryByCustomerId(id);
        return R.success(salesOrderDtos);
    }


    private List<DeptDto> getParentTaxCompanyIds(List<DeptDto> deptDtoList, Long id, List<DeptDto> parentIds) {
        // 获取指定机构的所有上级机构信息
        deptDtoList.stream().forEach(deptDto -> {
            if (Objects.isNull(deptDto.getPid())) {
                return;
            }
            //判断是否有父节点
            if (id.equals(deptDto.getId())) {
                parentIds.add(deptDto);
                getParentTaxCompanyIds(deptDtoList, deptDto.getPid(), parentIds);
            }
        });
        return parentIds;
    }
}
