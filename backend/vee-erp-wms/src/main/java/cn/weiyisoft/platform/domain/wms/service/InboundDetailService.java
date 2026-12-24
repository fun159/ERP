package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.InboundDetail;
import cn.weiyisoft.platform.domain.wms.dao.InboundDetailMapper;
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
* @date 2020-03-06
*/
@Slf4j
@Service
@Transactional
public class InboundDetailService extends AbstractService<InboundDetail> {
    @Autowired
    private InboundDetailMapper inboundDetailMapper;

    @Transactional(readOnly = true)
    public List<InboundDetailDto> list(InboundDetailQueryDto inboundDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.inboundDetailMapper.list(inboundDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<InboundDetailDto> list(InboundDetailQueryDto inboundDetailQueryDto) {
        return this.inboundDetailMapper.list(inboundDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public InboundDetailDto inboundDetailInfo(Long id) {
        InboundDetail inboundDetail = this.findById(id);
        return InboundDetailDto.convertFrom(inboundDetail);
    }

}