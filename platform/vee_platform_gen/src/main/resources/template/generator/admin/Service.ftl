package ${package}.domain.${moduleName}.service;

import ${package}.base.core.AbstractService;
import ${package}.base.core.parameter.PageParameter;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}Dto;
import ${package}.domain.${moduleName}.dto.${changeClassName}.${className}QueryDto;
import ${package}.domain.${moduleName}.entity.${className};
import ${package}.domain.${moduleName}.dao.${className}Mapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author ${author}
* @date ${date}
*/
@Slf4j
@Service
@Transactional
public class ${className}Service extends AbstractService<${className}> {
    @Autowired
    private ${className}Mapper ${changeClassName}Mapper;

    @Transactional(readOnly = true)
    public List<${className}Dto> list(${className}QueryDto ${changeClassName}QueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.${changeClassName}Mapper.list(${changeClassName}QueryDto);
    }

    @Transactional(readOnly = true)
    public List<${className}Dto> list(${className}QueryDto ${changeClassName}QueryDto) {
        return this.${changeClassName}Mapper.list(${changeClassName}QueryDto);
    }

    @Transactional(readOnly = true)
    public ${className}Dto ${changeClassName}Info(Long id) {
        ${className} ${changeClassName} = this.findById(id);
        return ${className}Dto.convertFrom(${changeClassName});
    }

}