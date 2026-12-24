package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.sys.dao.DictDetailMapper;
import cn.weiyisoft.platform.domain.sys.dto.DictDetailDto;
import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author lai
* @date 2019-06-14
*/
@Transactional
@Service
public class DictDetailService extends AbstractService<DictDetail> {
    @Autowired
    private DictDetailMapper dictDetailMapper;

    public List<DictDetailDto> findDictDetailDtos(String name) {

        return this.dictDetailMapper.findDictDetailDtos(name);
    }

    public void deleteByDictId(Long dictId) {
        this.dictDetailMapper.deleteByDictId(dictId);

    }

    public DictDetail findMaxValueByDictId(Long dictId) {
        return this.dictDetailMapper.findMaxValueByDictId(dictId);

    }
}