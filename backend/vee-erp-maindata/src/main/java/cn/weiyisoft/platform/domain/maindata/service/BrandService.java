package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.BrandMapper;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandDto;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2020-02-18
*/
@Slf4j
@Service
@Transactional
public class BrandService extends AbstractService<Brand> {
    @Autowired
    private BrandMapper brandMapper;

    @Transactional(readOnly = true)
    public List<BrandDto> list(BrandQueryDto brandQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.brandMapper.list(brandQueryDto);
    }

    @Transactional(readOnly = true)
    public List<BrandDto> list(BrandQueryDto brandQueryDto) {
        return this.brandMapper.list(brandQueryDto);
    }

}