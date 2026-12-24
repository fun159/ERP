package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cms.dao.ColumnItemMapper;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.ColumnItem;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-07
*/
@Slf4j
@Service
@Transactional
public class ColumnItemService extends AbstractService<ColumnItem> {
    @Autowired
    private ColumnItemMapper columnItemMapper;


    @Transactional(readOnly = true)
    public List<ColumnItemDto> list(ColumnItemQueryDto columnItemQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.columnItemMapper.list(columnItemQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ColumnItemDto> list(ColumnItemQueryDto columnItemQueryDto) {
        return this.columnItemMapper.list(columnItemQueryDto);
    }

    @Transactional(readOnly = true)
    public ColumnItemDto columnItemInfo(Long id) {
        ColumnItem columnItem = this.findById(id);
        return ColumnItemDto.convertFrom(columnItem);
    }

    
}