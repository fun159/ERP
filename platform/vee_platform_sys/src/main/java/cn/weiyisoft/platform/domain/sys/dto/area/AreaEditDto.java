package cn.weiyisoft.platform.domain.sys.dto.area;

import cn.weiyisoft.platform.domain.sys.entity.Area;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-05-25
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AreaEditDto implements Serializable {
    @ApiModelProperty(value = "areaID")
    private Long id;

    @ApiModelProperty(value = "父id")
    private Long pid;

    @ApiModelProperty(value = "简称")
    private String shortname;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @ApiModelProperty(value = "全称")
    private String mergerName;

    @ApiModelProperty(value = "层级 0 1 2 省市区县")
    private Integer level;

    @ApiModelProperty(value = "拼音")
    private String pinyin;

    @ApiModelProperty(value = "长途区号")
    private String code;

    @ApiModelProperty(value = "邮编")
    private String zipCode;

    @ApiModelProperty(value = "首字母")
    private String first;

    @ApiModelProperty(value = "经度")
    private String lng;

    @ApiModelProperty(value = "纬度")
    private String lat;

    @ApiModelProperty(value = "是否叶子（0：否，1：是）")
    private Integer isLeaf;


    /**
    * 实体转dto
    *
    * @return
    */
    public Area convertTo() {
        return  new AreaEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param area
    * @return
    */
    public static AreaEditDto convertFrom(Area area) {

        AreaEditDto areaEditDto = new AreaEditDtoConvert().reverse().convert(area);

        return areaEditDto;

    }


    private static class AreaEditDtoConvert extends  Converter<AreaEditDto, Area> {


        @Override
        protected Area doForward(AreaEditDto areaEditDto) {
            Area area = new Area();
            BeanUtils.copyProperties(areaEditDto, area);
            return area;
        }

        @Override
        protected AreaEditDto doBackward(Area area) {
            AreaEditDto areaEditDto = new AreaEditDto();
            BeanUtils.copyProperties(area, areaEditDto);
            return areaEditDto;
        }
    }
}