package cn.weiyisoft.platform.domain.wms.dto.unitConversion;

import cn.weiyisoft.platform.domain.wms.entity.UnitConversion;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2021-02-23
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class UnitConversionEditDto implements Serializable {
    private Long id;

    @NotNull(message = "spuId不允许为空")
    @ApiModelProperty(value = "spuId", required = true)
    private Long spuId;

    @NotBlank(message = "单位不允许为空")
    @ApiModelProperty(value = "单位", required = true)
    private String unit;

    @ApiModelProperty(value = "转换")
    private BigDecimal conversion;

    @ApiModelProperty(value = "是否最小单位")
    private Integer isMin;


    /**
    * 实体转dto
    *
    * @return
    */
    public UnitConversion convertTo() {
        return  new UnitConversionEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param unitConversion
    * @return
    */
    public static UnitConversionEditDto convertFrom(UnitConversion unitConversion) {

        UnitConversionEditDto unitConversionEditDto = new UnitConversionEditDtoConvert().reverse().convert(unitConversion);

        return unitConversionEditDto;

    }


    private static class UnitConversionEditDtoConvert extends  Converter<UnitConversionEditDto, UnitConversion> {


        @Override
        protected UnitConversion doForward(UnitConversionEditDto unitConversionEditDto) {
            UnitConversion unitConversion = new UnitConversion();
            BeanUtils.copyProperties(unitConversionEditDto, unitConversion);
            return unitConversion;
        }

        @Override
        protected UnitConversionEditDto doBackward(UnitConversion unitConversion) {
            UnitConversionEditDto unitConversionEditDto = new UnitConversionEditDto();
            BeanUtils.copyProperties(unitConversion, unitConversionEditDto);
            return unitConversionEditDto;
        }
    }
}