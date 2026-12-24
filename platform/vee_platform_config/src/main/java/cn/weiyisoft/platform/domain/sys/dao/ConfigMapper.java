package cn.weiyisoft.platform.domain.sys.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.dto.config.SpuAttributeConfigDto;
import  cn.weiyisoft.platform.domain.sys.entity.Config;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-20
*/
@Mapper
public interface ConfigMapper extends CommonMapper<Config> {

    List<ConfigDto> list(ConfigQueryDto configQueryDto);

    @Select("select * from sys_config where config_key = #{configKey} and tenant_id = #{tenantId}")
    ConfigDto findByConfigKeyAndTenant(@Param("configKey") String configKey, @Param("tenantId") Long tenantId);



    @Select("select * from sys_config where config_key = #{configKey} and app_code = #{appCode}")
    ConfigDto findByConfigKeyAndAppCode(@Param("configKey") String configKey, @Param("appCode") String appCode);
}