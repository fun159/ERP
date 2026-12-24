package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyDto;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.CommentReply;
import cn.weiyisoft.platform.domain.cms.dao.CommentReplyMapper;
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
public class CommentReplyService extends AbstractService<CommentReply> {
    @Autowired
    private CommentReplyMapper commentReplyMapper;

    @Transactional(readOnly = true)
    public List<CommentReplyDto> list(CommentReplyQueryDto commentReplyQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));

        List<CommentReplyDto> commentReplyDtos = this.commentReplyMapper.list(commentReplyQueryDto);

        Map<Long, String> replyNickMap = commentReplyDtos.stream().collect(Collectors.toMap((CommentReplyDto::getId), CommentReplyDto::getNickName));
        commentReplyDtos.stream()
                .filter(reply-> Objects.nonNull(reply.getParentReplyId()))
                .forEach(reply -> reply.setParentNickName(replyNickMap.get(reply.getParentReplyId())));
        return commentReplyDtos;
    }

    @Transactional(readOnly = true)
    public List<CommentReplyDto> list(CommentReplyQueryDto commentReplyQueryDto) {
        return this.commentReplyMapper.list(commentReplyQueryDto);
    }

    @Transactional(readOnly = true)
    public CommentReplyDto commentReplyInfo(Long id) {
        CommentReply commentReply = this.findById(id);
        return CommentReplyDto.convertFrom(commentReply);
    }

}