package cn.weiyisoft.platform.domain.wms.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationDto;
import cn.weiyisoft.platform.domain.wms.dto.allocation.AllocationQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Allocation;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * @author lhs
 * @date 2020-12-05
 */
@Mapper
public interface AllocationMapper extends CommonMapper<Allocation> {

    List<AllocationDto> list(AllocationQueryDto allocationQueryDto);

}