package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.sys.dao.DictMapper;
import cn.weiyisoft.platform.domain.sys.dto.DictDto;
import cn.weiyisoft.platform.domain.sys.entity.Dict;
import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2019-06-14
*/
@Transactional
@Service
public class DictService extends AbstractService<Dict> {
    @Autowired
    private DictMapper dictMapper;
    @Autowired
    private DictDetailService dictDetailService;


    public List<DictDto> findDictDtos(String name, String remark, Long tenantId) {
        return dictMapper.findDictDtos(name, remark, tenantId);
    }

    public void deleteDictAndDetail(Long id) {
        this.dictDetailService.deleteByDictId(id);

        this.deleteById(id);
    }

    public DictDetail create(String dictName, String label) {

        Dict dict = this.findBy("name", dictName);
        if (Objects.isNull(dict)) {
            dict = new Dict();
            dict.setName(dictName);
            dict.setRemark(dictName);
            this.save(dict);
        }

        DictDetail dictDetail = this.dictDetailService.findMaxValueByDictId(dict.getId());
        if (Objects.isNull(dictDetail)) {
            dictDetail = new DictDetail();
            dictDetail.setDictId(dict.getId());
            dictDetail.setLabel(label);
            dictDetail.setValue(1+"");
            dictDetail.setSortBy(1);
            this.dictDetailService.save(dictDetail);

            return dictDetail;
        } else {
            String value = dictDetail.getValue();
            Integer newVal = Integer.parseInt(value) + 1;
            DictDetail newDetail = new DictDetail();
            newDetail.setValue(newVal + "");
            newDetail.setLabel(label);
            newDetail.setSortBy(newVal);
            newDetail.setDictId(dict.getId());
            this.dictDetailService.save(newDetail);
            return newDetail;
        }


    }
}