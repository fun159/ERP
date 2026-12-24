package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentDto;
import cn.weiyisoft.platform.domain.cms.dto.comment.CommentQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.Comment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-05-21
*/
@Mapper
public interface CommentMapper extends CommonMapper<Comment> {

    List<CommentDto> list(CommentQueryDto commentQueryDto);

}