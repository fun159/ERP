package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerFinanceInfoDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import cn.weiyisoft.platform.domain.maindata.service.CustomerService;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentRelateType;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.wms.entity.CustomerUser;
import cn.weiyisoft.platform.domain.wms.service.CustomerUserService;
import cn.weiyisoft.platform.domain.wms.service.SalesOrderService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.omg.CORBA.Object;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.SessionHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author lai
 * @date 2020-02-18
 */
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/customer")
@Api(value = "CustomerController", tags = "CustomerController", description = "客户模块")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private SalesOrderService salesOrderService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private CustomerUserService customerUserService;

    @AdminLog("查询客户")
    @GetMapping(value = "/customerList")
    @ApiOperation("查询客户")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_SELECT", "SALESORDER_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CustomerDto>> customerList(
            @Validated PageParameter pageParameter,
            @Validated CustomerQueryDto customerQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            customerQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }
        // 是否老板层级的角色

        boolean isBoss = this.roleService.isBoss(AdminSessionHolder.getUserId());
        if (!isBoss) {
            // 不是boss级别的人员，只能看到自己的客户以及公共的客户
            customerQueryDto.setIsBoss(0);
            customerQueryDto.setCurrentUserId(AdminSessionHolder.getUserId());
        }
        List<CustomerDto> list = this.customerService.list(customerQueryDto, pageParameter);

        list.forEach(item->{
            List<Long> longs=customerUserService.getCustomerUserByCustomerId(item.getId());
            item.setCustomerUserList(longs);
        });



        PageInfo<CustomerDto> customerPageInfo = new PageInfo<>(list);
        return R.success(customerPageInfo);
    }

    @AdminLog("新增客户")
    @PostMapping(value = "/add")
    @ApiOperation("新增客户")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CustomerEditDto customerEditDto) {
        if (Objects.nonNull(customerEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Customer customer = customerEditDto.convertTo();
        customer.setCreateTime(MyDateUtil.currentTimestamp());
        customer.setCreateUserName(AdminSessionHolder.getUserName());
        customer.setFirstPinyin(PinyinUtil.getAllFirstLetter(customer.getName()));
        customer.setFullPinyin(PinyinUtil.getPinYin(customer.getName()));
        customer.setTenantId(AdminSessionHolder.getTenantId());

        this.customerService.save(customer);

        if(customer.getBelong()==3){
            //保存客户关联绑定人员
            saveCustomerUser(customerEditDto, customer);
        }

        return R.success();
    }

    @AdminLog("修改客户")
    @PutMapping(value = "/edit")
    @ApiOperation("修改客户")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CustomerEditDto customerEditDto) {
        if (Objects.isNull(customerEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Customer customer = customerEditDto.convertTo();
        customer.setUpdateTime(MyDateUtil.currentTimestamp());
        customer.setUpdateUserName(AdminSessionHolder.getUserName());
        customer.setFirstPinyin(PinyinUtil.getAllFirstLetter(customer.getName()));
        customer.setFullPinyin(PinyinUtil.getPinYin(customer.getName()));

        if (customerEditDto.getBelong() == 2) {
            //移除已存在客户关联绑定人员
            customerUserService.deleteByCustomerId(customer.getId());

        } else if (customerEditDto.getBelong() == 3) {
            //移除已存在客户关联销售人员
            customer.setSalesId(null);
            //先移除
            customerUserService.deleteByCustomerId(customer.getId());
            //保存客户关联绑定人员
            saveCustomerUser(customerEditDto, customer);
        } else {
            //移除已存在客户关联绑定人员
            customerUserService.deleteByCustomerId(customer.getId());

            //移除已存在客户关联销售人员
            customer.setSalesId(null);
        }

        customerService.update(customer);

        return R.success();
    }

    //保存客户关联绑定人员
    private void saveCustomerUser(@RequestBody @Validated CustomerEditDto customerEditDto, Customer customer) {
        if(Objects.nonNull(customerEditDto.getCustomerUserList())){
            List<CustomerUser> customerUsers = customerEditDto.getCustomerUserList().stream().map(item -> {
                CustomerUser customerUser=new CustomerUser();
                customerUser.setCustomerId(customer.getId());
                customerUser.setUserId(item.longValue());
                customerUser.setUpdateTime(MyDateUtil.currentTimestamp());
                customerUser.setUpdateUserName(AdminSessionHolder.getUserName());
                customerUser.setCreateTime(MyDateUtil.currentTimestamp());
                customerUser.setCreateUserName(AdminSessionHolder.getUserName());
                customerUser.setTenantId(AdminSessionHolder.getTenantId());
                customerUser.setDeptId(AdminSessionHolder.getDeptId());
                return customerUser;
            }).collect(Collectors.toList());

            this.customerUserService.save(customerUsers);
        }
    }

    @AdminLog("批量删除客户")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除客户")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids) {
        customerService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除客户")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除客户")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name = "id", value = "客户id", required = true, example = "1") @NotNull(message = "客户id不允许为空") @RequestParam Long id) {
        customerService.logicalDeleteById(id);
        return R.success();
    }

    @ApiOperation("获取客户信息")
    @GetMapping(value = "/getInfo")
    public Result<CustomerDto> getInfo(@ApiParam(name = "id", value = "客户id", required = true) @NotNull(message = "id不允许为空") @RequestParam Long id) {

        Customer customer = this.customerService.findById(id);
        if (Objects.isNull(customer)) {
            throw new BusException("客户不存在");
        }


        CustomerDto customerDto = CustomerDto.convertFrom(customer);
//        BeanUtils.copyProperties(customerDto, customer);

        List<Long> longs=customerUserService.getCustomerUserByCustomerId(id);
        customerDto.setCustomerUserList(longs);
        return R.success(customerDto);
    }

    @ApiOperation("获取客户账单信息")
    @GetMapping(value = "/financeInfo")
    public Result<CustomerFinanceInfoDto> financeInfo(@ApiParam(name = "id", value = "客户id", required = true) @NotNull(message = "id不允许为空") @RequestParam Long id) {
        Customer customer = this.customerService.findById(id);
        if (Objects.isNull(customer)) {
            throw new BusException("客户不存在");
        }


        CustomerFinanceInfoDto financeInfo = this.salesOrderService.statisticCustomerFinanceInfo(id);

        return R.success(financeInfo);
    }
}
