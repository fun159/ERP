package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableDto;
import cn.weiyisoft.platform.domain.wms.dto.accountPayable.AccountPayableQueryDto;
import cn.weiyisoft.platform.domain.wms.service.AccountPayableService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class AccountPayableServiceTest extends BaseTest {
    @Autowired
    private AccountPayableService accountPayableService;

    @Test
    public void testFindAll() {
        List<AccountPayable> all = this.accountPayableService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AccountPayableQueryDto accountPayableQueryDto = AccountPayableQueryDto.builder().build();
        List<AccountPayableDto> all = this.accountPayableService.list(accountPayableQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
