package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentDto;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyDto;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.Comment;
import cn.weiyisoft.platform.domain.cms.dao.CommentMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-05-21
*/
@Slf4j
@Service
@Transactional
public class CommentService extends AbstractService<Comment> {
    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private CommentReplyService commentReplyService;

    @Transactional(readOnly = true)
    public List<CommentDto> list(CommentQueryDto commentQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        List<CommentDto> commentDtos = this.commentMapper.list(commentQueryDto);

        commentDtos.forEach(item->{
            CommentReplyQueryDto commentReplyQueryDto = CommentReplyQueryDto.builder().commentId(item.getId()).build();
            List<CommentReplyDto> commentReplyDtos = this.commentReplyService.list(commentReplyQueryDto, PageParameter.defaultPage());

            item.setCommentReplyDtoList(commentReplyDtos);
        });
        return commentDtos;
    }

    @Transactional(readOnly = true)
    public List<CommentDto> list(CommentQueryDto commentQueryDto) {
        return this.commentMapper.list(commentQueryDto);
    }

    @Transactional(readOnly = true)
    public CommentDto commentInfo(Long id) {
        Comment comment = this.findById(id);
        return CommentDto.convertFrom(comment);
    }

}