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


/**
* @author lai
* @date 2021-02-23
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class UnitConversionDto implements Serializable {

    private Long id;

    @ApiModelProperty(value = "spuId")
    private Long spuId;

    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "转换")
    private BigDecimal conversion;

    @ApiModelProperty(value = "是否最小单位")
    private Integer isMin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public UnitConversion convertTo() {
        return  new UnitConversionDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param unitConversion
    * @return
    */
    public static UnitConversionDto convertFrom(UnitConversion unitConversion) {

        UnitConversionDto unitConversionDto = new UnitConversionDtoConvert().reverse().convert(unitConversion);

        return unitConversionDto;

    }


    private static class UnitConversionDtoConvert extends  Converter<UnitConversionDto, UnitConversion> {


        @Override
        protected UnitConversion doForward(UnitConversionDto unitConversionDto) {
            UnitConversion unitConversion = new UnitConversion();
            BeanUtils.copyProperties(unitConversionDto, unitConversion);
            return unitConversion;
        }

        @Override
        protected UnitConversionDto doBackward(UnitConversion unitConversion) {
            UnitConversionDto unitConversionDto = new UnitConversionDto();
            BeanUtils.copyProperties(unitConversion, unitConversionDto);
            return unitConversionDto;
        }
    }
}