package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
import cn.weiyisoft.platform.domain.sys.service.DictDetailService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class DictDetailServiceTest extends BaseTest {
    @Autowired
    private DictDetailService dictDetailService;

    @Test
    public void testFindAll() {
        List<DictDetail> all = this.dictDetailService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }
    @Test
    public void testFindMaxValueByDictId() {
        DictDetail all = this.dictDetailService.findMaxValueByDictId(16L);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
