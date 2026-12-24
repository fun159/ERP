package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.dto.currencyType.CurrencyTypeDto;
import cn.weiyisoft.platform.domain.maindata.entity.CurrencyType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-15 11:21
 **/
@Mapper
public interface CurrencyTypeMapper extends CommonMapper<CurrencyType> {


    List<CurrencyTypeDto> list(CurrencyTypeDto currencyTypeDto);

    int editByDeleteIds(@Param("ids") List<Long> ids);

    CurrencyTypeDto getCurrencyTypeByName(@Param("name") String name);

    int updateIsDefault();

    int updateExchangerateById(@Param("currencyTypeId") Long currencyTypeId, @Param("exchangerate") BigDecimal exchangerate);
}
