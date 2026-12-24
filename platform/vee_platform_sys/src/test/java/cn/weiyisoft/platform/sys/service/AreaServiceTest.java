package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.TreeUtil;
import cn.weiyisoft.platform.domain.sys.entity.Area;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaDto;
import cn.weiyisoft.platform.domain.sys.dto.area.AreaQueryDto;
import cn.weiyisoft.platform.domain.sys.service.AreaService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class AreaServiceTest extends BaseTest {
    @Autowired
    private AreaService areaService;

    @Test
    public void testFindAll() {
        List<Area> all = this.areaService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AreaQueryDto areaQueryDto = AreaQueryDto.builder().build();
        List<AreaDto> all = this.areaService.list(areaQueryDto);

        List<AreaDto> areaDtos = TreeUtil.buildTree(all);
        log.info(">>>>{}", new Gson().toJson(areaDtos));
    }

}
