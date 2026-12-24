package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.service.TimerJobService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class TimerJobServiceTest extends BaseTest {

    @Autowired
    private TimerJobService timerJobService;

    @Test
    public void testAccountReceivableReport() {

        this.timerJobService.accountReceivableReport("test");

    }


    @Test
    public void testAccountPayableReport() {

        this.timerJobService.accountPayableReport("test");

    }
}
