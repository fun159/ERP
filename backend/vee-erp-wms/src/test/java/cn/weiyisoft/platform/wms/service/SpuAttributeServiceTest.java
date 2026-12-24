package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.SpuAttribute;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeQueryDto;
import cn.weiyisoft.platform.domain.wms.service.SpuAttributeService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class SpuAttributeServiceTest extends BaseTest {
    @Autowired
    private SpuAttributeService spuAttributeService;

    @Test
    public void testFindAll() {
        List<SpuAttribute> all = this.spuAttributeService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<SpuAttributeDto> all = this.spuAttributeService.list(new SpuAttributeQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
