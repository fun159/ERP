package cn.weiyisoft.platform.domain.wms.dao;

import cn.hutool.core.date.DateTime;
import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.AccountReceivableDetail;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-18
*/
@Mapper
public interface AccountReceivableDetailMapper extends CommonMapper<AccountReceivableDetail> {

    List<AccountReceivableDetailDto> list(AccountReceivableDetailQueryDto accountReceivableDetailQueryDto);


    @Select("select ifnull(sum(adjust_account), 0) from wms_account_receivable_detail where customer_id = #{customerId} and date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    BigDecimal sumAccountPayable(@Param("customerId") Long customerId, @Param("accountPeriod") Timestamp accountPeriod);

    @Delete("delete from wms_account_receivable_detail where date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    void deleteByPeriod(@Param("accountPeriod") DateTime currentMonthDateTime);
}