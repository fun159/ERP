package cn.weiyisoft.platform.domain.cms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerDto;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerQueryDto;
import cn.weiyisoft.platform.domain.cms.entity.Banner;
import cn.weiyisoft.platform.domain.cms.dao.BannerMapper;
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
* @date 2020-03-07
*/
@Slf4j
@Service
@Transactional
public class BannerService extends AbstractService<Banner> {
    @Autowired
    private BannerMapper bannerMapper;

    @Transactional(readOnly = true)
    public List<BannerDto> list(BannerQueryDto bannerQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.bannerMapper.list(bannerQueryDto);
    }

    @Transactional(readOnly = true)
    public List<BannerDto> list(BannerQueryDto bannerQueryDto) {
        return this.bannerMapper.list(bannerQueryDto);
    }

    @Transactional(readOnly = true)
    public BannerDto bannerInfo(Long id) {
        Banner banner = this.findById(id);
        return BannerDto.convertFrom(banner);
    }

}