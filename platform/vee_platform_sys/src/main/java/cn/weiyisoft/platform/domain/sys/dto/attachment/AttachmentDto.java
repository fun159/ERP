package cn.weiyisoft.platform.domain.sys.dto.attachment;

import cn.weiyisoft.platform.domain.sys.entity.Attachment;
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
* @date 2020-05-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AttachmentDto implements Serializable {

    @ApiModelProperty(value = "附件id")
    private Long id;

    @ApiModelProperty(value = "关联类型(0:租金附件)")
    private Integer relateType;

    @ApiModelProperty(value = "关联id")
    private Long relateId;

    @ApiModelProperty(value = "附件名称")
    private String name;

    @ApiModelProperty(value = "附件url")
    private String url;

    @ApiModelProperty(value = "附件类型（img, video, file）")
    private String mediaType;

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

    /**
    * 实体转dto
    *
    * @return
    */
    public Attachment convertTo() {
        return  new AttachmentDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param attachment
    * @return
    */
    public static AttachmentDto convertFrom(Attachment attachment) {

        AttachmentDto attachmentDto = new AttachmentDtoConvert().reverse().convert(attachment);

        return attachmentDto;

    }


    private static class AttachmentDtoConvert extends  Converter<AttachmentDto, Attachment> {


        @Override
        protected Attachment doForward(AttachmentDto attachmentDto) {
            Attachment attachment = new Attachment();
            BeanUtils.copyProperties(attachmentDto, attachment);
            return attachment;
        }

        @Override
        protected AttachmentDto doBackward(Attachment attachment) {
            AttachmentDto attachmentDto = new AttachmentDto();
            BeanUtils.copyProperties(attachment, attachmentDto);
            return attachmentDto;
        }
    }
}