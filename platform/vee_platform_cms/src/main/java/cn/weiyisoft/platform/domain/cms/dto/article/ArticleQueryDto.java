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
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ArticleQueryDto implements Serializable {


    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "列表图")
    private String listImg;

    @ApiModelProperty(value = "内容")
    private String content;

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

    @ApiModelProperty(value = "摘要")
    private String abstractInfo;

    @ApiModelProperty(value = "是否推荐")
    private Integer isRecommend;



    @ApiModelProperty(value = "标题/摘要")
    private String searchText;


    @ApiModelProperty(value = "栏目id")
    private Long columnItemId;


    @ApiModelProperty(value = "发布者id")
    private Long publisherMemberId;



    /**
    * 实体转dto
    *
    * @return
    */
    public Article convertTo() {
        return  new ArticleQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param article
    * @return
    */
    public static ArticleQueryDto convertFrom(Article article) {

        ArticleQueryDto articleQueryDto = new ArticleQueryDtoConvert().reverse().convert(article);

        return articleQueryDto;

    }


    private static class ArticleQueryDtoConvert extends  Converter<ArticleQueryDto, Article> {


        @Override
        protected Article doForward(ArticleQueryDto articleQueryDto) {
            Article article = new Article();
            BeanUtils.copyProperties(articleQueryDto, article);
            return article;
        }

        @Override
        protected ArticleQueryDto doBackward(Article article) {
            ArticleQueryDto articleQueryDto = new ArticleQueryDto();
            BeanUtils.copyProperties(article, articleQueryDto);
            return articleQueryDto;
        }
    }
}