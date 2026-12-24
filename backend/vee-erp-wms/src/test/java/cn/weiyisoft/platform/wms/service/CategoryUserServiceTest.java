package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.CategoryUser;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserDto;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserQueryDto;
import cn.weiyisoft.platform.domain.wms.service.CategoryUserService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class CategoryUserServiceTest extends BaseTest {
    @Autowired
    private CategoryUserService categoryUserService;

    @Test
    public void testFindAll() {
        List<CategoryUser> all = this.categoryUserService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        CategoryUserQueryDto categoryUserQueryDto = CategoryUserQueryDto.builder().build();
        List<CategoryUserDto> all = this.categoryUserService.list(categoryUserQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
