package cn.weiyisoft.platform.domain.cms.dto.comment;

import cn.weiyisoft.platform.domain.cms.dto.commentReply.CommentReplyDto;
import cn.weiyisoft.platform.domain.cms.entity.Comment;
import com.google.common.collect.Lists;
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
import java.util.List;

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
public class CommentDto implements Serializable {

    @ApiModelProperty(value = "评论id")
    private Long id;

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


    @ApiModelProperty(value = "评论回复列表")
    List<CommentReplyDto> commentReplyDtoList = Lists.newArrayList();

    /**
    * 实体转dto
    *
    * @return
    */
    public Comment convertTo() {
        return  new CommentDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param comment
    * @return
    */
    public static CommentDto convertFrom(Comment comment) {

        CommentDto commentDto = new CommentDtoConvert().reverse().convert(comment);

        return commentDto;

    }


    private static class CommentDtoConvert extends  Converter<CommentDto, Comment> {


        @Override
        protected Comment doForward(CommentDto commentDto) {
            Comment comment = new Comment();
            BeanUtils.copyProperties(commentDto, comment);
            return comment;
        }

        @Override
        protected CommentDto doBackward(Comment comment) {
            CommentDto commentDto = new CommentDto();
            BeanUtils.copyProperties(comment, commentDto);
            return commentDto;
        }
    }
}