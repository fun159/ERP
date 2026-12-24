package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class RedisServiceTest extends BaseTest {
    @Autowired
    private RedisService redisService;

    @Test
    public void testGenOrderNo() {
        String code = this.redisService.genOrderNo(1L, RedisService.OrderType.SKU_SN);

        log.info(">>>>{}", code);
    }
}
