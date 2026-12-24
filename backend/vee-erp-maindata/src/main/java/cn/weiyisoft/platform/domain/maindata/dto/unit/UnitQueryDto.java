package cn.weiyisoft.platform.domain.maindata.dto.unit;

import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-19
*/
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@ApiModel
public class UnitQueryDto implements Serializable {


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

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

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
        return  new UnitQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param unit
    * @return
    */
    public static UnitQueryDto convertFrom(Unit unit) {

        UnitQueryDto unitQueryDto = new UnitQueryDtoConvert().reverse().convert(unit);

        return unitQueryDto;

    }


    private static class UnitQueryDtoConvert extends  Converter<UnitQueryDto, Unit> {


        @Override
        protected Unit doForward(UnitQueryDto unitQueryDto) {
            Unit unit = new Unit();
            BeanUtils.copyProperties(unitQueryDto, unit);
            return unit;
        }

        @Override
        protected UnitQueryDto doBackward(Unit unit) {
            UnitQueryDto unitQueryDto = new UnitQueryDto();
            BeanUtils.copyProperties(unit, unitQueryDto);
            return unitQueryDto;
        }
    }
}