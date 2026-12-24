package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.StorehouseMapper;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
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
public class StorehouseService extends AbstractService<Storehouse> {
    @Autowired
    private StorehouseMapper storehouseMapper;

    @Transactional(readOnly = true)
    public List<StorehouseDto> list(StorehouseQueryDto storehouseQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.storehouseMapper.list(storehouseQueryDto);
    }

    @Transactional(readOnly = true)
    public List<StorehouseDto> list(StorehouseQueryDto storehouseQueryDto) {
        return this.storehouseMapper.list(storehouseQueryDto);
    }

}