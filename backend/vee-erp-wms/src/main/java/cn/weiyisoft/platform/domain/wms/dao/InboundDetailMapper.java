package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailDto;
import cn.weiyisoft.platform.domain.wms.dto.inboundDetail.InboundDetailQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.InboundDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface InboundDetailMapper extends CommonMapper<InboundDetail> {

    List<InboundDetailDto> list(InboundDetailQueryDto inboundDetailQueryDto);

}