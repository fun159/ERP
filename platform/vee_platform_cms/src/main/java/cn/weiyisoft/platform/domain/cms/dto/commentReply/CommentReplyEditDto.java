package cn.weiyisoft.platform.domain.cms.dto.commentReply;

import cn.weiyisoft.platform.domain.cms.entity.CommentReply;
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
public class CommentReplyEditDto implements Serializable {


    @ApiModelProperty(value = "评论id")
    private Long commentId;

    @ApiModelProperty(value = "会员id")
    private Long memberId;

    @ApiModelProperty(value = "上级回复id")
    private Long parentReplyId;

    @ApiModelProperty(value = "回复内容")
    private String replyContent;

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
    public CommentReply convertTo() {
        return  new CommentReplyEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param commentReply
    * @return
    */
    public static CommentReplyEditDto convertFrom(CommentReply commentReply) {

        CommentReplyEditDto commentReplyEditDto = new CommentReplyEditDtoConvert().reverse().convert(commentReply);

        return commentReplyEditDto;

    }


    private static class CommentReplyEditDtoConvert extends  Converter<CommentReplyEditDto, CommentReply> {


        @Override
        protected CommentReply doForward(CommentReplyEditDto commentReplyEditDto) {
            CommentReply commentReply = new CommentReply();
            BeanUtils.copyProperties(commentReplyEditDto, commentReply);
            return commentReply;
        }

        @Override
        protected CommentReplyEditDto doBackward(CommentReply commentReply) {
            CommentReplyEditDto commentReplyEditDto = new CommentReplyEditDto();
            BeanUtils.copyProperties(commentReply, commentReplyEditDto);
            return commentReplyEditDto;
        }
    }
}