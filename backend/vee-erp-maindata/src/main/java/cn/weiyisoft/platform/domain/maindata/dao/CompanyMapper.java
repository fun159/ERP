package cn.weiyisoft.platform.domain.maindata.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyQueryDto;
import  cn.weiyisoft.platform.domain.maindata.entity.Company;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2021-01-22
*/
@Mapper
public interface CompanyMapper extends CommonMapper<Company> {

    List<CompanyDto> list(CompanyQueryDto companyQueryDto);

}