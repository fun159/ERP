package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeDto;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.income.SalesIncomeDto;
import  cn.weiyisoft.platform.domain.wms.entity.Income;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface IncomeMapper extends CommonMapper<Income> {

    List<IncomeDto> list(IncomeQueryDto incomeQueryDto);

    BigDecimal monthSalesReceive(@Param("customerId") Long customerId, @Param("occurMonth") Timestamp occurMonth);

    List<SalesIncomeDto> receiveSalesOrders(@Param("customerId") Long customerId, @Param("occurMonth") Timestamp occurMonth);

    @Select("select ifnull(sum(occur_amount), 0) from wms_income where tenant_id = #{tenantId} and relate_type = 0  and date_format(create_time,'%Y-%m') = date_format(now(),'%Y-%m')")
    BigDecimal monthlySalesIncome(@Param("tenantId") Long tenantId);
}