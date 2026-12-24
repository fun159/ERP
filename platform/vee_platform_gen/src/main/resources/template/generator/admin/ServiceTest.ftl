package ${package}.${moduleName}.service;

import ${package}.BaseTest;
import ${package}.domain.${moduleName}.entity.${className};
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}Dto;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}QueryDto;
import ${package}.domain.${moduleName}.service.${className}Service;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ${className}ServiceTest extends BaseTest {
    @Autowired
    private ${className}Service ${changeClassName}Service;

    @Test
    public void testFindAll() {
        List<${className}> all = this.${changeClassName}Service.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ${className}QueryDto ${changeClassName}QueryDto = ${className}QueryDto.builder().build();
        List<${className}Dto> all = this.${changeClassName}Service.list(${changeClassName}QueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
