package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.CapitalAccountLogMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Service
@Transactional
public class CapitalAccountLogService extends AbstractService<CapitalAccountLog> {
    @Autowired
    private CapitalAccountLogMapper capitalAccountLogMapper;

    @Transactional(readOnly = true)
    public List<CapitalAccountLogDto> list(CapitalAccountLogQueryDto capitalAccountLogQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.capitalAccountLogMapper.list(capitalAccountLogQueryDto);
    }

    @Transactional(readOnly = true)
    public List<CapitalAccountLogDto> list(CapitalAccountLogQueryDto capitalAccountLogQueryDto) {
        return this.capitalAccountLogMapper.list(capitalAccountLogQueryDto);
    }

}