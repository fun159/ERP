package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyDto;
import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.CommentReply;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-05-21
*/
@Mapper
public interface CommentReplyMapper extends CommonMapper<CommentReply> {

    List<CommentReplyDto> list(CommentReplyQueryDto commentReplyQueryDto);

}