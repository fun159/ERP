package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-18
*/
@Mapper
public interface SupplierMapper extends CommonMapper<Supplier> {

    List<SupplierDto> list(SupplierQueryDto supplierQueryDto);

}