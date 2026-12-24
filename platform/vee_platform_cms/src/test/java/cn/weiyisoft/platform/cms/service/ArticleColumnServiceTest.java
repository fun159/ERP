package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnDto;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.entity.ArticleColumn;
import cn.weiyisoft.platform.domain.cms.service.ArticleColumnService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class ArticleColumnServiceTest extends BaseTest {
    @Autowired
    private ArticleColumnService articleColumnService;

    @Test
    public void testFindAll() {
        List<ArticleColumn> all = this.articleColumnService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ArticleColumnQueryDto articleColumnQueryDto = ArticleColumnQueryDto.builder().build();
        List<ArticleColumnDto> all = this.articleColumnService.list(articleColumnQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testFindColumnByArticleId() {
        List<ColumnItemDto> columnItemDtos = this.articleColumnService.findColumnByArticleId(1L);
        log.info(">>>>{}", new Gson().toJson(columnItemDtos));
    }

}
