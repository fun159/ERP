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

/**
* @author lai
* @date 2020-05-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CommentQueryDto implements Serializable {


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

    /**
    * 实体转dto
    *
    * @return
    */
    public Comment convertTo() {
        return  new CommentQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param comment
    * @return
    */
    public static CommentQueryDto convertFrom(Comment comment) {

        CommentQueryDto commentQueryDto = new CommentQueryDtoConvert().reverse().convert(comment);

        return commentQueryDto;

    }


    private static class CommentQueryDtoConvert extends  Converter<CommentQueryDto, Comment> {


        @Override
        protected Comment doForward(CommentQueryDto commentQueryDto) {
            Comment comment = new Comment();
            BeanUtils.copyProperties(commentQueryDto, comment);
            return comment;
        }

        @Override
        protected CommentQueryDto doBackward(Comment comment) {
            CommentQueryDto commentQueryDto = new CommentQueryDto();
            BeanUtils.copyProperties(comment, commentQueryDto);
            return commentQueryDto;
        }
    }
}