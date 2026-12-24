package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.OutboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.service.OutboundDetailService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class OutboundDetailServiceTest extends BaseTest {
    @Autowired
    private OutboundDetailService outboundDetailService;

    @Test
    public void testFindAll() {
        List<OutboundDetail> all = this.outboundDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        OutboundDetailQueryDto outboundDetailQueryDto = OutboundDetailQueryDto.builder().build();
        List<OutboundDetailDto> all = this.outboundDetailService.list(outboundDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
