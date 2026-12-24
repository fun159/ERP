package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.entity.ViewPosition;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionQueryDto;
import cn.weiyisoft.platform.domain.cms.service.ViewPositionService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ViewPositionServiceTest extends BaseTest {
    @Autowired
    private ViewPositionService viewPositionService;

    @Test
    public void testFindAll() {
        List<ViewPosition> all = this.viewPositionService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ViewPositionQueryDto viewPositionQueryDto = ViewPositionQueryDto.builder().build();
        List<ViewPositionDto> all = this.viewPositionService.list(viewPositionQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
