package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Inbound;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundDto;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundQueryDto;
import cn.weiyisoft.platform.domain.wms.service.InboundService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class InboundServiceTest extends BaseTest {
    @Autowired
    private InboundService inboundService;

    @Test
    public void testFindAll() {
        List<Inbound> all = this.inboundService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        InboundQueryDto inboundQueryDto = InboundQueryDto.builder().build();
        List<InboundDto> all = this.inboundService.list(inboundQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
