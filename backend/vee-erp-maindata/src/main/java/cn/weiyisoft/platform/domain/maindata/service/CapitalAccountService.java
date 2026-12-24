package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.CapitalAccountMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountQueryDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountSummaryDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Service
@Transactional
public class CapitalAccountService extends AbstractService<CapitalAccount> {
    @Autowired
    private CapitalAccountMapper capitalAccountMapper;

    @Transactional(readOnly = true)
    public List<CapitalAccountDto> list(CapitalAccountQueryDto capitalAccountQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.capitalAccountMapper.list(capitalAccountQueryDto);
    }

    @Transactional(readOnly = true)
    public List<CapitalAccountDto> list(CapitalAccountQueryDto capitalAccountQueryDto) {
        return this.capitalAccountMapper.list(capitalAccountQueryDto);
    }


    public int change(Long id, BigDecimal newBalance, BigDecimal oldBalance) {
        return this.capitalAccountMapper.change(id, newBalance, oldBalance);
    }

    @Transactional(readOnly = true)
    public CapitalAccountSummaryDto summary(Long tenantId) {
        CapitalAccountSummaryDto capitalAccountSummaryDto = new CapitalAccountSummaryDto();
        List<CapitalAccountDto> capitalAccountDtos = this.capitalAccountMapper.findByTenantId(tenantId);

        capitalAccountSummaryDto.setCapitalAccountDtoList(capitalAccountDtos);

        BigDecimal sum = this.capitalAccountMapper.sumAmount(tenantId);
        capitalAccountSummaryDto.setTotalAmount(sum);

        return capitalAccountSummaryDto;

    }
}