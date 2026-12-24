package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Company;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CompanyService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CompanyServiceTest extends BaseTest {
    @Autowired
    private CompanyService companyService;

    @Test
    public void testFindAll() {
        List<Company> all = this.companyService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        CompanyQueryDto companyQueryDto = CompanyQueryDto.builder().build();
        List<CompanyDto> all = this.companyService.list(companyQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
