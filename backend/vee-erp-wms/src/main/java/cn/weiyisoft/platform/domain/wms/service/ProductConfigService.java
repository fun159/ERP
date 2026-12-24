package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigEditDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemEditDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import cn.weiyisoft.platform.domain.wms.dao.ProductConfigMapper;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-26
*/
@Slf4j
@Service
@Transactional
public class ProductConfigService extends AbstractService<ProductConfig> {
    @Autowired
    private ProductConfigMapper productConfigMapper;

    @Autowired
    private SpuService spuService;

    @Autowired
    private ProductConfigItemService productConfigItemService;

    @Transactional(readOnly = true)
    public List<ProductConfigDto> list(ProductConfigQueryDto productConfigQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.productConfigMapper.list(productConfigQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ProductConfigDto> list(ProductConfigQueryDto productConfigQueryDto) {
        return this.productConfigMapper.list(productConfigQueryDto);
    }

    public void create(ProductConfig productConfig, ProductConfigEditDto productConfigEditDto) {
        ProductConfig skuSn = this.findBy("skuSn", productConfig.getSkuSn());
        if (Objects.nonNull(skuSn)){
            throw new BusException("此配方货号重复");
        }
        int result = this.save(productConfig);
        batchSaveItems(productConfig, productConfigEditDto, false);

    }

    private void batchSaveItems(ProductConfig productConfig, ProductConfigEditDto productConfigEditDto, boolean isModify) {
        // 保存配置明细
        List<ProductConfigItemEditDto> productConfigItemEditDtoList = productConfigEditDto.getProductConfigItemEditDtoList();
        if (isModify) {
            // 先删除
            this.productConfigItemService.deleteByConfigId(productConfig.getId());

        }
        List<ProductConfigItem> productConfigItems = productConfigItemEditDtoList.stream().map(item -> {
            ProductConfigItem productConfigItem = item.convertTo();
            productConfigItem.setConfigId(productConfig.getId());
            productConfigItem.setTenantId(productConfig.getTenantId());
            return productConfigItem;
        }).collect(Collectors.toList());

        if (CollectionUtils.isNotEmpty(productConfigItems)) {
            this.productConfigItemService.save(productConfigItems);
        }
    }

    public void modify(ProductConfig productConfig, ProductConfigEditDto productConfigEditDto) {
        this.update(productConfig);
        this.batchSaveItems(productConfig, productConfigEditDto, true);

    }

    public ProductConfigDto productConfigInfo(Long id) {
        ProductConfig productConfig = this.findById(id);

        if (Objects.isNull(productConfig)) {
            throw new BusException("配方不存在");
        }
        ProductConfigDto productConfigDto = ProductConfigDto.convertFrom(productConfig);

        productConfigDto.setGoodsName(this.spuService.findById(productConfig.getSpuId()).getName());

        productConfigDto.setProductConfigItemDtos(this.productConfigItemService.list(ProductConfigItemQueryDto.builder().configId(productConfig.getId()).build()));
        return productConfigDto;
    }



}
