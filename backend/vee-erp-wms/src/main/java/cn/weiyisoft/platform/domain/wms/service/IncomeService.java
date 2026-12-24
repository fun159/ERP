package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeDto;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.income.SalesIncomeDto;
import cn.weiyisoft.platform.domain.wms.entity.Income;
import cn.weiyisoft.platform.domain.wms.dao.IncomeMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Service
@Transactional
public class IncomeService extends AbstractService<Income> {
    @Autowired
    private IncomeMapper incomeMapper;

    @Transactional(readOnly = true)
    public List<IncomeDto> list(IncomeQueryDto incomeQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.incomeMapper.list(incomeQueryDto);
    }

    @Transactional(readOnly = true)
    public List<IncomeDto> list(IncomeQueryDto incomeQueryDto) {
        return this.incomeMapper.list(incomeQueryDto);
    }

    @Transactional(readOnly = true)
    public IncomeDto incomeInfo(Long id) {
        Income income = this.findById(id);
        return IncomeDto.convertFrom(income);
    }

    public BigDecimal monthReceive(Long customerId, Timestamp currentMonthDateTime) {

        return this.incomeMapper.monthSalesReceive(customerId, currentMonthDateTime);
    }

    public List<SalesIncomeDto> receiveSalesOrders(Long customerId, Timestamp currentMonthDateTime) {
        return this.incomeMapper.receiveSalesOrders(customerId, currentMonthDateTime);
    }


    public BigDecimal monthlySalesIncome(Long tenantId) {
        return this.incomeMapper.monthlySalesIncome(tenantId);
    }

}