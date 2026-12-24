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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SpuAttributeEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

//    @NotNull(message = "属性定义id不允许为空")
//    @ApiModelProperty(value = "属性定义id", required = true)
//    private Long attributeDefId;

    @ApiModelProperty(value = "属性类型（0：文本，1：textarea，2：日期，3：金额，4：数字）")
    private Integer attributeType;

    @NotBlank(message = "商品属性名不允许为空")
    @ApiModelProperty(value = "商品属性名", required = true)
    private String attributeName;

    @ApiModelProperty(value = "文本属性值")
    private String textValue;

    @ApiModelProperty(value = "日期属性值")
    private Timestamp datetimeValue;

    @ApiModelProperty(value = "金额属性值")
    private BigDecimal amountValue;

    @ApiModelProperty(value = "数字属性值")
    private Integer numberValue;


    /**
    * 实体转dto
    *
    * @return
    */
    public SpuAttribute convertTo() {
        return  new SpuAttributeEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param spuAttribute
    * @return
    */
    public static SpuAttributeEditDto convertFrom(SpuAttribute spuAttribute) {

        SpuAttributeEditDto spuAttributeEditDto = new SpuAttributeEditDtoConvert().reverse().convert(spuAttribute);

        return spuAttributeEditDto;

    }


    private static class SpuAttributeEditDtoConvert extends  Converter<SpuAttributeEditDto, SpuAttribute> {


        @Override
        protected SpuAttribute doForward(SpuAttributeEditDto spuAttributeEditDto) {
            SpuAttribute spuAttribute = new SpuAttribute();
            BeanUtils.copyProperties(spuAttributeEditDto, spuAttribute);
            return spuAttribute;
        }

        @Override
        protected SpuAttributeEditDto doBackward(SpuAttribute spuAttribute) {
            SpuAttributeEditDto spuAttributeEditDto = new SpuAttributeEditDto();
            BeanUtils.copyProperties(spuAttribute, spuAttributeEditDto);
            return spuAttributeEditDto;
        }
    }
}