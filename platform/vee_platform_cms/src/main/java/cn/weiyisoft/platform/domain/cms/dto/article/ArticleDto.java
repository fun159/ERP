package cn.weiyisoft.platform.domain.cms.dto.article;

import cn.weiyisoft.platform.domain.cms.dto.columnItem.ColumnItemDto;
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

import javax.persistence.Column;


/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ArticleDto implements Serializable {

    @ApiModelProperty(value = "文章id")
    private Long id;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "状态（0：草稿，1：发布）")
    private Integer status;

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


    @ApiModelProperty(value = "是否推荐")
    private Integer isRecommend;



    @ApiModelProperty(value = "所属栏目列表")
    private List<ColumnItemDto> columnItemDtoList = Lists.newArrayList();

    /**
     * 摘要
     */
    @ApiModelProperty(value = "摘要")
    private String abstractInfo;



    @ApiModelProperty(value = "发布者id")
    private Long publisherMemberId;


    @ApiModelProperty(value = "发布者昵称")
    private String nickName;

    @ApiModelProperty(value = "发布者手机号")
    private String mobile;


    @ApiModelProperty(value = "发布者头像")
    private String avatar;

    /**
    * 实体转dto
    *
    * @return
    */
    public Article convertTo() {
        return  new ArticleDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param article
    * @return
    */
    public static ArticleDto convertFrom(Article article) {

        ArticleDto articleDto = new ArticleDtoConvert().reverse().convert(article);

        return articleDto;

    }


    private static class ArticleDtoConvert extends  Converter<ArticleDto, Article> {


        @Override
        protected Article doForward(ArticleDto articleDto) {
            Article article = new Article();
            BeanUtils.copyProperties(articleDto, article);
            return article;
        }

        @Override
        protected ArticleDto doBackward(Article article) {
            ArticleDto articleDto = new ArticleDto();
            BeanUtils.copyProperties(article, articleDto);
            return articleDto;
        }
    }
}