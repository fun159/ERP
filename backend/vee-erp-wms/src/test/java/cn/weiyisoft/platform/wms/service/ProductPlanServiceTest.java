package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlan;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanQueryDto;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ProductPlanServiceTest extends BaseTest {
    @Autowired
    private ProductPlanService productPlanService;

    @Test
    public void testFindAll() {
        List<ProductPlan> all = this.productPlanService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ProductPlanQueryDto productPlanQueryDto = ProductPlanQueryDto.builder().build();
        List<ProductPlanDto> all = this.productPlanService.list(productPlanQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testProductPlanDto() {
        ProductPlanDto productPlanDto = this.productPlanService.productPlanInfo(16L);
        log.info(">>>>{}", new Gson().toJson(productPlanDto));
    }

}
