package cn.weiyisoft.platform.domain.contract.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractDto;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractQueryDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanEditDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanQueryDto;
import cn.weiyisoft.platform.domain.contract.entity.Contract;
import cn.weiyisoft.platform.domain.contract.dao.ContractMapper;
import cn.weiyisoft.platform.domain.contract.entity.ContractPayPlan;
import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentEditDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentRelateType;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import cn.weiyisoft.platform.domain.sys.service.AttachmentService;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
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
* @date 2020-02-27
*/
@Slf4j
@Service
@Transactional
public class ContractService extends AbstractService<Contract> {
    @Autowired
    private ContractMapper contractMapper;

    @Autowired
    private DeptService deptService;

    @Autowired
    private ContractPayPlanService contractPayPlanService;

    @Autowired
    private AttachmentService attachmentService;

    @Transactional(readOnly = true)
    public List<ContractDto> list(ContractQueryDto contractQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.contractMapper.list(contractQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ContractDto> list(ContractQueryDto contractQueryDto) {
        return this.contractMapper.list(contractQueryDto);
    }

    public void create(Contract contract, ContractEditDto contractEditDto) {
        setDept(contract, contractEditDto);

        int save = this.save(contract);

        batchSavePayPlans(contract, contractEditDto, false);

        // 附件
        this.batchSaveAttachments(contract, contractEditDto.getAttachmentList(), false);

    }

    private void setDept(Contract contract, ContractEditDto contractEditDto) {
        List<Long> deptIds = contractEditDto.getDeptIds();

        if (CollectionUtils.isEmpty(deptIds)) {
            return;
        }
        Long deptId = deptIds.get(deptIds.size() - 1);
        Dept dept = this.deptService.findById(deptId);
        if (Objects.nonNull(dept)) {
            contract.setDeptId(deptId);
            contract.setDeptName(dept.getName());
        }
    }

    private void batchSaveAttachments(Contract contract, List<AttachmentEditDto> attachmentList, boolean isModify) {
        if (isModify) {
            this.attachmentService.deleteByRelateIdAndType(contract.getId(), AttachmentRelateType.CONTACT.getType());
        }

        if (org.springframework.util.CollectionUtils.isEmpty(attachmentList)) {
            return;
        }

        List<Attachment> attachments = attachmentList.stream().map(item -> {
            Attachment attachment = item.convertTo();
            attachment.setCreateTime(MyDateUtil.currentTimestamp());
            attachment.setRelateId(contract.getId());
            attachment.setRelateType(AttachmentRelateType.CONTACT.getType());
            return attachment;
        }).collect(Collectors.toList());

        this.attachmentService.save(attachments);

    }

    private void batchSavePayPlans(Contract contract, ContractEditDto contractEditDto, boolean isModify) {

        if (isModify) {
            // 删除
            this.contractPayPlanService.deleteByContractId(contract.getId());

        }

        List<ContractPayPlanEditDto> contractPayPlanEditDtos = contractEditDto.getContractPayPlanEditDtos();
        if (CollectionUtils.isEmpty(contractPayPlanEditDtos)) {
            return;
        }




        List<ContractPayPlan> contractPayPlans = contractPayPlanEditDtos.stream().map(item -> {
            ContractPayPlan contractPayPlan = item.convertTo();
            contractPayPlan.setContractId(contract.getId());
            contractPayPlan.setContractSn(contract.getContractSn());
            contractPayPlan.setCreateTime(MyDateUtil.currentTimestamp());
            contractPayPlan.setCreateUserName(contract.getCreateUserName());
            contractPayPlan.setUpdateTime(MyDateUtil.currentTimestamp());
            contractPayPlan.setTenantId(contract.getTenantId());
            contractPayPlan.setSortBy(1);
            return contractPayPlan;
        }).collect(Collectors.toList());

        this.contractPayPlanService.save(contractPayPlans);
    }

    public void modify(Contract contract, ContractEditDto contractEditDto) {
        this.setDept(contract, contractEditDto);
        this.update(contract);

        this.batchSavePayPlans(contract, contractEditDto, true);
        //附件
        this.batchSaveAttachments(contract, contractEditDto.getAttachmentList(), true);
    }

    public ContractDto contractInfo(Long id) {

        Contract contract = this.findById(id);
        ContractDto contractDto = ContractDto.convertFrom(contract);

        if (Objects.nonNull(contract.getDeptId())) {
            contractDto.setDeptIds(this.deptService.findParentIds(contract.getDeptId()));
        }

        List<ContractPayPlanDto> contractPayPlanDtoList = this.contractPayPlanService.list(ContractPayPlanQueryDto.builder().contractId(id).build());
        contractDto.setContractPayPlanDtoList(contractPayPlanDtoList);

        List<AttachmentDto> attachmentDtos = this.attachmentService.findByRelateIdAndType(contract.getId(), AttachmentRelateType.CONTACT.getType());

        contractDto.setAttachmentDtoList(attachmentDtos);

        return contractDto;
    }
}
