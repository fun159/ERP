package cn.weiyisoft.platform.domain.wms.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.entity.CustomerUser;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-14 16:59
 **/
@Mapper
public interface CustomerUserMapper extends CommonMapper<CustomerUser> {

    @Delete("delete from wms_customer_user where customer_id=#{customerId}")
    void deleteByCustomerId(@Param("customerId") Long customerId);

    @Select("select user_id from wms_customer_user where customer_id=#{customerId}")
    List<Long> getCustomerUserByCustomerId(@Param("customerId") Long customerId);
}
