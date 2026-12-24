package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccount.CapitalAccountQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CapitalAccountService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CapitalAccountServiceTest extends BaseTest {
    @Autowired
    private CapitalAccountService capitalAccountService;

    @Test
    public void testFindAll() {
        List<CapitalAccount> all = this.capitalAccountService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<CapitalAccountDto> all = this.capitalAccountService.list(new CapitalAccountQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
