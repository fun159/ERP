package cn.weiyisoft.platform.domain.sys.dto.industry;

import cn.weiyisoft.platform.domain.sys.entity.Industry;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class IndustryEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "ico图片")
    private String ico;

    @ApiModelProperty(value = "备注")
    private String remark;

    @NotNull(message = "排序不允许为空")
    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;


    /**
    * 实体转dto
    *
    * @return
    */
    public Industry convertTo() {
        return  new IndustryEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param industry
    * @return
    */
    public static IndustryEditDto convertFrom(Industry industry) {

        IndustryEditDto industryEditDto = new IndustryEditDtoConvert().reverse().convert(industry);

        return industryEditDto;

    }


    private static class IndustryEditDtoConvert extends  Converter<IndustryEditDto, Industry> {


        @Override
        protected Industry doForward(IndustryEditDto industryEditDto) {
            Industry industry = new Industry();
            BeanUtils.copyProperties(industryEditDto, industry);
            return industry;
        }

        @Override
        protected IndustryEditDto doBackward(Industry industry) {
            IndustryEditDto industryEditDto = new IndustryEditDto();
            BeanUtils.copyProperties(industry, industryEditDto);
            return industryEditDto;
        }
    }
}