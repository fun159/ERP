package cn.weiyisoft.platform.wms.service;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail.AccountPayableDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.service.AccountPayableDetailService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.util.DataUtils;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.unit.DataUnit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
public class AccountPayableDetailServiceTest extends BaseTest {
    @Autowired
    private AccountPayableDetailService accountPayableDetailService;

    @Test
    public void testFindAll() {
        List<AccountPayableDetail> all = this.accountPayableDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AccountPayableDetailQueryDto accountPayableDetailQueryDto = AccountPayableDetailQueryDto.builder().build();
        List<AccountPayableDetailDto> all = this.accountPayableDetailService.list(accountPayableDetailQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testListAdjust() {
        this.accountPayableDetailService.adjust(7L, new BigDecimal("1.1"));
    }

    @Test
    public void testDetailReport() {
        List<AccountPayableDetail> accountPayableDetails = this.accountPayableDetailService.detailReport(14L, DateUtil.date().toTimestamp());

        log.info(">>>>{}", new Gson().toJson(accountPayableDetails));
    }

}
