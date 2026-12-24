package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentQueryDto;
import cn.weiyisoft.platform.domain.sys.service.AttachmentService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class AttachmentServiceTest extends BaseTest {
    @Autowired
    private AttachmentService attachmentService;

    @Test
    public void testFindAll() {
        List<Attachment> all = this.attachmentService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        AttachmentQueryDto attachmentQueryDto = AttachmentQueryDto.builder().build();
        List<AttachmentDto> all = this.attachmentService.list(attachmentQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
