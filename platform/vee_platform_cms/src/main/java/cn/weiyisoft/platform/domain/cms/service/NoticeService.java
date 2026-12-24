package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeDto;
import cn.weiyisoft.platform.domain.cms.dto.notice.NoticeQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.Notice;
import cn.weiyisoft.platform.domain.cms.dao.NoticeMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-03-05
*/
@Slf4j
@Service
@Transactional
public class NoticeService extends AbstractService<Notice> {
    @Autowired
    private NoticeMapper noticeMapper;

    @Transactional(readOnly = true)
    public List<NoticeDto> list(NoticeQueryDto noticeQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.noticeMapper.list(noticeQueryDto);
    }

    @Transactional(readOnly = true)
    public List<NoticeDto> list(NoticeQueryDto noticeQueryDto) {
        return this.noticeMapper.list(noticeQueryDto);
    }

    @Transactional(readOnly = true)
    public NoticeDto noticeInfo(Long id) {
        Notice notice = this.findById(id);
        return NoticeDto.convertFrom(notice);
    }

}