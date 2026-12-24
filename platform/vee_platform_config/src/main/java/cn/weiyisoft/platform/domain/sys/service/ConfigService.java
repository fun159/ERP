package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigQueryDto;
import cn.weiyisoft.platform.domain.sys.dto.config.SpuAttributeConfigDto;
import cn.weiyisoft.platform.domain.sys.entity.Config;
import cn.weiyisoft.platform.domain.sys.dao.ConfigMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-02-20
*/
@Slf4j
@Service
@Transactional
public class ConfigService extends AbstractService<Config> {
    @Autowired
    private ConfigMapper configMapper;

    @Transactional(readOnly = true)
    public List<ConfigDto> list(ConfigQueryDto configQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.configMapper.list(configQueryDto);
    }

    @Transactional(readOnly = true)
    public List<ConfigDto> list(ConfigQueryDto configQueryDto) {
        return this.configMapper.list(configQueryDto);
    }

    /**
     * 获取某个商户的某一个参数配置
     *
     * @param configKeyConst
     * @param tenantId
     * @return
     */
    public ConfigDto findByConfigKeyAndTenant(ConfigKeyConst configKeyConst, Long tenantId) {
        return this.configMapper.findByConfigKeyAndTenant(configKeyConst.name(), tenantId);
    }

    /**
     * 获取某个应用的某一个参数配置
     *
     * @param configKeyConst
     * @param appCode
     * @return
     */
    public ConfigDto findByConfigKeyAndAppCode(ConfigKeyConst configKeyConst, String appCode) {
        return this.configMapper.findByConfigKeyAndAppCode(configKeyConst.name(), appCode);
    }

}