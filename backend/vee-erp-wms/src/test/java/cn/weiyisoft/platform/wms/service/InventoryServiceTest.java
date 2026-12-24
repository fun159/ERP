package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Inventory;
import cn.weiyisoft.platform.domain.wms.dto.inventory.InventoryDto;
import cn.weiyisoft.platform.domain.wms.dto.inventory.InventoryQueryDto;
import cn.weiyisoft.platform.domain.wms.service.InventoryService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class InventoryServiceTest extends BaseTest {
    @Autowired
    private InventoryService inventoryService;

    @Test
    public void testFindAll() {
        List<Inventory> all = this.inventoryService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        InventoryQueryDto inventoryQueryDto = InventoryQueryDto.builder().build();
        List<InventoryDto> all = this.inventoryService.list(inventoryQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
