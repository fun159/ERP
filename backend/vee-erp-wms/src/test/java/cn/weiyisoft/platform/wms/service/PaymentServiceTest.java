package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Payment;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentDto;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentQueryDto;
import cn.weiyisoft.platform.domain.wms.service.PaymentService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class PaymentServiceTest extends BaseTest {
    @Autowired
    private PaymentService paymentService;

    @Test
    public void testFindAll() {
        List<Payment> all = this.paymentService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        PaymentQueryDto paymentQueryDto = PaymentQueryDto.builder().build();
        List<PaymentDto> all = this.paymentService.list(paymentQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
