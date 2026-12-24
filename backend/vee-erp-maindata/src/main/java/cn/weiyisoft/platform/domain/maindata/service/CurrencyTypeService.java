package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.CurrencyTypeMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.dto.currencyType.CurrencyTypeDto;
import cn.weiyisoft.platform.domain.maindata.entity.CurrencyType;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@Transactional
public class CurrencyTypeService extends AbstractService<CurrencyType> {

    @Autowired
    private CurrencyTypeMapper currencyTypeMapper;

    @Transactional(readOnly = true)
    public List<CurrencyTypeDto> list(CurrencyTypeDto currencyTypeDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.currencyTypeMapper.list(currencyTypeDto);
    }

    @Transactional
    public int editByDeleteIds(List<Long> ids) {
        return this.currencyTypeMapper.editByDeleteIds(ids);
    }

    public CurrencyTypeDto getCurrencyTypeByName(String name) {
        return this.currencyTypeMapper.getCurrencyTypeByName(name);
    }

    public int updateIsDefault() {
        return this.currencyTypeMapper.updateIsDefault();
    }
}
