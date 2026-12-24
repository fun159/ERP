package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dao.IndustryMapper;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryDto;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Industry;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2020-02-17
*/
@Slf4j
@Service
@Transactional
public class IndustryService extends AbstractService<Industry> {
    @Autowired
    private IndustryMapper industryMapper;

    @Transactional(readOnly = true)
    public List<IndustryDto> list(IndustryQueryDto industryQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.industryMapper.list(industryQueryDto);
    }

    @Transactional(readOnly = true)
    public List<IndustryDto> list(IndustryQueryDto industryQueryDto) {
        return this.industryMapper.list(industryQueryDto);
    }

}