package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountLogService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CapitalAccountLogServiceTest extends BaseTest {
    @Autowired
    private CapitalAccountLogService capitalAccountLogService;

    @Test
    public void testFindAll() {
        List<CapitalAccountLog> all = this.capitalAccountLogService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<CapitalAccountLogDto> all = this.capitalAccountLogService.list(new CapitalAccountLogQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
