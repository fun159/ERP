package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.dto.income.SalesIncomeDto;
import cn.weiyisoft.platform.domain.wms.entity.Income;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeDto;
import cn.weiyisoft.platform.domain.wms.dto.income.IncomeQueryDto;
import cn.weiyisoft.platform.domain.wms.service.IncomeService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class IncomeServiceTest extends BaseTest {
    @Autowired
    private IncomeService incomeService;

    @Test
    public void testFindAll() {
        List<Income> all = this.incomeService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        IncomeQueryDto incomeQueryDto = IncomeQueryDto.builder().build();
        List<IncomeDto> all = this.incomeService.list(incomeQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testMonthReceive() {
        BigDecimal bigDecimal = this.incomeService.monthReceive(4L, MyDateUtil.currentTimestamp());
        log.info(">>>>{}", new Gson().toJson(bigDecimal));
    }

    @Test
    public void testReceiveSalesOrders() {
        List<SalesIncomeDto> salesIncomeDtos = this.incomeService.receiveSalesOrders(4L, MyDateUtil.currentTimestamp());
        log.info(">>>>{}", new Gson().toJson(salesIncomeDtos));
    }

}
