package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class UserServiceTest extends BaseTest {
    @Autowired
    private UserService userService;

    @Test
    public void testFindAll() {
        List<User> all = this.userService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testDeleteUserById() {
        this.userService.deleteUserById(153L);
    }

}
