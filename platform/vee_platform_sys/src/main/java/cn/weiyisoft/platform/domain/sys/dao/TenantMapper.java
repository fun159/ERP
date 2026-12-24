package cn.weiyisoft.platform.domain.sys.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.tenant.CentreReportTenantDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantDto;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2020-02-17
*/
@Mapper
public interface TenantMapper extends CommonMapper<Tenant> {

    List<TenantDto> list(TenantQueryDto tenantQueryDto);


    @Select("SELECT COUNT(1)  FROM sys_tenant WHERE is_delete=0")
    Integer tenantCount();

    List<CentreReportTenantDto> monthlyTenantQuantity();




    CentreReportTenantDto tenantCountMonth(@Param("date") String  date);

}