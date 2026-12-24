package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Sku;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuQueryDto;
import cn.weiyisoft.platform.domain.wms.service.SkuService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class SkuServiceTest extends BaseTest {
    @Autowired
    private SkuService skuService;

    @Test
    public void testFindAll() {
        List<Sku> all = this.skuService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<SkuDto> all = this.skuService.list(new SkuQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
