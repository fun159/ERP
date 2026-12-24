package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.OrderRelation;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationDto;
import cn.weiyisoft.platform.domain.wms.dto.orderRelation.OrderRelationQueryDto;
import cn.weiyisoft.platform.domain.wms.service.OrderRelationService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class OrderRelationServiceTest extends BaseTest {
    @Autowired
    private OrderRelationService orderRelationService;

    @Test
    public void testFindAll() {
        List<OrderRelation> all = this.orderRelationService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        OrderRelationQueryDto orderRelationQueryDto = OrderRelationQueryDto.builder().build();
        List<OrderRelationDto> all = this.orderRelationService.list(orderRelationQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
