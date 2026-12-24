package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerDto;
import cn.weiyisoft.platform.domain.maindata.dto.customer.CustomerQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-18
*/
@Mapper
public interface CustomerMapper extends CommonMapper<Customer> {

    List<CustomerDto> list(CustomerQueryDto customerQueryDto);

}