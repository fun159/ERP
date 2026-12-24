package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.wms.dao.CustomerUserMapper;
import cn.weiyisoft.platform.domain.wms.entity.CustomerUser;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @description: 客户关联绑定人员
 * @author: zhougx
 * @create: 2020-09-14 16:53
 **/
@Slf4j
@Service
@Transactional
public class CustomerUserService extends AbstractService<CustomerUser> {

    @Autowired
    private CustomerUserMapper customerUserMapper;

    public void deleteByCustomerId(Long customerId) {
        this.customerUserMapper.deleteByCustomerId(customerId);
    }

    public List<Long> getCustomerUserByCustomerId(Long customerId) {
        return this.customerUserMapper.getCustomerUserByCustomerId(customerId);
    }
}
