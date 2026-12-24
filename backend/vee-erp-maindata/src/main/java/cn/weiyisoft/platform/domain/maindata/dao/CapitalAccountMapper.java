package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;


/**
* @author lai
* @date 2020-02-19
*/
@Mapper
public interface CapitalAccountMapper extends CommonMapper<CapitalAccount> {

    List<CapitalAccountDto> list(CapitalAccountQueryDto capitalAccountQueryDto);

    @Update("update maindata_capital_account  set balance = #{newBalance} where id = #{id} and balance = #{oldBalance}")
    int change(@Param("id") Long id, @Param("newBalance") BigDecimal newBalance, @Param("oldBalance") BigDecimal oldBalance);

    @Select("select * from maindata_capital_account where tenant_id = #{tenantId}")
    List<CapitalAccountDto> findByTenantId(@Param("tenantId") Long tenantId);

    @Select("select ifnull(sum(ifnull(balance, 0)), 0) from maindata_capital_account where tenant_id = #{tenantId}")
    BigDecimal sumAmount(Long tenantId);
}