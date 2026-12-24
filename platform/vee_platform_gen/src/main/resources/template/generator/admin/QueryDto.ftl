package ${package}.domain.${moduleName}.dto.${changeClassName};

import ${package}.domain.${moduleName}.entity.${className};
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
<#if hasTimestamp>
import java.sql.Timestamp;
</#if>
<#if hasBigDecimal>
import java.math.BigDecimal;
</#if>
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author ${author}
* @date ${date}
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ${className}QueryDto implements Serializable {
<#if columns??>
    <#list columns as column>

    <#if column.changeColumnName != 'id'>
    <#if column.originColumnComment != ''>
    @ApiModelProperty(value = "${column.originColumnComment}<#if column.columnType == 'Timestamp'>(格式：yyyy-MM-dd HH:mm:ss)</#if>")
    </#if>
    private ${column.columnType} ${column.changeColumnName};
    </#if>
    </#list>
</#if>

    /**
    * 实体转dto
    *
    * @return
    */
    public ${className} convertTo() {
        return  new ${className}QueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param ${changeClassName}
    * @return
    */
    public static ${className}QueryDto convertFrom(${className} ${changeClassName}) {

        ${className}QueryDto ${changeClassName}QueryDto = new ${className}QueryDtoConvert().reverse().convert(${changeClassName});

        return ${changeClassName}QueryDto;

    }


    private static class ${className}QueryDtoConvert extends  Converter<${className}QueryDto, ${className}> {


        @Override
        protected ${className} doForward(${className}QueryDto ${changeClassName}QueryDto) {
            ${className} ${changeClassName} = new ${className}();
            BeanUtils.copyProperties(${changeClassName}QueryDto, ${changeClassName});
            return ${changeClassName};
        }

        @Override
        protected ${className}QueryDto doBackward(${className} ${changeClassName}) {
            ${className}QueryDto ${changeClassName}QueryDto = new ${className}QueryDto();
            BeanUtils.copyProperties(${changeClassName}, ${changeClassName}QueryDto);
            return ${changeClassName}QueryDto;
        }
    }
}