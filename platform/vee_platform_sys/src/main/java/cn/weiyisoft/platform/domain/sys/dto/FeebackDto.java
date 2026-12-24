package cn.weiyisoft.platform.domain.sys.dto;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.domain.sys.entity.Feeback;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2019-11-06
*/
@Data
@ApiModel
public class FeebackDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;
    @ApiModelProperty(value = "用户id")
    private Long userId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间", example = "2019-08-19 08:51:00" )
    private Timestamp createTime;

    public String getCreateTimeStr() {
        return DateUtil.format(this.createTime, "yyyy-MM-dd HH:mm:ss");
    }
    @ApiModelProperty(value = "反馈内容")
    private String content;

    /**
    * 实体转dto
    *
    * @return
    */
    public Feeback convertTo() {
        return  new FeebackDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param feeback
    * @return
    */
    public static FeebackDto convertFrom(Feeback feeback) {

        FeebackDto feebackDto = new FeebackDtoConvert().reverse().convert(feeback);

        return feebackDto;

    }


    private static class FeebackDtoConvert extends  Converter<FeebackDto, Feeback> {


        @Override
        protected Feeback doForward(FeebackDto feebackDto) {
            Feeback feeback = new Feeback();
            BeanUtils.copyProperties(feebackDto, feeback);
            return feeback;
        }

        @Override
        protected FeebackDto doBackward(Feeback feeback) {
            FeebackDto feebackDto = new FeebackDto();
            BeanUtils.copyProperties(feeback, feebackDto);
            return feebackDto;
        }
    }
}