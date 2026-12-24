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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author ${author}
* @date ${date}
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ${className}EditDto implements Serializable {
<#if columns??>
    <#list columns as column>
<#if column.changeColumnName != 'createTime' && column.changeColumnName != 'updateTime'
    && column.changeColumnName != 'createUserName'  && column.changeColumnName != 'updateUserName'
    && column.changeColumnName != 'tenantId' && column.changeColumnName != 'deptId'
    && column.changeColumnName != 'firstPinyin' && column.changeColumnName != 'fullPinyin' >
  <#if column.columnCheck == 'true'>
    <#if column.columnType == 'String'>
    @NotBlank(message = "${column.columnComment}不允许为空")
    <#else>
    @NotNull(message = "${column.columnComment}不允许为空")
    </#if>
  </#if>
    <#if column.originColumnComment != ''>
    <#if column.columnKey = 'PRI'>
    @ApiModelProperty(value = "${tableNameCn}${column.originColumnComment}")
    <#else >
    @ApiModelProperty(value = "${column.originColumnComment}<#if column.columnType == 'Timestamp'>(格式：yyyy-MM-dd HH:mm:ss)</#if>"<#if column.columnCheck == 'true'>, required = true</#if>)
    </#if>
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
        return  new ${className}EditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param ${changeClassName}
    * @return
    */
    public static ${className}EditDto convertFrom(${className} ${changeClassName}) {

        ${className}EditDto ${changeClassName}EditDto = new ${className}EditDtoConvert().reverse().convert(${changeClassName});

        return ${changeClassName}EditDto;

    }


    private static class ${className}EditDtoConvert extends  Converter<${className}EditDto, ${className}> {


        @Override
        protected ${className} doForward(${className}EditDto ${changeClassName}EditDto) {
            ${className} ${changeClassName} = new ${className}();
            BeanUtils.copyProperties(${changeClassName}EditDto, ${changeClassName});
            return ${changeClassName};
        }

        @Override
        protected ${className}EditDto doBackward(${className} ${changeClassName}) {
            ${className}EditDto ${changeClassName}EditDto = new ${className}EditDto();
            BeanUtils.copyProperties(${changeClassName}, ${changeClassName}EditDto);
            return ${changeClassName}EditDto;
        }
    }
}