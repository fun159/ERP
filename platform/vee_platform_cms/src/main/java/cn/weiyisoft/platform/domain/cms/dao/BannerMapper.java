package cn.weiyisoft.platform.domain.cms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerDto;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerQueryDto;
import  cn.weiyisoft.platform.domain.cms.entity.Banner;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-07
*/
@Mapper
public interface BannerMapper extends CommonMapper<Banner> {

    List<BannerDto> list(BannerQueryDto bannerQueryDto);

}