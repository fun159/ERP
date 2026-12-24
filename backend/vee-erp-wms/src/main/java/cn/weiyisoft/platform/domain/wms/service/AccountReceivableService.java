package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
import cn.weiyisoft.platform.domain.wms.dao.AccountReceivableMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-03-18
*/
@Slf4j
@Service
@Transactional
public class AccountReceivableService extends AbstractService<AccountReceivable> {
    @Autowired
    private AccountReceivableMapper accountReceivableMapper;

    @Transactional(readOnly = true)
    public List<AccountReceivableDto> list(AccountReceivableQueryDto accountReceivableQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.accountReceivableMapper.list(accountReceivableQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AccountReceivableDto> list(AccountReceivableQueryDto accountReceivableQueryDto) {
        return this.accountReceivableMapper.list(accountReceivableQueryDto);
    }

    @Transactional(readOnly = true)
    public AccountReceivableDto accountReceivableInfo(Long id) {
        AccountReceivable accountReceivable = this.findById(id);
        return AccountReceivableDto.convertFrom(accountReceivable);
    }

    public AccountReceivable findByCustomerAndPeriod(Long customerId, Timestamp accountPeriod) {
        List<AccountReceivable> accountReceivables = this.accountReceivableMapper.findByCustomerAndPeriod(customerId, accountPeriod);

        return CollectionUtils.isNotEmpty(accountReceivables) ? accountReceivables.get(0) : null;
    }

    public void deleteByPeriod(DateTime currentMonthDateTime) {
        this.accountReceivableMapper.deleteByPeriod(currentMonthDateTime);
    }
}