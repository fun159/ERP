package cn.weiyisoft.platform.domain.cms.dto.notice;

import cn.weiyisoft.platform.domain.cms.entity.Notice;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2020-03-05
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class NoticeQueryDto implements Serializable {


    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "公告内容")
    private String content;

    @ApiModelProperty(value = "公告类型(0：全部人可收到，1：部分人收到)")
    private Integer type;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "状态（0：草稿，1：发布）")
    private Integer status;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;

    /**
    * 实体转dto
    *
    * @return
    */
    public Notice convertTo() {
        return  new NoticeQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param notice
    * @return
    */
    public static NoticeQueryDto convertFrom(Notice notice) {

        NoticeQueryDto noticeQueryDto = new NoticeQueryDtoConvert().reverse().convert(notice);

        return noticeQueryDto;

    }


    private static class NoticeQueryDtoConvert extends  Converter<NoticeQueryDto, Notice> {


        @Override
        protected Notice doForward(NoticeQueryDto noticeQueryDto) {
            Notice notice = new Notice();
            BeanUtils.copyProperties(noticeQueryDto, notice);
            return notice;
        }

        @Override
        protected NoticeQueryDto doBackward(Notice notice) {
            NoticeQueryDto noticeQueryDto = new NoticeQueryDto();
            BeanUtils.copyProperties(notice, noticeQueryDto);
            return noticeQueryDto;
        }
    }
}