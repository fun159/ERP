package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivableDetail;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail.AccountReceivableDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.service.AccountReceivableDetailService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class AccountReceivableDetailServiceTest extends BaseTest {
    @Autowired
    private AccountReceivableDetailService accountReceivableDetailService;

    @Test
    public void testFindAll() {
        List<AccountReceivableDetail> all = this.accountReceivableDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AccountReceivableDetailQueryDto accountReceivableDetailQueryDto
                = AccountReceivableDetailQueryDto.builder().customerId(5L).accountPeriod(MyDateUtil.currentTimestamp()).build();
        List<AccountReceivableDetailDto> all = this.accountReceivableDetailService.list(accountReceivableDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }




    @Test
    public void testAdjust() {
        this.accountReceivableDetailService.adjust(1L, new BigDecimal("2.2"));
    }


}
