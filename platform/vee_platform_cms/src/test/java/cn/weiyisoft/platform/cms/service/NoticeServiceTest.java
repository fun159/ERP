package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.entity.Notice;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeDto;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeQueryDto;
import cn.weiyisoft.platform.domain.cms.service.NoticeService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class NoticeServiceTest extends BaseTest {
    @Autowired
    private NoticeService noticeService;

    @Test
    public void testFindAll() {
        List<Notice> all = this.noticeService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        NoticeQueryDto noticeQueryDto = NoticeQueryDto.builder().build();
        List<NoticeDto> all = this.noticeService.list(noticeQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
