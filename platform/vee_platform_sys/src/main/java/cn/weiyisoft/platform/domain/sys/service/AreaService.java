package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaDto;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Area;
import cn.weiyisoft.platform.domain.sys.dao.AreaMapper;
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
* @date 2020-05-25
*/
@Slf4j
@Service
@Transactional
public class AreaService extends AbstractService<Area> {
    @Autowired
    private AreaMapper areaMapper;

    @Transactional(readOnly = true)
    public List<AreaDto> list(AreaQueryDto areaQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.areaMapper.list(areaQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AreaDto> list(AreaQueryDto areaQueryDto) {
        return this.areaMapper.list(areaQueryDto);
    }

    @Transactional(readOnly = true)
    public AreaDto areaInfo(Long id) {
        Area area = this.findById(id);
        return AreaDto.convertFrom(area);
    }

}