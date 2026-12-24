package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import cn.weiyisoft.platform.domain.sys.service.TenantMenuService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class TenantMenuServiceTest extends BaseTest {
    @Autowired
    private TenantMenuService tenantMenuService;

    @Test
    public void testFindAll() {
        List<TenantMenu> all = this.tenantMenuService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        TenantMenuQueryDto tenantMenuQueryDto = TenantMenuQueryDto.builder().build();
        List<TenantMenuDto> all = this.tenantMenuService.list(tenantMenuQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
