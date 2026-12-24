package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateTime;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
import cn.weiyisoft.platform.domain.wms.dao.AccountPayableDetailMapper;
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
* @date 2020-03-19
*/
@Slf4j
@Service
@Transactional
public class AccountPayableDetailService extends AbstractService<AccountPayableDetail> {
    @Autowired
    private AccountPayableDetailMapper accountPayableDetailMapper;

    @Autowired
    private AccountPayableService accountPayableService;

    @Transactional(readOnly = true)
    public List<AccountPayableDetailDto> list(AccountPayableDetailQueryDto accountPayableDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.accountPayableDetailMapper.list(accountPayableDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AccountPayableDetailDto> list(AccountPayableDetailQueryDto accountPayableDetailQueryDto) {
        return this.accountPayableDetailMapper.list(accountPayableDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public AccountPayableDetailDto accountPayableDetailInfo(Long id) {
        AccountPayableDetail accountPayableDetail = this.findById(id);
        return AccountPayableDetailDto.convertFrom(accountPayableDetail);
    }

    public List<AccountPayableDetail> detailReport(Long supplierId, Timestamp monthTime) {

        return this.accountPayableDetailMapper.detailReport(supplierId, monthTime);
    }

    public void adjust(Long id, BigDecimal adjustAmount) {
        AccountPayableDetail payableDetail = this.findById(id);
        if (Objects.isNull(payableDetail)) {
            return;
        }

        payableDetail.setAdjustAccount(adjustAmount);
        this.update(payableDetail);


        AccountPayable accountPayable
                = this.accountPayableService.findBySupplierAndPeriod(payableDetail.getSupplierId(), payableDetail.getAccountPeriod());

        if (Objects.isNull(accountPayable)) {
            throw new BusException("应付不存在");
        }
        // 统计
        BigDecimal totalAdjust = this.sumAccountPayable(payableDetail.getSupplierId(), payableDetail.getAccountPeriod());

        accountPayable.setAdjustAccount(totalAdjust);

        this.accountPayableService.update(accountPayable);




    }

    private BigDecimal sumAccountPayable(Long supplierId, Timestamp accountPeriod) {

        return this.accountPayableDetailMapper.sumAccountPayable(supplierId, accountPeriod);
    }

    public void deleteByPeriodAccount(DateTime currentMonthDateTime) {

        this.accountPayableDetailMapper.deleteByPeriodAccount(currentMonthDateTime);
    }
}