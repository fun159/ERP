package cn.weiyisoft.platform.cms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.cms.entity.Banner;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerDto;
import cn.weiyisoft.platform.domain.cms.dto.banner.BannerQueryDto;
import cn.weiyisoft.platform.domain.cms.service.BannerService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Slf4j
public class BannerServiceTest extends BaseTest {
    @Autowired
    private BannerService bannerService;

    @Test
    public void testFindAll() {
        List<Banner> all = this.bannerService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        BannerQueryDto bannerQueryDto = BannerQueryDto.builder().build();
        List<BannerDto> all = this.bannerService.list(bannerQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }

}
