package cn.weiyisoft.platform.contract.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.contract.entity.ContractReceipt;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptDto;
import cn.weiyisoft.platform.domain.contract.dto.contractReceipt.ContractReceiptQueryDto;
import cn.weiyisoft.platform.domain.contract.service.ContractReceiptService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ContractReceiptServiceTest extends BaseTest {
    @Autowired
    private ContractReceiptService contractReceiptService;

    @Test
    public void testFindAll() {
        List<ContractReceipt> all = this.contractReceiptService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ContractReceiptQueryDto contractReceiptQueryDto = ContractReceiptQueryDto.builder().build();
        List<ContractReceiptDto> all = this.contractReceiptService.list(contractReceiptQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
