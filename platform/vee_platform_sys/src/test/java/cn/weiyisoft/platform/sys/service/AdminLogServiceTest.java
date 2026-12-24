package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.AdminLog;
import cn.weiyisoft.platform.domain.sys.service.AdminLogService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class AdminLogServiceTest extends BaseTest {
    @Autowired
    private AdminLogService adminLogService;

    @Test
    public void testFindAll() {
        List<AdminLog> all = this.adminLogService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
