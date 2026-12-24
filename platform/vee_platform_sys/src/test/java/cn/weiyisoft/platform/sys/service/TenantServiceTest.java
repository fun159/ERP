package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class TenantServiceTest extends BaseTest {
    @Autowired
    private TenantService tenantService;

    @Test
    public void testFindAll() {
        List<Tenant> all = this.tenantService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<TenantDto> all = this.tenantService.list(new TenantQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testTenantInfo() {
        TenantDto tenantDto = this.tenantService.tenantInfo(2L);
        log.info(">>>>{}", new Gson().toJson(tenantDto));
    }

}
