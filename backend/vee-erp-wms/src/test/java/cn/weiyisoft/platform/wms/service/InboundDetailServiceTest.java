package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.service.InboundDetailService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class InboundDetailServiceTest extends BaseTest {
    @Autowired
    private InboundDetailService inboundDetailService;

    @Test
    public void testFindAll() {
        List<InboundDetail> all = this.inboundDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        InboundDetailQueryDto inboundDetailQueryDto = InboundDetailQueryDto.builder().build();
        List<InboundDetailDto> all = this.inboundDetailService.list(inboundDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
