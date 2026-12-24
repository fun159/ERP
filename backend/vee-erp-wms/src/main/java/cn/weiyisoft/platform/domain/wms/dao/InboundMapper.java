package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundDto;
import cn.weiyisoft.platform.domain.wms.dto.inbound.InboundQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.Inbound;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface InboundMapper extends CommonMapper<Inbound> {

    List<InboundDto> list(InboundQueryDto inboundQueryDto);

}