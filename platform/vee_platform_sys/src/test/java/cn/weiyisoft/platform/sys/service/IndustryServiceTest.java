package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryDto;
import cn.weiyisoft.platform.domain.sys.dto.industry.IndustryQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Industry;
import cn.weiyisoft.platform.domain.sys.service.IndustryService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class IndustryServiceTest extends BaseTest {
    @Autowired
    private IndustryService industryService;

    @Test
    public void testFindAll() {
        List<Industry> all = this.industryService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<IndustryDto> all = this.industryService.list(new IndustryQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
