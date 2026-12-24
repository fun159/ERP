package cn.weiyisoft.platform.domain.cms.dto.notice;

import cn.weiyisoft.platform.domain.cms.entity.Notice;
import com.google.common.collect.Lists;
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

import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-05
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class NoticeEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "公告内容")
    private String content;

    @ApiModelProperty(value = "公告类型(0：全部人可收到，1：部分人收到)")
    private Integer type;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "状态（0：草稿，1：发布）")
    private Integer status;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;


    @ApiModelProperty(value = "分销商接收用户列表")
    private List<ChoiceUserListDto> choiceUserListDtoList = Lists.newArrayList();


    /**
    * 实体转dto
    *
    * @return
    */
    public Notice convertTo() {
        return  new NoticeEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param notice
    * @return
    */
    public static NoticeEditDto convertFrom(Notice notice) {

        NoticeEditDto noticeEditDto = new NoticeEditDtoConvert().reverse().convert(notice);

        return noticeEditDto;

    }


    private static class NoticeEditDtoConvert extends  Converter<NoticeEditDto, Notice> {


        @Override
        protected Notice doForward(NoticeEditDto noticeEditDto) {
            Notice notice = new Notice();
            BeanUtils.copyProperties(noticeEditDto, notice);
            return notice;
        }

        @Override
        protected NoticeEditDto doBackward(Notice notice) {
            NoticeEditDto noticeEditDto = new NoticeEditDto();
            BeanUtils.copyProperties(notice, noticeEditDto);
            return noticeEditDto;
        }
    }
}