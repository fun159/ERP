package cn.weiyisoft.platform.contract.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentDto;
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentQueryDto;
import cn.weiyisoft.platform.domain.contract.service.ContractRentService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ContractRentServiceTest extends BaseTest {
    @Autowired
    private ContractRentService contractRentService;

    @Test
    public void testFindAll() {
        List<ContractRent> all = this.contractRentService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ContractRentQueryDto contractRentQueryDto = ContractRentQueryDto.builder().searchText("1").build();
        List<ContractRentDto> all = this.contractRentService.list(contractRentQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testContractRentSum() {
        ContractRentQueryDto contractRentQueryDto = ContractRentQueryDto.builder().searchText("1").build();
        ContractRentDto contractRentDto = this.contractRentService.contractRentSum(contractRentQueryDto);
        log.info(">>>>{}", new Gson().toJson(contractRentDto));
    }

}
