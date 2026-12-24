package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.entity.CommentReply;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyDto;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyQueryDto;
import cn.weiyisoft.platform.domain.cms.service.CommentReplyService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CommentReplyServiceTest extends BaseTest {
    @Autowired
    private CommentReplyService commentReplyService;

    @Test
    public void testFindAll() {
        List<CommentReply> all = this.commentReplyService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        CommentReplyQueryDto commentReplyQueryDto = CommentReplyQueryDto.builder().build();
        List<CommentReplyDto> all = this.commentReplyService.list(commentReplyQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
