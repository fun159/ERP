package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.StockpileLog;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogQueryDto;
import cn.weiyisoft.platform.domain.wms.service.StockpileLogService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class StockpileLogServiceTest extends BaseTest {
    @Autowired
    private StockpileLogService stockpileLogService;

    @Test
    public void testFindAll() {
        List<StockpileLog> all = this.stockpileLogService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<StockpileLogDto> all = this.stockpileLogService.list(new StockpileLogQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
