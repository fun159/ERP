package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Supplier;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierDto;
import cn.weiyisoft.platform.domain.maindata.dto.supplier.SupplierQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.SupplierService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class SupplierServiceTest extends BaseTest {
    @Autowired
    private SupplierService supplierService;

    @Test
    public void testFindAll() {
        List<Supplier> all = this.supplierService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<SupplierDto> all = this.supplierService.list(SupplierQueryDto.builder().tenantId(2L).build());

        log.info(">>>>{}", new Gson().toJson(all));
    }





}
