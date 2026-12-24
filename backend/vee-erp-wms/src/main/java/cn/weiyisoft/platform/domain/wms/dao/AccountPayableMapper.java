package cn.weiyisoft.platform.domain.wms.dao;

import cn.hutool.core.date.DateTime;
import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-19
*/
@Mapper
public interface AccountPayableMapper extends CommonMapper<AccountPayable> {

    List<AccountPayableDto> list(AccountPayableQueryDto accountPayableQueryDto);

    @Select("select * from wms_account_payable  where supplier_id = #{supplierId} and date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    List<AccountPayable> findBySupplierAndPeriod(@Param("supplierId") Long supplierId, @Param("accountPeriod") Timestamp accountPeriod);

    @Delete("delete from wms_account_payable where date_format(account_period,'%Y-%m') = date_format(#{accountPeriod},'%Y-%m')")
    void deleteByPeriodAccount(@Param("accountPeriod") DateTime currentMonthDateTime);

}