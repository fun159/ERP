package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivableDetail;
import cn.weiyisoft.platform.domain.wms.dao.AccountReceivableDetailMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-18
*/
@Slf4j
@Service
@Transactional
public class AccountReceivableDetailService extends AbstractService<AccountReceivableDetail> {
    @Autowired
    private AccountReceivableDetailMapper accountReceivableDetailMapper;

    @Autowired
    private AccountReceivableService accountReceivableService;

    @Transactional(readOnly = true)
    public List<AccountReceivableDetailDto> list(AccountReceivableDetailQueryDto accountReceivableDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.accountReceivableDetailMapper.list(accountReceivableDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AccountReceivableDetailDto> list(AccountReceivableDetailQueryDto accountReceivableDetailQueryDto) {
        return this.accountReceivableDetailMapper.list(accountReceivableDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public AccountReceivableDetailDto accountReceivableDetailInfo(Long id) {
        AccountReceivableDetail accountReceivableDetail = this.findById(id);
        return AccountReceivableDetailDto.convertFrom(accountReceivableDetail);
    }

    public void adjust(Long id, BigDecimal adjustAmount) {
        AccountReceivableDetail receivableDetail = this.findById(id);
        if (Objects.isNull(receivableDetail)) {
            return;
        }

        receivableDetail.setAdjustAccount(adjustAmount);
        this.update(receivableDetail);


        AccountReceivable accountReceivable
                = this.accountReceivableService.findByCustomerAndPeriod(receivableDetail.getCustomerId(), receivableDetail.getAccountPeriod());

        if (Objects.isNull(accountReceivable)) {
            throw new BusException("应收不存在");
        }
        // 统计

        BigDecimal totalAdjust = this.sumAccountPayable(receivableDetail.getCustomerId(), receivableDetail.getAccountPeriod());

        accountReceivable.setAdjustAccount(totalAdjust);

        BigDecimal total = accountReceivable.getOpenBalance().add(accountReceivable.getSalesAmount()).add(totalAdjust);

        accountReceivable.setCloseBalance(total.subtract(accountReceivable.getCurrentReceive()));

        this.accountReceivableService.update(accountReceivable);

    }

    private BigDecimal sumAccountPayable(Long customerId, Timestamp accountPeriod) {

        return this.accountReceivableDetailMapper.sumAccountPayable(customerId, accountPeriod);
    }

    public void deleteByPeriod(DateTime currentMonthDateTime) {

        this.accountReceivableDetailMapper.deleteByPeriod(currentMonthDateTime);
    }
}