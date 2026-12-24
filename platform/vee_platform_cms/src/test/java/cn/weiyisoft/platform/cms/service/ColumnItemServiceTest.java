package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.ColumnItem;
import cn.weiyisoft.platform.domain.cms.service.ColumnItemService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class ColumnItemServiceTest extends BaseTest {
    @Autowired
    private ColumnItemService columnItemService;

    @Test
    public void testFindAll() {
        List<ColumnItem> all = this.columnItemService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ColumnItemQueryDto columnItemQueryDto = ColumnItemQueryDto.builder().build();
        List<ColumnItemDto> all = this.columnItemService.list(columnItemQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
