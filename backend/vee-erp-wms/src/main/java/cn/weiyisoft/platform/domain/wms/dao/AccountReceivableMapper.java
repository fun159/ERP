package cn.weiyisoft.platform.domain.wms.dao;

import cn.hutool.core.date.DateTime;
import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-18
*/
@Mapper
public interface AccountReceivableMapper extends CommonMapper<AccountReceivable> {

    List<AccountReceivableDto> list(AccountReceivableQueryDto accountReceivableQueryDto);

    @Select("select * from wms_account_receivable where customer_id = #{customerId} and date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    List<AccountReceivable> findByCustomerAndPeriod(@Param("customerId") Long customerId, @Param("accountPeriod") Timestamp accountPeriod);

    @Delete("delete from wms_account_receivable where date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    void deleteByPeriod(@Param("accountPeriod") DateTime currentMonthDateTime);
}