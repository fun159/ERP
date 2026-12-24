package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundDto;
import cn.weiyisoft.platform.domain.wms.dto.outbound.OutboundQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.Outbound;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface OutboundMapper extends CommonMapper<Outbound> {

    List<OutboundDto> list(OutboundQueryDto outboundQueryDto);

}