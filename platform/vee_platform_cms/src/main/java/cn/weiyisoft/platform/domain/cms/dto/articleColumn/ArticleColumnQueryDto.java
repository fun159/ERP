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
public class ArticleColumnQueryDto implements Serializable {


    @ApiModelProperty(value = "栏目id")
    private Long columnId;

    @ApiModelProperty(value = "文章id")
    private Long articleId;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public ArticleColumn convertTo() {
        return  new ArticleColumnQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param articleColumn
    * @return
    */
    public static ArticleColumnQueryDto convertFrom(ArticleColumn articleColumn) {

        ArticleColumnQueryDto articleColumnQueryDto = new ArticleColumnQueryDtoConvert().reverse().convert(articleColumn);

        return articleColumnQueryDto;

    }


    private static class ArticleColumnQueryDtoConvert extends  Converter<ArticleColumnQueryDto, ArticleColumn> {


        @Override
        protected ArticleColumn doForward(ArticleColumnQueryDto articleColumnQueryDto) {
            ArticleColumn articleColumn = new ArticleColumn();
            BeanUtils.copyProperties(articleColumnQueryDto, articleColumn);
            return articleColumn;
        }

        @Override
        protected ArticleColumnQueryDto doBackward(ArticleColumn articleColumn) {
            ArticleColumnQueryDto articleColumnQueryDto = new ArticleColumnQueryDto();
            BeanUtils.copyProperties(articleColumn, articleColumnQueryDto);
            return articleColumnQueryDto;
        }
    }
}