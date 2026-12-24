package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CustomerService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CustomerServiceTest extends BaseTest {
    @Autowired
    private CustomerService customerService;

    @Test
    public void testFindAll() {
        List<Customer> all = this.customerService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<CustomerDto> all = this.customerService.list(new CustomerQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testList2() {
        CustomerQueryDto customerQueryDto = new CustomerQueryDto();
        customerQueryDto.setCurrentUserId(157L);
        customerQueryDto.setIsBoss(0);

        List<CustomerDto> all = this.customerService.list(customerQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }
    @Test
    public void testGetCustomerUserByCustomerId() {


        Customer customer = this.customerService.findById(38l);
        log.info(">>>>{}", new Gson().toJson(customer));
    }

}
