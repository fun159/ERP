package cn.weiyisoft.platform.domain.contract.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractDto;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractQueryDto;
import  cn.weiyisoft.platform.domain.contract.entity.Contract;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-27
*/
@Mapper
public interface ContractMapper extends CommonMapper<Contract> {

    List<ContractDto> list(ContractQueryDto contractQueryDto);

}