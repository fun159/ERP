package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Company;
import cn.weiyisoft.platform.domain.maindata.dao.CompanyMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2021-01-22
*/
@Slf4j
@Service
@Transactional
public class CompanyService extends AbstractService<Company> {
    @Autowired
    private CompanyMapper companyMapper;

    @Transactional(readOnly = true)
    public List<CompanyDto> list(CompanyQueryDto companyQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.companyMapper.list(companyQueryDto);
    }

    @Transactional(readOnly = true)
    public List<CompanyDto> list(CompanyQueryDto companyQueryDto) {
        return this.companyMapper.list(companyQueryDto);
    }

    @Transactional(readOnly = true)
    public CompanyDto companyInfo(Long id) {
        Company company = this.findById(id);
        return CompanyDto.convertFrom(company);
    }

}