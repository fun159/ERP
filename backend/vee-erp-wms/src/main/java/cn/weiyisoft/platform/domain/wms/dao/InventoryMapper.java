package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.inventory.InventoryDto;
import cn.weiyisoft.platform.domain.wms.dto.inventory.InventoryQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.inventory.InventoryReportDto;
import  cn.weiyisoft.platform.domain.wms.entity.Inventory;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import javax.websocket.server.PathParam;
import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-07-21
*/
@Mapper
public interface InventoryMapper extends CommonMapper<Inventory> {

    List<InventoryDto> list(InventoryQueryDto inventoryQueryDto);


    List<InventoryReportDto> inventoryReport(@PathParam("status") Integer status,@PathParam("tenantId") Long tenantId);


    List<Inventory> dailyInventory(@Param("status") Integer status, @Param("inventoryDate") String inventoryDate, @Param("tenantId") Long tenantId);

}