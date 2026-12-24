package cn.weiyisoft.platform.domain.sys.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.app.AppDto;
import cn.weiyisoft.platform.domain.sys.dto.app.AppQueryDto;
import  cn.weiyisoft.platform.domain.sys.entity.App;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-02-25
*/
@Mapper
public interface AppMapper extends CommonMapper<App> {

    List<AppDto> list(AppQueryDto appQueryDto);

}