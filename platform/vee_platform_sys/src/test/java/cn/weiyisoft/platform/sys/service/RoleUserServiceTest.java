package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.RoleUser;
import cn.weiyisoft.platform.domain.sys.service.RoleUserService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class RoleUserServiceTest extends BaseTest {
    @Autowired
    private RoleUserService roleUserService;

    @Test
    public void testFindAll() {
        List<RoleUser> all = this.roleUserService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testFindUsersByPermission() {
        List<Long> users = this.roleUserService.findUsersByPermission("SALESORDER_AUDIT", 2L);
        log.info(">>>>{}", new Gson().toJson(users));
    }

}
