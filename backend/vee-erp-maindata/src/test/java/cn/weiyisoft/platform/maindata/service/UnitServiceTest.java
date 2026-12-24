package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.UnitService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class UnitServiceTest extends BaseTest {
    @Autowired
    private UnitService unitService;

    @Test
    public void testFindAll() {
        List<Unit> all = this.unitService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<UnitDto> all = this.unitService.list(new UnitQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
