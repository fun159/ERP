package cn.weiyisoft.platform.domain.cms.dto.article;

import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cms.entity.Article;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;


/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ArticleWithNextDto implements Serializable {

    @ApiModelProperty(value = "文章id")
    private Long id;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;

    @ApiModelProperty(value = "位置")
    private String positionName;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "列表图")
    private String listImg;

    @ApiModelProperty(value = "内容")
    private String articleContent;

    @ApiModelProperty(value = "状态（0：草稿，1：发布）")
    private Integer status;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "修改时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "是否删除")
    private String isDeleted;

    @ApiModelProperty(value = "语言")
    private String lan;

    /**
     * 摘要
     */
    @ApiModelProperty(value = "摘要")
    private String abstractInfo;


    @ApiModelProperty(value = "下篇文章id，如果null，即没有下篇")
    private Long nexArticleId;

    @ApiModelProperty(value = "下篇文章标题")
    private String nexArticleTitle;



    @ApiModelProperty(value = "上篇文章id，如果null，即没有上篇")
    private Long preArticleId;


    @ApiModelProperty(value = "上篇文章标题")
    private String preArticleTitle;

    @ApiModelProperty(value = "是否推荐")
    private Integer isRecommend;


    @ApiModelProperty(value = "发布者id")
    private Long publisherMemberId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Article convertTo() {
        return  new ArticleWithNextDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param article
    * @return
    */
    public static ArticleWithNextDto convertFrom(Article article) {

        ArticleWithNextDto articleWithNextDto = new ArticleWithNextDtoConvert().reverse().convert(article);

        return articleWithNextDto;

    }


    private static class ArticleWithNextDtoConvert extends  Converter<ArticleWithNextDto, Article> {


        @Override
        protected Article doForward(ArticleWithNextDto articleWithNextDto) {
            Article article = new Article();
            BeanUtils.copyProperties(articleWithNextDto, article);
            return article;
        }

        @Override
        protected ArticleWithNextDto doBackward(Article article) {
            ArticleWithNextDto articleWithNextDto = new ArticleWithNextDto();
            BeanUtils.copyProperties(article, articleWithNextDto);

            if (StringUtils.isBlank(articleWithNextDto.getArticleContent())) {
                articleWithNextDto.setArticleContent(article.getContent());
            }
            return articleWithNextDto;
        }
    }
}