package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandDto;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.BrandService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class BrandServiceTest extends BaseTest {
    @Autowired
    private BrandService brandService;

    @Test
    public void testFindAll() {
        List<Brand> all = this.brandService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<BrandDto> all = this.brandService.list(new BrandQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
