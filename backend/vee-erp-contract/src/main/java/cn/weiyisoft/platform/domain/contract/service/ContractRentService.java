package cn.weiyisoft.platform.domain.contract.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentDto;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentQueryDto;
import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import cn.weiyisoft.platform.domain.contract.dao.ContractRentMapper;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentEditDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentRelateType;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import cn.weiyisoft.platform.domain.sys.service.AttachmentService;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.constraints.CodePointLength;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-05-22
*/
@Slf4j
@Service
@Transactional
public class ContractRentService extends AbstractService<ContractRent> {
    @Autowired
    private ContractRentMapper contractRentMapper;

    @Autowired
    private AttachmentService attachmentService;

    @Transactional(readOnly = true)
    public List<ContractRentDto> list(ContractRentQueryDto contractRentQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.contractRentMapper.list(contractRentQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ContractRentDto> list(ContractRentQueryDto contractRentQueryDto) {
        return this.contractRentMapper.list(contractRentQueryDto);
    }

    @Transactional(readOnly = true)
    public ContractRentDto contractRentInfo(Long id) {
        ContractRent contractRent = this.findById(id);
        ContractRentDto contractRentDto = ContractRentDto.convertFrom(contractRent);

        List<AttachmentDto> attachmentDtos = this.attachmentService.findByRelateIdAndType(contractRent.getId(), AttachmentRelateType.RENT.getType());

        contractRentDto.setAttachmentDtoList(attachmentDtos);

        return contractRentDto;
    }

    public void create(ContractRent contractRent, ContractRentEditDto contractRentEditDto) {
        this.save(contractRent);

        // 附件
        this.batchSaveAttachments(contractRent, contractRentEditDto.getAttachmentList(), false);

    }

    private void batchSaveAttachments(ContractRent contractRent, List<AttachmentEditDto> attachmentList, boolean isModify) {
        if (isModify) {
            this.attachmentService.deleteByRelateIdAndType(contractRent.getId(), AttachmentRelateType.RENT.getType());
        }

        if (CollectionUtils.isEmpty(attachmentList)) {
            return;
        }

        List<Attachment> attachments = attachmentList.stream().map(item -> {
            Attachment attachment = item.convertTo();
            attachment.setCreateTime(MyDateUtil.currentTimestamp());
            attachment.setRelateId(contractRent.getId());
            attachment.setRelateType(AttachmentRelateType.RENT.getType());
            return attachment;
        }).collect(Collectors.toList());

        this.attachmentService.save(attachments);

    }

    public void modify(ContractRent contractRent, ContractRentEditDto contractRentEditDto) {
        this.update(contractRent);

        this.batchSaveAttachments(contractRent, contractRentEditDto.getAttachmentList(), true);

    }

    public ContractRentDto contractRentSum(ContractRentQueryDto contractRentQueryDto) {
        return this.contractRentMapper.contractRentSum(contractRentQueryDto);

    }
}