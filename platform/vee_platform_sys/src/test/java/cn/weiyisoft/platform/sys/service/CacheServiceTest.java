package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.service.CacheService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

public class CacheServiceTest extends BaseTest {

    @Autowired
    private CacheService cacheService;

    @Test
    public void testCache() {
        Map<String, Object> name = cacheService.get("name");
    }

}
