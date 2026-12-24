package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleDto;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-07
*/
@Mapper
public interface ArticleMapper extends CommonMapper<Article> {

    List<ArticleDto> list(ArticleQueryDto articleQueryDto);

    @Select("select * from cms_article where id > #{id} order by id limit 1")
    Article nextArticle(@Param("id") Long id);

    @Select("select * from cms_article where id < #{id} order by id desc limit 1")
    Article preArticle(Long id);
}