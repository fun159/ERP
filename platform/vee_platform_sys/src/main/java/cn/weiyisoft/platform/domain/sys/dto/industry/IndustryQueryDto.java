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
public class IndustryQueryDto implements Serializable {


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
        return  new IndustryQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param industry
    * @return
    */
    public static IndustryQueryDto convertFrom(Industry industry) {

        IndustryQueryDto industryQueryDto = new IndustryQueryDtoConvert().reverse().convert(industry);

        return industryQueryDto;

    }


    private static class IndustryQueryDtoConvert extends  Converter<IndustryQueryDto, Industry> {


        @Override
        protected Industry doForward(IndustryQueryDto industryQueryDto) {
            Industry industry = new Industry();
            BeanUtils.copyProperties(industryQueryDto, industry);
            return industry;
        }

        @Override
        protected IndustryQueryDto doBackward(Industry industry) {
            IndustryQueryDto industryQueryDto = new IndustryQueryDto();
            BeanUtils.copyProperties(industry, industryQueryDto);
            return industryQueryDto;
        }
    }
}