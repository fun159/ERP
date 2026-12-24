package cn.weiyisoft.platform.domain.wms.dto.spuAttribute;

import cn.weiyisoft.platform.domain.wms.entity.SpuAttribute;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;


/**
* @author lai
* @date 2020-02-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SpuAttributeDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "属性定义id")
    private Long attributeDefId;

    @ApiModelProperty(value = "属性类型（0：文本，1：textarea，2：日期，3：金额，4：数字）")
    private Integer attributeType;

    @ApiModelProperty(value = "商品属性名")
    private String attributeName;

    @ApiModelProperty(value = "文本属性值")
    private String textValue;

    @ApiModelProperty(value = "日期属性值")
    private Timestamp datetimeValue;

    @ApiModelProperty(value = "金额属性值")
    private BigDecimal amountValue;

    @ApiModelProperty(value = "数字属性值")
    private Integer numberValue;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public SpuAttribute convertTo() {
        return  new SpuAttributeDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param spuAttribute
    * @return
    */
    public static SpuAttributeDto convertFrom(SpuAttribute spuAttribute) {

        SpuAttributeDto spuAttributeDto = new SpuAttributeDtoConvert().reverse().convert(spuAttribute);

        return spuAttributeDto;

    }


    private static class SpuAttributeDtoConvert extends  Converter<SpuAttributeDto, SpuAttribute> {


        @Override
        protected SpuAttribute doForward(SpuAttributeDto spuAttributeDto) {
            SpuAttribute spuAttribute = new SpuAttribute();
            BeanUtils.copyProperties(spuAttributeDto, spuAttribute);
            return spuAttribute;
        }

        @Override
        protected SpuAttributeDto doBackward(SpuAttribute spuAttribute) {
            SpuAttributeDto spuAttributeDto = new SpuAttributeDto();
            BeanUtils.copyProperties(spuAttribute, spuAttributeDto);
            return spuAttributeDto;
        }
    }
}