package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.service.InventoryDetailService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class InventoryDetailServiceTest extends BaseTest {
    @Autowired
    private InventoryDetailService inventoryDetailService;

    @Test
    public void testFindAll() {
        List<InventoryDetail> all = this.inventoryDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        InventoryDetailQueryDto inventoryDetailQueryDto = InventoryDetailQueryDto.builder().build();
        List<InventoryDetailDto> all = this.inventoryDetailService.list(inventoryDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
