<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd">

<mapper namespace="${package}.domain.${moduleName}.dao.${className}Mapper">

    <select id="list" resultType="${package}.domain.${moduleName}.dto.${changeClassName}.${className}Dto">
        select
        t.*
        from ${tableName} t
        WHERE 1=1
        <#if isDel>
        AND t.is_deleted = 0
        </#if>
        <#if hasTenant>
        <if test="@java.util.Objects@nonNull(tenantId)">
            AND t.tenant_id = <#noparse>#{</#noparse>tenantId<#noparse>}</#noparse>
        </if>
        </#if>

        <#if adminQueryColumns??>
            <#list adminQueryColumns as column>
                <#if column.columnType == 'String'>
        <if test="@org.apache.commons.lang3.StringUtils@isNotBlank(${column.changeColumnName})">
          <#if column.columnQuery?? && column.columnQuery == '1'>
            AND t.${column.columnName} LIKE concat('%',<#noparse>#{</#noparse>${column.changeColumnName}<#noparse>}</#noparse>,'%')
          <#else>
            AND t.${column.columnName}  = <#noparse>#{</#noparse>${column.changeColumnName}<#noparse>}</#noparse>
          </#if>
        </if>
                <#else >
        <if test="@java.util.Objects@nonNull(${column.changeColumnName})">
                    <#if column.columnType == 'Timestamp' || column.columnType == 'Date'>
            AND date_format(t.${column.columnName},'%Y-%m-%d') = <#noparse>#{</#noparse>${column.changeColumnName}<#noparse>}</#noparse>
                    <#else>
            AND t.${column.columnName}  = <#noparse>#{</#noparse>${column.changeColumnName}<#noparse>}</#noparse>
                    </#if>
        </if>
                </#if>
            </#list>
        </#if>

    </select>

</mapper>