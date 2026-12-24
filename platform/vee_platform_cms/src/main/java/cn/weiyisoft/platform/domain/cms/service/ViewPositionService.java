package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.ViewPosition;
import cn.weiyisoft.platform.domain.cms.dao.ViewPositionMapper;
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
* @date 2020-03-07
*/
@Slf4j
@Service
@Transactional
public class ViewPositionService extends AbstractService<ViewPosition> {
    @Autowired
    private ViewPositionMapper viewPositionMapper;

    @Transactional(readOnly = true)
    public List<ViewPositionDto> list(ViewPositionQueryDto viewPositionQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.viewPositionMapper.list(viewPositionQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ViewPositionDto> list(ViewPositionQueryDto viewPositionQueryDto) {
        return this.viewPositionMapper.list(viewPositionQueryDto);
    }

    @Transactional(readOnly = true)
    public ViewPositionDto viewPositionInfo(Long id) {
        ViewPosition viewPosition = this.findById(id);
        return ViewPositionDto.convertFrom(viewPosition);
    }

}