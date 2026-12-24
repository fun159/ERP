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

/**
* @author lai
* @date 2020-05-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CommentReplyQueryDto implements Serializable {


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

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public CommentReply convertTo() {
        return  new CommentReplyQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param commentReply
    * @return
    */
    public static CommentReplyQueryDto convertFrom(CommentReply commentReply) {

        CommentReplyQueryDto commentReplyQueryDto = new CommentReplyQueryDtoConvert().reverse().convert(commentReply);

        return commentReplyQueryDto;

    }


    private static class CommentReplyQueryDtoConvert extends  Converter<CommentReplyQueryDto, CommentReply> {


        @Override
        protected CommentReply doForward(CommentReplyQueryDto commentReplyQueryDto) {
            CommentReply commentReply = new CommentReply();
            BeanUtils.copyProperties(commentReplyQueryDto, commentReply);
            return commentReply;
        }

        @Override
        protected CommentReplyQueryDto doBackward(CommentReply commentReply) {
            CommentReplyQueryDto commentReplyQueryDto = new CommentReplyQueryDto();
            BeanUtils.copyProperties(commentReply, commentReplyQueryDto);
            return commentReplyQueryDto;
        }
    }
}