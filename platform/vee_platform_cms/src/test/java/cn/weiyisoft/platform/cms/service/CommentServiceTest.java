package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentEditDto;
import cn.weiyisoft.platform.domain.cms.entity.Comment;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentDto;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentQueryDto;
import cn.weiyisoft.platform.domain.cms.service.CommentService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CommentServiceTest extends BaseTest {
    @Autowired
    private CommentService commentService;

    @Test
    public void testFindAll() {
        List<Comment> all = this.commentService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        CommentQueryDto commentQueryDto = CommentQueryDto.builder().build();
        List<CommentDto> all = this.commentService.list(commentQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testCreate() {
        CommentEditDto commentEditDto = CommentEditDto.builder().commentContent("测试").memberId(290L).relateType(1).relateId(1L).build();

        Comment comment = commentEditDto.convertTo();
        comment.setCreateTime(MyDateUtil.currentTimestamp());

        this.commentService.save(comment);
    }

}
