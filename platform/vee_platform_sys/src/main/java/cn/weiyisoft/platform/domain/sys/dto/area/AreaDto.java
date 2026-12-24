package cn.weiyisoft.platform.domain.sys.dto.area;

import cn.weiyisoft.platform.domain.sys.entity.Area;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.io.Serializable;
import java.util.List;

import org.springframework.beans.BeanUtils;

import javax.persistence.Column;


/**
* @author lai
* @date 2020-05-25
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AreaDto implements Serializable {

    @ApiModelProperty(value = "areaID")
    private Long id;

    @ApiModelProperty(value = "父id")
    private Long pid;

    @ApiModelProperty(value = "简称")
    private String shortname;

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

    @ApiModelProperty(value = "名称显示")
    public String getLabel() {
        return name;
    }

    @ApiModelProperty(value = "子区域")
    private List<AreaDto> children = Lists.newArrayList();


    /**
    * 实体转dto
    *
    * @return
    */
    public Area convertTo() {
        return  new AreaDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param area
    * @return
    */
    public static AreaDto convertFrom(Area area) {

        AreaDto areaDto = new AreaDtoConvert().reverse().convert(area);

        return areaDto;

    }


    private static class AreaDtoConvert extends  Converter<AreaDto, Area> {


        @Override
        protected Area doForward(AreaDto areaDto) {
            Area area = new Area();
            BeanUtils.copyProperties(areaDto, area);
            return area;
        }

        @Override
        protected AreaDto doBackward(Area area) {
            AreaDto areaDto = new AreaDto();
            BeanUtils.copyProperties(area, areaDto);
            return areaDto;
        }
    }
}