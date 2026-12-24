package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class DeptServiceTest extends BaseTest {
    @Autowired
    private DeptService deptService;

    @Test
    public void testFindAll() {
        List<Dept> all = this.deptService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<DeptDto> all = this.deptService.list(new DeptQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }
    @Test
    public void testFindParentIds() {
        List<Long> parentIds = this.deptService.findParentIds(15L);

        log.info(">>>>{}", new Gson().toJson(parentIds));
    }

}
