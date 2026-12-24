package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Outbound;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundQueryDto;
import cn.weiyisoft.platform.domain.wms.service.OutboundService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class OutboundServiceTest extends BaseTest {
    @Autowired
    private OutboundService outboundService;

    @Test
    public void testFindAll() {
        List<Outbound> all = this.outboundService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        OutboundQueryDto outboundQueryDto = OutboundQueryDto.builder().build();
        List<OutboundDto> all = this.outboundService.list(outboundQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
