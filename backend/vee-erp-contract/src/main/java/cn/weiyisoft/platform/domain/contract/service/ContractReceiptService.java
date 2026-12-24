package cn.weiyisoft.platform.domain.contract.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptDto;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptQueryDto;
import cn.weiyisoft.platform.domain.contract.entity.Contract;
import cn.weiyisoft.platform.domain.contract.entity.ContractReceipt;
import cn.weiyisoft.platform.domain.contract.dao.ContractReceiptMapper;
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
public class ContractReceiptService extends AbstractService<ContractReceipt> {
    @Autowired
    private ContractReceiptMapper contractReceiptMapper;

    @Autowired
    private ContractService contractService;

    @Transactional(readOnly = true)
    public List<ContractReceiptDto> list(ContractReceiptQueryDto contractReceiptQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.contractReceiptMapper.list(contractReceiptQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ContractReceiptDto> list(ContractReceiptQueryDto contractReceiptQueryDto) {
        return this.contractReceiptMapper.list(contractReceiptQueryDto);
    }

    public void create(ContractReceipt contractReceipt) {
        this.save(contractReceipt);


        // 同步修改合同已付款金额

        Contract contract = this.contractService.findById(contractReceipt.getContractId());
        contract.setPayedAmount(BigDecimalUtil.add(contract.getPayedAmount(), contractReceipt.getReceiveAmount()));
        contract.setShouldPayAmount(BigDecimalUtil.subtract(contract.getShouldPayAmount(), contractReceipt.getReceiveAmount()));

        this.contractService.update(contract);
    }
}