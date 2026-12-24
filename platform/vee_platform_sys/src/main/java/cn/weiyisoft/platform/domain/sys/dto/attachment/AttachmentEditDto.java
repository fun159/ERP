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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-05-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AttachmentEditDto implements Serializable {

    @NotBlank(message = "附件url不允许为空")
    @ApiModelProperty(value = "附件url", required = true)
    private String url;

    @NotNull(message = "附件类型不允许为空")
    @ApiModelProperty(value = "附件类型（img, video, file）", required = true)
    private String mediaType;

    @ApiModelProperty(value = "附件名称")
    private String name;



    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;


    /**
    * 实体转dto
    *
    * @return
    */
    public Attachment convertTo() {
        return  new AttachmentEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param attachment
    * @return
    */
    public static AttachmentEditDto convertFrom(Attachment attachment) {

        AttachmentEditDto attachmentEditDto = new AttachmentEditDtoConvert().reverse().convert(attachment);

        return attachmentEditDto;

    }


    private static class AttachmentEditDtoConvert extends  Converter<AttachmentEditDto, Attachment> {


        @Override
        protected Attachment doForward(AttachmentEditDto attachmentEditDto) {
            Attachment attachment = new Attachment();
            BeanUtils.copyProperties(attachmentEditDto, attachment);
            return attachment;
        }

        @Override
        protected AttachmentEditDto doBackward(Attachment attachment) {
            AttachmentEditDto attachmentEditDto = new AttachmentEditDto();
            BeanUtils.copyProperties(attachment, attachmentEditDto);
            return attachmentEditDto;
        }
    }
}
