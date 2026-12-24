package cn.weiyisoft.platform.contract.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.contract.entity.Contract;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractDto;
import cn.weiyisoft.platform.domain.contract.dto.contract.ContractQueryDto;
import cn.weiyisoft.platform.domain.contract.service.ContractService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ContractServiceTest extends BaseTest {
    @Autowired
    private ContractService contractService;

    @Test
    public void testFindAll() {
        List<Contract> all = this.contractService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ContractQueryDto contractQueryDto = ContractQueryDto.builder().build();
        List<ContractDto> all = this.contractService.list(contractQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
