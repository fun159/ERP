package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.SpuAttribute;
import cn.weiyisoft.platform.domain.wms.dao.SpuAttributeMapper;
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
* @date 2020-02-22
*/
@Slf4j
@Service
@Transactional
public class SpuAttributeService extends AbstractService<SpuAttribute> {
    @Autowired
    private SpuAttributeMapper spuAttributeMapper;

    @Transactional(readOnly = true)
    public List<SpuAttributeDto> list(SpuAttributeQueryDto spuAttributeQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.spuAttributeMapper.list(spuAttributeQueryDto);
    }

    @Transactional(readOnly = true)
    public List<SpuAttributeDto> list(SpuAttributeQueryDto spuAttributeQueryDto) {
        return this.spuAttributeMapper.list(spuAttributeQueryDto);
    }

    public List<SpuAttributeDto> findBySpuId(Long spuId) {
        return this.list(SpuAttributeQueryDto.builder().spuId(spuId).build());
    }

    public void deleteBySpuId(Long spuId) {
        this.spuAttributeMapper.deleteBySpuId(spuId);

    }
}