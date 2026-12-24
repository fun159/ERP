package cn.weiyisoft.platform.domain.maindata.dto.unit;

import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class UnitEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "创建部门")
    private String deptId;


    /**
    * 实体转dto
    *
    * @return
    */
    public Unit convertTo() {
        return  new UnitEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param unit
    * @return
    */
    public static UnitEditDto convertFrom(Unit unit) {

        UnitEditDto unitEditDto = new UnitEditDtoConvert().reverse().convert(unit);

        return unitEditDto;

    }


    private static class UnitEditDtoConvert extends  Converter<UnitEditDto, Unit> {


        @Override
        protected Unit doForward(UnitEditDto unitEditDto) {
            Unit unit = new Unit();
            BeanUtils.copyProperties(unitEditDto, unit);
            return unit;
        }

        @Override
        protected UnitEditDto doBackward(Unit unit) {
            UnitEditDto unitEditDto = new UnitEditDto();
            BeanUtils.copyProperties(unit, unitEditDto);
            return unitEditDto;
        }
    }
}