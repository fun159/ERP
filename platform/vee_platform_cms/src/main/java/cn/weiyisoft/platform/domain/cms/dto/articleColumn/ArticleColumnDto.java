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
public class ArticleColumnDto implements Serializable {

    @ApiModelProperty(value = "文章栏目id")
    private Long id;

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
        return  new ArticleColumnDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param articleColumn
    * @return
    */
    public static ArticleColumnDto convertFrom(ArticleColumn articleColumn) {

        ArticleColumnDto articleColumnDto = new ArticleColumnDtoConvert().reverse().convert(articleColumn);

        return articleColumnDto;

    }


    private static class ArticleColumnDtoConvert extends  Converter<ArticleColumnDto, ArticleColumn> {


        @Override
        protected ArticleColumn doForward(ArticleColumnDto articleColumnDto) {
            ArticleColumn articleColumn = new ArticleColumn();
            BeanUtils.copyProperties(articleColumnDto, articleColumn);
            return articleColumn;
        }

        @Override
        protected ArticleColumnDto doBackward(ArticleColumn articleColumn) {
            ArticleColumnDto articleColumnDto = new ArticleColumnDto();
            BeanUtils.copyProperties(articleColumn, articleColumnDto);
            return articleColumnDto;
        }
    }
}