package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.UnitConversion;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionDto;
import cn.weiyisoft.platform.domain.wms.dto.unitConversion.UnitConversionQueryDto;
import cn.weiyisoft.platform.domain.wms.service.UnitConversionService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class UnitConversionServiceTest extends BaseTest {
    @Autowired
    private UnitConversionService unitConversionService;

    @Test
    public void testFindAll() {
        List<UnitConversion> all = this.unitConversionService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        UnitConversionQueryDto unitConversionQueryDto = UnitConversionQueryDto.builder().build();
        List<UnitConversionDto> all = this.unitConversionService.list(unitConversionQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
