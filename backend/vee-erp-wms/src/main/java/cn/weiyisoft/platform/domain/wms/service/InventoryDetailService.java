package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import cn.weiyisoft.platform.domain.wms.dao.InventoryDetailMapper;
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
* @date 2020-07-21
*/
@Slf4j
@Service
@Transactional
public class InventoryDetailService extends AbstractService<InventoryDetail> {
    @Autowired
    private InventoryDetailMapper inventoryDetailMapper;

    @Transactional(readOnly = true)
    public List<InventoryDetailDto> list(InventoryDetailQueryDto inventoryDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.inventoryDetailMapper.list(inventoryDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<InventoryDetailDto> list(InventoryDetailQueryDto inventoryDetailQueryDto) {
        return this.inventoryDetailMapper.list(inventoryDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public InventoryDetailDto inventoryDetailInfo(Long id) {
        InventoryDetail inventoryDetail = this.findById(id);
        return InventoryDetailDto.convertFrom(inventoryDetail);
    }

    public List<InventoryDetailDto> findByInventorySn(String inventorySn) {
        return this.inventoryDetailMapper.findByInventorySn(inventorySn);
    }

}