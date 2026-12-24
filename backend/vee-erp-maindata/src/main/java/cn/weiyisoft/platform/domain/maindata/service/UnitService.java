package cn.weiyisoft.platform.domain.maindata.service;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.maindata.dao.UnitMapper;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Service
@Transactional
public class UnitService extends AbstractService<Unit> {
    @Autowired
    private UnitMapper unitMapper;

    @Transactional(readOnly = true)
    public List<UnitDto> list(UnitQueryDto unitQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.unitMapper.list(unitQueryDto);
    }

    @Transactional(readOnly = true)
    public List<UnitDto> list(UnitQueryDto unitQueryDto) {
        return this.unitMapper.list(unitQueryDto);
    }

    public void batchCreate(List<String> goodsUnitList, Long tenantId) {
        this.deleteByTenantId(tenantId);
        List<Unit> goodsUnits = goodsUnitList.stream()
                .filter(StringUtils::isNoneBlank)
                .map(item -> {
                    Unit goodsUnit = new Unit();
                    goodsUnit.setTenantId(tenantId);
                    goodsUnit.setFullPinyin(PinyinUtil.getPinYin(item));
                    goodsUnit.setFirstPinyin(PinyinUtil.getAllFirstLetter(item));
                    goodsUnit.setName(item);
                    goodsUnit.setIsDeleted(0);
                    goodsUnit.setCreateTime(MyDateUtil.currentTimestamp());
                    return goodsUnit;
                }).collect(Collectors.toList());

        this.save(goodsUnits);


    }

    private void deleteByTenantId(Long tenantId) {
        this.unitMapper.deleteByTenantId(tenantId);

    }
}