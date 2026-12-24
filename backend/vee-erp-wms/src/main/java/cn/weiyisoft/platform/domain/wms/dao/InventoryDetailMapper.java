package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-07-21
*/
@Mapper
public interface InventoryDetailMapper extends CommonMapper<InventoryDetail> {

    List<InventoryDetailDto> list(InventoryDetailQueryDto inventoryDetailQueryDto);

    @Select("select d.*, p.img_url  from wms_inventory_detail d left join wms_spu p on d.spu_id = p.id where d.inventory_sn = #{inventorySn}")
    List<InventoryDetailDto> findByInventorySn(@Param("inventorySn") String inventorySn);
}