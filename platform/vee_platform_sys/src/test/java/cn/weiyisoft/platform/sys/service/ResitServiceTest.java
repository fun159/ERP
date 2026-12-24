package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class ResitServiceTest extends BaseTest {

    @Autowired
    private RedisService redisService;
    @Test
    public void testEvict() {
        redisService.evict("permission");

    }

}
