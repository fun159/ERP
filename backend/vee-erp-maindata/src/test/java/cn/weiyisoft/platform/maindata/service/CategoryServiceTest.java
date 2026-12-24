package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryDto;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CategoryService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Slf4j
public class CategoryServiceTest extends BaseTest {
    @Autowired
    private CategoryService categoryService;

    @Test
    public void testFindAll() {
        List<Category> all = this.categoryService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        List<CategoryDto> all = this.categoryService.list(new CategoryQueryDto());
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testTree() {
        List<CategoryDto> list = this.categoryService.list(CategoryQueryDto.builder().build());

        Set<CategoryDto> deptTree = this.categoryService.buildTree(list);
        log.info(">>>>{}", new Gson().toJson(deptTree));
    }


    @Test
    public void testGetCategoryIds() {
        List<Long> categoryIds = this.categoryService.getCategoryIds(3L);

        log.info(">>>>{}", new Gson().toJson(categoryIds));
    }


}
