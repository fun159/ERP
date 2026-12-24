package cn.weiyisoft.platform.domain.cms.dto.articleColumn;

import cn.weiyisoft.platform.domain.cms.entity.ArticleColumn;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2020-08-13
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ArticleColumnEditDto implements Serializable {
    @ApiModelProperty(value = "文章栏目id")
    private Long id;

    @ApiModelProperty(value = "栏目id")
    private Long columnId;

    @ApiModelProperty(value = "文章id")
    private Long articleId;


    /**
    * 实体转dto
    *
    * @return
    */
    public ArticleColumn convertTo() {
        return  new ArticleColumnEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param articleColumn
    * @return
    */
    public static ArticleColumnEditDto convertFrom(ArticleColumn articleColumn) {

        ArticleColumnEditDto articleColumnEditDto = new ArticleColumnEditDtoConvert().reverse().convert(articleColumn);

        return articleColumnEditDto;

    }


    private static class ArticleColumnEditDtoConvert extends  Converter<ArticleColumnEditDto, ArticleColumn> {


        @Override
        protected ArticleColumn doForward(ArticleColumnEditDto articleColumnEditDto) {
            ArticleColumn articleColumn = new ArticleColumn();
            BeanUtils.copyProperties(articleColumnEditDto, articleColumn);
            return articleColumn;
        }

        @Override
        protected ArticleColumnEditDto doBackward(ArticleColumn articleColumn) {
            ArticleColumnEditDto articleColumnEditDto = new ArticleColumnEditDto();
            BeanUtils.copyProperties(articleColumn, articleColumnEditDto);
            return articleColumnEditDto;
        }
    }
}