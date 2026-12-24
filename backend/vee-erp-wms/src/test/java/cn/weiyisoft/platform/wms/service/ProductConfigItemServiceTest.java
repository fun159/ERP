package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dao.ProductPlanItemMapper;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemDto;
import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemQueryDto;
import cn.weiyisoft.platform.domain.wms.service.ProductConfigItemService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class ProductConfigItemServiceTest extends BaseTest {
    @Autowired
    private ProductConfigItemService productConfigItemService;

    @Autowired
    private ProductPlanItemMapper productPlanItemMapper;

    @Test
    public void testFindAll() {
        List<ProductConfigItem> all = this.productConfigItemService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<ProductConfigItemDto> all = this.productConfigItemService.list(new ProductConfigItemQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testFindListByConfigId() {
        List<ProductConfigItemDto> all = this.productConfigItemService.findListByConfigId(1L);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testFindConfigBySkuSn() {
        List<ProductConfigItemDto> all = this.productConfigItemService.findConfigBySkuSn("KS0000220200409001");
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testInbound() {
        BigDecimal afterInboundQuantity = BigDecimalUtil.add(new BigDecimal("5"), new BigDecimal("0"));

        if (BigDecimalUtil.compareBigDecimal(new BigDecimal("22"), afterInboundQuantity) < 0) {
            // 入库数量不允许大于采购数量
            throw new BusException("入库数量不允许大于计划数量！");
        }

        int updateCount = this.productPlanItemMapper.inbound(59L, afterInboundQuantity, new BigDecimal("0"));
    }

}
