package cn.weiyisoft.platform.domain.wms.dao;

import cn.hutool.core.date.DateTime;
import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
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
* @date 2020-03-19
*/
@Mapper
public interface AccountPayableDetailMapper extends CommonMapper<AccountPayableDetail> {

    List<AccountPayableDetailDto> list(AccountPayableDetailQueryDto accountPayableDetailQueryDto);

    List<AccountPayableDetail> detailReport(@Param("supplierId") Long supplierId, @Param("monthTime")Timestamp monthTime);

    @Select("select ifnull(SUM(adjust_account), 0) from wms_account_payable_detail where supplier_id = #{supplierId} and date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    BigDecimal sumAccountPayable(@Param("supplierId") Long supplierId, @Param("accountPeriod") Timestamp accountPeriod);

    @Delete("delete from wms_account_payable_detail where date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    void deleteByPeriodAccount(@Param("accountPeriod") DateTime currentMonthDateTime);
}