package cn.weiyisoft.platform.contract.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.contract.entity.ContractPayPlan;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanDto;
import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanQueryDto;
import cn.weiyisoft.platform.domain.contract.service.ContractPayPlanService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ContractPayPlanServiceTest extends BaseTest {
    @Autowired
    private ContractPayPlanService contractPayPlanService;

    @Test
    public void testFindAll() {
        List<ContractPayPlan> all = this.contractPayPlanService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ContractPayPlanQueryDto contractPayPlanQueryDto = ContractPayPlanQueryDto.builder().build();
        List<ContractPayPlanDto> all = this.contractPayPlanService.list(contractPayPlanQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
