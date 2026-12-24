package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class RoleServiceTest extends BaseTest {
    @Autowired
    private RoleService roleService;


    @Test
    public void testFindAll() {
        List<Role> all = this.roleService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }
    @Test
    public void testSelectByExample() {
        Role role = new Role();
        role.setName("");
        List<Role> all = this.roleService.findByExample(role);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testSearchRoleList() {
        List<RoleDto> roleDtos = this.roleService.searchRoleList(null, 1l);

        log.info(">>>>{}", new Gson().toJson(roleDtos));
    }


    @Test
    public void testIsBoss() {
        boolean boss = this.roleService.isBoss(154l);

        log.info(">>>>{}", new Gson().toJson(boss));
    }



}
