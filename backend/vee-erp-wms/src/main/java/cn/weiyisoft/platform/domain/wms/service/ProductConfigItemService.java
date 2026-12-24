package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
import cn.weiyisoft.platform.domain.wms.dao.ProductConfigItemMapper;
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
* @date 2020-02-26
*/
@Slf4j
@Service
@Transactional
public class ProductConfigItemService extends AbstractService<ProductConfigItem> {
    @Autowired
    private ProductConfigItemMapper productConfigItemMapper;

    @Transactional(readOnly = true)
    public List<ProductConfigItemDto> list(ProductConfigItemQueryDto productConfigItemQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.productConfigItemMapper.list(productConfigItemQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ProductConfigItemDto> list(ProductConfigItemQueryDto productConfigItemQueryDto) {
        return this.productConfigItemMapper.list(productConfigItemQueryDto);
    }

    public void deleteByConfigId(Long configId) {
        this.productConfigItemMapper.deleteByConfigId(configId);
    }

    public List<ProductConfigItemDto> findListByConfigId(Long configId) {
        return this.productConfigItemMapper.findListByConfigId(configId);
    }

    public List<ProductConfigItemDto> findConfigBySkuSn(String skuSn) {

        return this.productConfigItemMapper.findConfigBySkuSn(skuSn);
    }
}