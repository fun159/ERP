package cn.weiyisoft.platform.domain.contract.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanQueryDto;
import cn.weiyisoft.platform.domain.contract.entity.ContractPayPlan;
import cn.weiyisoft.platform.domain.contract.dao.ContractPayPlanMapper;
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
* @date 2020-02-27
*/
@Slf4j
@Service
@Transactional
public class ContractPayPlanService extends AbstractService<ContractPayPlan> {
    @Autowired
    private ContractPayPlanMapper contractPayPlanMapper;

    @Transactional(readOnly = true)
    public List<ContractPayPlanDto> list(ContractPayPlanQueryDto contractPayPlanQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.contractPayPlanMapper.list(contractPayPlanQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ContractPayPlanDto> list(ContractPayPlanQueryDto contractPayPlanQueryDto) {
        return this.contractPayPlanMapper.list(contractPayPlanQueryDto);
    }

    public void deleteByContractId(Long contractId) {
        this.contractPayPlanMapper.deleteByContractId(contractId);
    }
}