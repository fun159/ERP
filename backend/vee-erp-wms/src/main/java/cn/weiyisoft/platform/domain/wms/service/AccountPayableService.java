package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import cn.weiyisoft.platform.domain.wms.dao.AccountPayableMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import tk.mybatis.mapper.entity.Condition;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-03-19
*/
@Slf4j
@Service
@Transactional
public class AccountPayableService extends AbstractService<AccountPayable> {
    @Autowired
    private AccountPayableMapper accountPayableMapper;

    @Transactional(readOnly = true)
    public List<AccountPayableDto> list(AccountPayableQueryDto accountPayableQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.accountPayableMapper.list(accountPayableQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AccountPayableDto> list(AccountPayableQueryDto accountPayableQueryDto) {
        return this.accountPayableMapper.list(accountPayableQueryDto);
    }

    @Transactional(readOnly = true)
    public AccountPayableDto accountPayableInfo(Long id) {
        AccountPayable accountPayable = this.findById(id);
        return AccountPayableDto.convertFrom(accountPayable);
    }

    public AccountPayable findBySupplierAndPeriod(Long supplierId, Timestamp accountPeriod) {
        List<AccountPayable> accountPayables = this.accountPayableMapper.findBySupplierAndPeriod(supplierId, accountPeriod);
        
        return CollectionUtils.isNotEmpty(accountPayables) ? accountPayables.get(0) : null;
    }

    public void deleteByPeriodAccount(DateTime currentMonthDateTime) {
        this.accountPayableMapper.deleteByPeriodAccount(currentMonthDateTime);
    }
}