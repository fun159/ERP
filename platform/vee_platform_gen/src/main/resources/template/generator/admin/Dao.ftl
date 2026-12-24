package ${package}.domain.${moduleName}.dao;

import  ${package}.base.core.CommonMapper;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}Dto;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}QueryDto;
import  ${package}.domain.${moduleName}.entity.${className};
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author ${author}
* @date ${date}
*/
@Mapper
public interface ${className}Mapper extends CommonMapper<${className}> {

    List<${className}Dto> list(${className}QueryDto ${changeClassName}QueryDto);

}