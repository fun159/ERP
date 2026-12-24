package cn.weiyisoft.platform.base.core.dto;

import cn.weiyisoft.platform.base.util.FileSizeConverterUtil;
import cn.weiyisoft.platform.base.util.TimeConverterUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;

import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileInfoDto {
    private String fileUrl;
    private Long fileSize;
    private Long fileDuration;
    private String fileName;

    public String getFormattedFileSize(){
        if(Objects.isNull(this.fileSize)){
            return null;
        }

        return FileSizeConverterUtil.BTrim.convert(this.fileSize);
    }

    public String getFormattedFileDuration(){
        if(Objects.isNull(this.fileDuration)){
            return null;
        }
        return TimeConverterUtil.secondToTime(this.fileDuration);
    }

}
