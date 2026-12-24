package cn.weiyisoft.platform.domain.cms.dto.comment;

import cn.weiyisoft.platform.domain.cms.entity.Comment;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-05-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CommentEditDto implements Serializable {


    @ApiModelProperty(value = "会员id")
    private Long memberId;

    @ApiModelProperty(value = "关联类型(0：文章，1：商品)")
    private Integer relateType;

    @ApiModelProperty(value = "关联id")
    private Long relateId;

    @ApiModelProperty(value = "评论内容")
    private String commentContent;

    @ApiModelProperty(value = "经度")
    private BigDecimal longitude;

    @ApiModelProperty(value = "纬度")
    private BigDecimal latitude;

    @ApiModelProperty(value = "备注")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public Comment convertTo() {
        return  new CommentEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param comment
    * @return
    */
    public static CommentEditDto convertFrom(Comment comment) {

        CommentEditDto commentEditDto = new CommentEditDtoConvert().reverse().convert(comment);

        return commentEditDto;

    }


    private static class CommentEditDtoConvert extends  Converter<CommentEditDto, Comment> {


        @Override
        protected Comment doForward(CommentEditDto commentEditDto) {
            Comment comment = new Comment();
            BeanUtils.copyProperties(commentEditDto, comment);
            return comment;
        }

        @Override
        protected CommentEditDto doBackward(Comment comment) {
            CommentEditDto commentEditDto = new CommentEditDto();
            BeanUtils.copyProperties(comment, commentEditDto);
            return commentEditDto;
        }
    }
}