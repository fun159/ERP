package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountReceivable.AccountReceivableQueryDto;
import cn.weiyisoft.platform.domain.wms.service.AccountReceivableService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class AccountReceivableServiceTest extends BaseTest {
    @Autowired
    private AccountReceivableService accountReceivableService;

    @Test
    public void testFindAll() {
        List<AccountReceivable> all = this.accountReceivableService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AccountReceivableQueryDto accountReceivableQueryDto
                = AccountReceivableQueryDto.builder().customerId(5L).accountPeriod(MyDateUtil.currentTimestamp()).build();
        List<AccountReceivableDto> all = this.accountReceivableService.list(accountReceivableQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
