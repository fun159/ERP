package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import cn.weiyisoft.platform.domain.sys.dao.AttachmentMapper;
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
* @date 2020-05-22
*/
@Slf4j
@Service
@Transactional
public class AttachmentService extends AbstractService<Attachment> {
    @Autowired
    private AttachmentMapper attachmentMapper;

    @Transactional(readOnly = true)
    public List<AttachmentDto> list(AttachmentQueryDto attachmentQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.attachmentMapper.list(attachmentQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AttachmentDto> list(AttachmentQueryDto attachmentQueryDto) {
        return this.attachmentMapper.list(attachmentQueryDto);
    }

    @Transactional(readOnly = true)
    public AttachmentDto attachmentInfo(Long id) {
        Attachment attachment = this.findById(id);
        return AttachmentDto.convertFrom(attachment);
    }

    public void deleteByRelateIdAndType(Long relateId, int relateType) {
        this.attachmentMapper.deleteByRelateIdAndType(relateId, relateType);
    }

    public List<AttachmentDto> findByRelateIdAndType(Long relateId, int relateType) {

        return this.attachmentMapper.findByRelateIdAndType(relateId, relateType);
    }
}