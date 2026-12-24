package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.OutboundDetail;
import cn.weiyisoft.platform.domain.wms.dao.OutboundDetailMapper;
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
public class OutboundDetailService extends AbstractService<OutboundDetail> {
    @Autowired
    private OutboundDetailMapper outboundDetailMapper;

    @Transactional(readOnly = true)
    public List<OutboundDetailDto> list(OutboundDetailQueryDto outboundDetailQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.outboundDetailMapper.list(outboundDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public List<OutboundDetailDto> list(OutboundDetailQueryDto outboundDetailQueryDto) {
        return this.outboundDetailMapper.list(outboundDetailQueryDto);
    }

    @Transactional(readOnly = true)
    public OutboundDetailDto outboundDetailInfo(Long id) {
        OutboundDetail outboundDetail = this.findById(id);
        return OutboundDetailDto.convertFrom(outboundDetail);
    }

}