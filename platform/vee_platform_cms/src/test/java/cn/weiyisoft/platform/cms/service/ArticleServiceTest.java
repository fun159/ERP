package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleWithNextDto;
import cn.weiyisoft.platform.domain.cms.entity.Article;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleDto;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleQueryDto;
import cn.weiyisoft.platform.domain.cms.service.ArticleService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class ArticleServiceTest extends BaseTest {
    @Autowired
    private ArticleService articleService;

    @Test
    public void testFindAll() {
        List<Article> all = this.articleService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        ArticleQueryDto articleQueryDto = ArticleQueryDto.builder().tenantId(10L).positionCode("Solution").build();
        List<ArticleDto> all = this.articleService.list(articleQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

    @Test
    public void testArticleInfoWithNext() {
        ArticleWithNextDto articleWithNextDto = this.articleService.articleInfoWithNext(216L);
        log.info(">>>>{}", new Gson().toJson(articleWithNextDto));
    }

}
