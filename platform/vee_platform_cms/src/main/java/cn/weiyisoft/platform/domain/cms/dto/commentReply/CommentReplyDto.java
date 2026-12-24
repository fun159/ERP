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
public class CommentReplyDto implements Serializable {

    @ApiModelProperty(value = "评论回复id")
    private Long id;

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

    @ApiModelProperty(value = "昵称")
    private String nickName;

    @ApiModelProperty(value = "手机号")
    private String mobile;

    @ApiModelProperty(value = "头像")
    private String avatar;

    @ApiModelProperty(value = "回复（上级昵称）")
    private String parentNickName;

    /**
    * 实体转dto
    *
    * @return
    */
    public CommentReply convertTo() {
        return  new CommentReplyDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param commentReply
    * @return
    */
    public static CommentReplyDto convertFrom(CommentReply commentReply) {

        CommentReplyDto commentReplyDto = new CommentReplyDtoConvert().reverse().convert(commentReply);

        return commentReplyDto;

    }


    private static class CommentReplyDtoConvert extends  Converter<CommentReplyDto, CommentReply> {


        @Override
        protected CommentReply doForward(CommentReplyDto commentReplyDto) {
            CommentReply commentReply = new CommentReply();
            BeanUtils.copyProperties(commentReplyDto, commentReply);
            return commentReply;
        }

        @Override
        protected CommentReplyDto doBackward(CommentReply commentReply) {
            CommentReplyDto commentReplyDto = new CommentReplyDto();
            BeanUtils.copyProperties(commentReply, commentReplyDto);
            return commentReplyDto;
        }
    }
}