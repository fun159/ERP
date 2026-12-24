package cn.weiyisoft.platform.domain.cms.dto.article;

import cn.weiyisoft.platform.domain.cms.entity.Article;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.List;

import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ArticleEditDto implements Serializable {
    @ApiModelProperty(value = "文章id")
    private Long id;

    @NotBlank(message = "显示位置不允许为空")
    @ApiModelProperty(value = "显示位置", required = true)
    private String positionCode;

    @NotBlank(message = "标题不允许为空")
    @ApiModelProperty(value = "标题", required = true)
    private String title;

    @ApiModelProperty(value = "列表图")
    private String listImg;

    @ApiModelProperty(value = "内容")
    private String content;

    @ApiModelProperty(value = "状态（0：草稿，1：发布）")
    private Integer status;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private String isDeleted;

    @ApiModelProperty(value = "语言")
    private String lan;

    @ApiModelProperty(value = "摘要")
    private String abstractInfo;

    @ApiModelProperty(value = "是否推荐")
    private Integer isRecommend;

    @ApiModelProperty(value = "所属栏目列表")
    private List<Long> columnIds = Lists.newArrayList();


    @ApiModelProperty(value = "发布者id")
    private Long publisherMemberId;


    /**
    * 实体转dto
    *
    * @return
    */
    public Article convertTo() {
        return  new ArticleEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param article
    * @return
    */
    public static ArticleEditDto convertFrom(Article article) {

        ArticleEditDto articleEditDto = new ArticleEditDtoConvert().reverse().convert(article);

        return articleEditDto;

    }


    private static class ArticleEditDtoConvert extends  Converter<ArticleEditDto, Article> {


        @Override
        protected Article doForward(ArticleEditDto articleEditDto) {
            Article article = new Article();
            BeanUtils.copyProperties(articleEditDto, article);
            return article;
        }

        @Override
        protected ArticleEditDto doBackward(Article article) {
            ArticleEditDto articleEditDto = new ArticleEditDto();
            BeanUtils.copyProperties(article, articleEditDto);
            return articleEditDto;
        }
    }
}