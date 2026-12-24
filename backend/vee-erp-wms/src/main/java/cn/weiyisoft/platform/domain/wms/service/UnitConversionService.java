package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionDto;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.UnitConversion;
import cn.weiyisoft.platform.domain.wms.dao.UnitConversionMapper;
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
* @date 2021-02-23
*/
@Slf4j
@Service
@Transactional
public class UnitConversionService extends AbstractService<UnitConversion> {
    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Transactional(readOnly = true)
    public List<UnitConversionDto> list(UnitConversionQueryDto unitConversionQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.unitConversionMapper.list(unitConversionQueryDto);
    }

    @Transactional(readOnly = true)
    public List<UnitConversionDto> list(UnitConversionQueryDto unitConversionQueryDto) {
        return this.unitConversionMapper.list(unitConversionQueryDto);
    }

    @Transactional(readOnly = true)
    public UnitConversionDto unitConversionInfo(Long id) {
        UnitConversion unitConversion = this.findById(id);
        return UnitConversionDto.convertFrom(unitConversion);
    }

}