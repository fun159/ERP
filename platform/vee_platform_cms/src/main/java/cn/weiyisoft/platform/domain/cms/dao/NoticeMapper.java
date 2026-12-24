package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeDto;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.Notice;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-05
*/
@Mapper
public interface NoticeMapper extends CommonMapper<Notice> {

    List<NoticeDto> list(NoticeQueryDto noticeQueryDto);

}