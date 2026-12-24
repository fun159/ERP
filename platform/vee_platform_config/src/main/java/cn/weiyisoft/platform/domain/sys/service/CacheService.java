package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.config.cache.CacheExpire;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class CacheService {
    @Cacheable(value = "redis.service", unless = "#result == null or #result.empty")
    @CacheExpire(expire = 300)
    public Map<String, Object> get(String name) {
        log.error(">>>>>>>CacheService");
        Map<String, Object> map = new HashMap<>();
        map.put("id", 123);
        map.put("name", name);
        return map;
    }

    @Cacheable(key="{#root.methodName, #name}", value = "rrr")
//    @CacheExpire(expire = 60)
    public Map<String, Object> get2(String name) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", 123);
        map.put("name", name);
        return map;
    }
}
