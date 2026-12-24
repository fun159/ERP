package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.dto.report.StockReportDto;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileQueryDto;
import cn.weiyisoft.platform.domain.wms.service.StockpileService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class StockpileServiceTest extends BaseTest {
    @Autowired
    private StockpileService stockpileService;

    @Test
    public void testFindAll() {
        List<Stockpile> all = this.stockpileService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        StockpileQueryDto stockpileQueryDto = StockpileQueryDto.builder().searchText("fdsa").build();
        List<StockpileDto> all = this.stockpileService.list(stockpileQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testStockReport() {
        StockReportDto stockReportDto = this.stockpileService.stockReport(2L);
        log.info(">>>>{}", new Gson().toJson(stockReportDto));
    }

}
