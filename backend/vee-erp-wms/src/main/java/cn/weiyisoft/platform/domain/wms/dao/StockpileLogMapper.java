package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpileLog.StockpileLogQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.StockpileLog;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-26
*/
@Mapper
public interface StockpileLogMapper extends CommonMapper<StockpileLog> {

    List<StockpileLogDto> list(StockpileLogQueryDto stockpileLogQueryDto);

}