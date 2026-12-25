package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.dto.productPlan.ProductPlanInboundDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanItem.ProductPlanItemQueryDto;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanItemService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ProductPlanItemServiceTest extends BaseTest {
    @Autowired
    private ProductPlanItemService productPlanItemService;

    @Test
    public void testFindAll() {
        List<ProductPlanItem> all = this.productPlanItemService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ProductPlanItemQueryDto productPlanItemQueryDto = ProductPlanItemQueryDto.builder().build();
        List<ProductPlanItemDto> all = this.productPlanItemService.list(productPlanItemQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testWaitForInboundList() {
        List<ProductPlanInboundDetailDto> productPlanInboundDetailDtos = this.productPlanItemService.waitForInboundList(36L, 5L, null);
        log.info(">>>>{}", new Gson().toJson(productPlanInboundDetailDtos));
    }

    @Test
    public void testAllInbound() {
        boolean b = this.productPlanItemService.allInbound(36L);
        log.info(">>>>{}", new Gson().toJson(b));
    }

}
