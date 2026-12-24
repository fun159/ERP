package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.MenuDto;
import cn.weiyisoft.platform.domain.sys.entity.Menu;
import cn.weiyisoft.platform.domain.sys.service.MenuService;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class MenuServiceTest extends BaseTest {
    @Autowired
    private MenuService menuService;

    @Test
    public void testFindAll() {
        List<Menu> all = this.menuService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }
    @Test
    public void testFindByUserId() {
        List<MenuDto> all = this.menuService.findByUserId(14L);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testFindList() {
        List<MenuDto> tenantId = this.menuService.findList(ImmutableMap.of("tenantId", 2L));
        log.info(">>>>{}", new Gson().toJson(tenantId));
    }

}
