package cn.weiyisoft.platform.domain.contract.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptDto;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptQueryDto;
import  cn.weiyisoft.platform.domain.contract.entity.ContractReceipt;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-27
*/
@Mapper
public interface ContractReceiptMapper extends CommonMapper<ContractReceipt> {

    List<ContractReceiptDto> list(ContractReceiptQueryDto contractReceiptQueryDto);

}