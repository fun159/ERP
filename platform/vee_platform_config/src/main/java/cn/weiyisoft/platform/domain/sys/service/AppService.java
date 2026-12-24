package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.config.cache.CacheExpire;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.sys.dto.app.AppDto;
import cn.weiyisoft.platform.domain.sys.dto.app.AppQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.App;
import cn.weiyisoft.platform.domain.sys.dao.AppMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.beans.Transient;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-25
*/
@Slf4j
@Service
@Transactional
public class AppService extends AbstractService<App> {
    @Autowired
    private AppMapper appMapper;

    @Transactional(readOnly = true)
    public List<AppDto> list(AppQueryDto appQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.appMapper.list(appQueryDto);
    }

    @Transactional(readOnly = true)
    public List<AppDto> list(AppQueryDto appQueryDto) {
        return this.appMapper.list(appQueryDto);
    }


    @Cacheable("sysApp")
    @CacheExpire(expire = 3000)
    @Transactional(readOnly = true)
    public App findByCode(String appCode) {
        App app = this.findBy("appCode", appCode);
        if (Objects.equals(app.getStatus(), 0)) {
            throw new BusException("您好，应用已禁用，请联系管理员");
        }


        return app;

    }
}