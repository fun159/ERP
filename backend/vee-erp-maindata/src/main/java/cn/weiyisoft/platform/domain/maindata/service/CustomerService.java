package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.CustomerMapper;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2020-02-18
*/
@Slf4j
@Service
@Transactional
public class CustomerService extends AbstractService<Customer> {
    @Autowired
    private CustomerMapper customerMapper;

    @Transactional(readOnly = true)
    public List<CustomerDto> list(CustomerQueryDto customerQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.customerMapper.list(customerQueryDto);
    }

    @Transactional(readOnly = true)
    public List<CustomerDto> list(CustomerQueryDto customerQueryDto) {
        return this.customerMapper.list(customerQueryDto);
    }

}