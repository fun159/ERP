package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.cms.dao.ArticleColumnMapper;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnDto;
import cn.weiyisoft.platform.domain.cms.dto.articleColumn.ArticleColumnQueryDto;
import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
import cn.weiyisoft.platform.domain.cms.entity.ArticleColumn;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2020-08-13
*/
@Slf4j
@Service
@Transactional
public class ArticleColumnService extends AbstractService<ArticleColumn> {
    @Autowired
    private ArticleColumnMapper articleColumnMapper;

    @Transactional(readOnly = true)
    public List<ArticleColumnDto> list(ArticleColumnQueryDto articleColumnQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.articleColumnMapper.list(articleColumnQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ArticleColumnDto> list(ArticleColumnQueryDto articleColumnQueryDto) {
        return this.articleColumnMapper.list(articleColumnQueryDto);
    }

    @Transactional(readOnly = true)
    public ArticleColumnDto articleColumnInfo(Long id) {
        ArticleColumn articleColumn = this.findById(id);
        return ArticleColumnDto.convertFrom(articleColumn);
    }

    public List<ColumnItemDto> findColumnByArticleId(Long articleId) {

        return this.articleColumnMapper.findColumnByArticleId(articleId);
    }
}