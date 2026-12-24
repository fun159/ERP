package cn.weiyisoft.platform.domain.gen.service;

import cn.weiyisoft.platform.domain.gen.dao.GenConfigMapper;
import cn.weiyisoft.platform.domain.gen.entity.GenConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * @author jie
 * @date 2019-01-14
 */
@Transactional
@Service
public class GenConfigService {

    @Autowired
    private GenConfigMapper genConfigMapper;

    @Transactional(readOnly = true)
    public GenConfig find() {
        GenConfig genConfig = genConfigMapper.selectByPrimaryKey(1L);
        return Objects.isNull(genConfig) ? new GenConfig() : genConfig;


    }

    public GenConfig update(GenConfig genConfig) {

        if (genConfig.getId() == null) {
            this.genConfigMapper.insert(genConfig);
        } else {
            this.genConfigMapper.updateByPrimaryKeySelective(genConfig);
        }

        return genConfig;
    }
}
