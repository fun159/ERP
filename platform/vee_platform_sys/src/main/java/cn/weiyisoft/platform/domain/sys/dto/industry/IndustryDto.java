package cn.weiyisoft.platform.domain.sys.dto.industry;

import cn.weiyisoft.platform.domain.sys.entity.Industry;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class IndustryDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "ico图片")
    private String ico;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    /**
    * 实体转dto
    *
    * @return
    */
    public Industry convertTo() {
        return  new IndustryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param industry
    * @return
    */
    public static IndustryDto convertFrom(Industry industry) {

        IndustryDto industryDto = new IndustryDtoConvert().reverse().convert(industry);

        return industryDto;

    }


    private static class IndustryDtoConvert extends  Converter<IndustryDto, Industry> {


        @Override
        protected Industry doForward(IndustryDto industryDto) {
            Industry industry = new Industry();
            BeanUtils.copyProperties(industryDto, industry);
            return industry;
        }

        @Override
        protected IndustryDto doBackward(Industry industry) {
            IndustryDto industryDto = new IndustryDto();
            BeanUtils.copyProperties(industry, industryDto);
            return industryDto;
        }
    }
}