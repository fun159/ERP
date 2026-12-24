package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.sys.dao.FeebackMapper;
import cn.weiyisoft.platform.domain.sys.dto.FeebackDto;
import cn.weiyisoft.platform.domain.sys.entity.Feeback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2019-11-06
*/
@Slf4j
@Service
@Transactional
public class FeebackService extends AbstractService<Feeback> {
    @Autowired
    private FeebackMapper feebackMapper;

    @Transactional(readOnly = true)
    public List<FeebackDto> list(Map<String, Object> parameters) {

        return feebackMapper.list(parameters);
    }

    public List<FeebackDto> findMyFeeback(Long userId) {
        return this.feebackMapper.findMyFeeback(userId);
    }
}