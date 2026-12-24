package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleDto;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.article.ArticleWithNextDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionDto;
import cn.weiyisoft.platform.domain.cms.dto.viewPosition.ViewPositionQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.Article;
import cn.weiyisoft.platform.domain.cms.dao.ArticleMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-03-07
*/
@Slf4j
@Service
@Transactional
public class ArticleService extends AbstractService<Article> {
    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private ViewPositionService viewPositionService;

    @Autowired
    private ArticleColumnService articleColumnService;

    @Transactional(readOnly = true)
    public List<ArticleDto> list(ArticleQueryDto articleQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.articleMapper.list(articleQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ArticleDto> list(ArticleQueryDto articleQueryDto) {
        return this.articleMapper.list(articleQueryDto);
    }

    @Transactional(readOnly = true)
    public ArticleDto articleInfo(Long id) {
        Article article = this.findById(id);
        ArticleDto articleDto = ArticleDto.convertFrom(article);
        articleDto.setArticleContent(article.getContent());
        if (StringUtils.isNotBlank(article.getPositionCode())) {
            ViewPositionQueryDto positionQueryDto = ViewPositionQueryDto.builder()
                    .code(article.getPositionCode())
                    .lan(article.getLan())
                    .build();

            List<ViewPositionDto> list = this.viewPositionService.list(positionQueryDto);
            if (CollectionUtils.isNotEmpty(list)) {
                articleDto.setPositionName(list.get(0).getName());
            }
        }
        articleDto.setColumnItemDtoList(this.articleColumnService.findColumnByArticleId(article.getId()));

        return articleDto;
    }

    public ArticleWithNextDto articleInfoWithNext(Long id) {
        Article article = this.findById(id);
        ArticleWithNextDto articleWithNextDto = ArticleWithNextDto.convertFrom(article);

        Article next = this.articleMapper.nextArticle(id);
        Article pre = this.articleMapper.preArticle(id);

        if (Objects.nonNull(next)) {
            articleWithNextDto.setNexArticleId(next.getId());
            articleWithNextDto.setNexArticleTitle(next.getTitle());
        }

        if (Objects.nonNull(pre)) {
            articleWithNextDto.setPreArticleId(pre.getId());
            articleWithNextDto.setPreArticleTitle(pre.getTitle());
        }

        return articleWithNextDto;
    }




}