package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialQueryDto;
import cn.weiyisoft.platform.domain.wms.service.ProductPlanMaterialService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ProductPlanMaterialServiceTest extends BaseTest {
    @Autowired
    private ProductPlanMaterialService productPlanMaterialService;

    @Test
    public void testFindAll() {
        List<ProductPlanMaterial> all = this.productPlanMaterialService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ProductPlanMaterialQueryDto productPlanMaterialQueryDto = ProductPlanMaterialQueryDto.builder().build();
        List<ProductPlanMaterialDto> all = this.productPlanMaterialService.list(productPlanMaterialQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
