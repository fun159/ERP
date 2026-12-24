package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfig.ProductConfigQueryDto;
import cn.weiyisoft.platform.domain.wms.service.ProductConfigService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ProductConfigServiceTest extends BaseTest {
    @Autowired
    private ProductConfigService productConfigService;

    @Test
    public void testFindAll() {
        List<ProductConfig> all = this.productConfigService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ProductConfigQueryDto productConfigQueryDto = ProductConfigQueryDto.builder().searchText("fdsf").build();
        List<ProductConfigDto> all = this.productConfigService.list(productConfigQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testProductConfigInfo() {
        ProductConfigDto productConfigDto = this.productConfigService.productConfigInfo(4L);
        log.info(">>>>{}", new Gson().toJson(productConfigDto));
    }

}
