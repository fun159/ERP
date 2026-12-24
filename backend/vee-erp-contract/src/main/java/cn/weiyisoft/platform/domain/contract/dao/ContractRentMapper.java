package cn.weiyisoft.platform.domain.contract.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentDto;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentQueryDto;
import  cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-05-22
*/
@Mapper
public interface ContractRentMapper extends CommonMapper<ContractRent> {

    List<ContractRentDto> list(ContractRentQueryDto contractRentQueryDto);

    ContractRentDto contractRentSum(ContractRentQueryDto contractRentQueryDto);
}