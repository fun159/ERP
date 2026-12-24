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

/**
* @author lai
* @date 2020-05-25
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AreaQueryDto implements Serializable {


    @ApiModelProperty(value = "父id")
    private Long pid;

    @ApiModelProperty(value = "简称")
    private Long shortname;

    @ApiModelProperty(value = "名称")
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
        return  new AreaQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param area
    * @return
    */
    public static AreaQueryDto convertFrom(Area area) {

        AreaQueryDto areaQueryDto = new AreaQueryDtoConvert().reverse().convert(area);

        return areaQueryDto;

    }


    private static class AreaQueryDtoConvert extends  Converter<AreaQueryDto, Area> {


        @Override
        protected Area doForward(AreaQueryDto areaQueryDto) {
            Area area = new Area();
            BeanUtils.copyProperties(areaQueryDto, area);
            return area;
        }

        @Override
        protected AreaQueryDto doBackward(Area area) {
            AreaQueryDto areaQueryDto = new AreaQueryDto();
            BeanUtils.copyProperties(area, areaQueryDto);
            return areaQueryDto;
        }
    }
}