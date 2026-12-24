package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.MinMaxPriceDto;
import cn.weiyisoft.platform.domain.wms.entity.Sku;
import cn.weiyisoft.platform.domain.wms.dao.SkuMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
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
public class SkuService extends AbstractService<Sku> {
    @Autowired
    private SkuMapper skuMapper;

    @Transactional(readOnly = true)
    public List<SkuDto> list(SkuQueryDto skuQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.skuMapper.list(skuQueryDto);
    }

    @Transactional(readOnly = true)
    public List<SkuDto> list(SkuQueryDto skuQueryDto) {
        return this.skuMapper.list(skuQueryDto);
    }

    public List<SkuDto> findBySpuId(Long spuId) {
        return this.list(SkuQueryDto.builder().spuId(spuId).build());
    }

    public void deleteBySpuId(Long spuId) {
        this.skuMapper.deleteBySpuId(spuId);
    }

    public Sku findBySkuSn(String skuSn) {
        return this.findBy("skuSn", skuSn);
    }

    public MinMaxPriceDto findMinMaxPrice(Long spuId) {
        return this.skuMapper.findMinMaxPrice(spuId);
    }


    public List<Sku> findByBarcode(String barcode, Long tenantId) {
        return this.skuMapper.findByBarcode(barcode, tenantId);
    }
}