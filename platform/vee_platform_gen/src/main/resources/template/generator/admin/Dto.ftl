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
public class ${className}Dto implements Serializable {
<#if columns??>
    <#list columns as column>

    <#if column.originColumnComment != ''>
    <#if column.columnKey = 'PRI'>
    @ApiModelProperty(value = "${tableNameCn}${column.originColumnComment}")
    <#else >
    @ApiModelProperty(value = "${column.originColumnComment}<#if column.columnType == 'Timestamp'>(格式：yyyy-MM-dd HH:mm:ss)</#if>")
    </#if>
    </#if>
    private ${column.columnType} ${column.changeColumnName};
    </#list>
</#if>

    /**
    * 实体转dto
    *
    * @return
    */
    public ${className} convertTo() {
        return  new ${className}DtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param ${changeClassName}
    * @return
    */
    public static ${className}Dto convertFrom(${className} ${changeClassName}) {

        ${className}Dto ${changeClassName}Dto = new ${className}DtoConvert().reverse().convert(${changeClassName});

        return ${changeClassName}Dto;

    }


    private static class ${className}DtoConvert extends  Converter<${className}Dto, ${className}> {


        @Override
        protected ${className} doForward(${className}Dto ${changeClassName}Dto) {
            ${className} ${changeClassName} = new ${className}();
            BeanUtils.copyProperties(${changeClassName}Dto, ${changeClassName});
            return ${changeClassName};
        }

        @Override
        protected ${className}Dto doBackward(${className} ${changeClassName}) {
            ${className}Dto ${changeClassName}Dto = new ${className}Dto();
            BeanUtils.copyProperties(${changeClassName}, ${changeClassName}Dto);
            return ${changeClassName}Dto;
        }
    }
}