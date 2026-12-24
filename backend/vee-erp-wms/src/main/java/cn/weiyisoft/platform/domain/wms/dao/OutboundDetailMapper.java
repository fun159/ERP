package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.outboundDetail.OutboundDetailQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.OutboundDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface OutboundDetailMapper extends CommonMapper<OutboundDetail> {

    List<OutboundDetailDto> list(OutboundDetailQueryDto outboundDetailQueryDto);

}