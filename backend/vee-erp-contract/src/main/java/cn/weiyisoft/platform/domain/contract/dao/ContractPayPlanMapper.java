package cn.weiyisoft.platform.domain.contract.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanQueryDto;
import  cn.weiyisoft.platform.domain.contract.entity.ContractPayPlan;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-27
*/
@Mapper
public interface ContractPayPlanMapper extends CommonMapper<ContractPayPlan> {

    List<ContractPayPlanDto> list(ContractPayPlanQueryDto contractPayPlanQueryDto);

    @Delete("delete from contract_contract_pay_plan where contract_id = #{contractId}")
    void deleteByContractId(@Param("contractId") Long contractId);
}