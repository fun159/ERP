package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class StorehouseServiceTest extends BaseTest {
    @Autowired
    private StorehouseService storehouseService;

    @Test
    public void testFindAll() {
        List<Storehouse> all = this.storehouseService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<StorehouseDto> all = this.storehouseService.list(new StorehouseQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
