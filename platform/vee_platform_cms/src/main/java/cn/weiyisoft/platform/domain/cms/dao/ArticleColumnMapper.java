package cn.weiyisoft.platform.domain.cms.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnDto;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.entity.ArticleColumn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
* @author lai
* @date 2020-08-13
*/
@Mapper
public interface ArticleColumnMapper extends CommonMapper<ArticleColumn> {

    List<ArticleColumnDto> list(ArticleColumnQueryDto articleColumnQueryDto);


    List<ColumnItemDto> findColumnByArticleId(@Param("articleId") Long articleId);
}