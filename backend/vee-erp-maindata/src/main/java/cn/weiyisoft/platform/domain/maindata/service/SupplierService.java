package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.SupplierMapper;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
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
public class SupplierService extends AbstractService<Supplier> {
    @Autowired
    private SupplierMapper supplierMapper;

    @Transactional(readOnly = true)
    public List<SupplierDto> list(SupplierQueryDto supplierQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.supplierMapper.list(supplierQueryDto);
    }

    @Transactional(readOnly = true)
    public List<SupplierDto> list(SupplierQueryDto supplierQueryDto) {
        return this.supplierMapper.list(supplierQueryDto);
    }

}