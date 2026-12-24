package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogDto;
import cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog.CapitalAccountLogQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @author lai
* @date 2020-02-19
*/
@Mapper
public interface CapitalAccountLogMapper extends CommonMapper<CapitalAccountLog> {

    List<CapitalAccountLogDto> list(CapitalAccountLogQueryDto capitalAccountLogQueryDto);

}