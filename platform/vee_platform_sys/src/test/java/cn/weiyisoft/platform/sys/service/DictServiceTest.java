package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.Dict;
import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
import cn.weiyisoft.platform.domain.sys.service.DictService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class DictServiceTest extends BaseTest {
    @Autowired
    private DictService dictService;

    @Test
    public void testFindAll() {
        List<Dict> all = this.dictService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testCreate() {
        DictDetail all = this.dictService.create("subject_type", "测试类");
        log.info(">>>>{}", new Gson().toJson(all));
    }
}
