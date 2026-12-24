package cn.weiyisoft.platform.rest;

import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.gen.entity.GenConfig;
import cn.weiyisoft.platform.domain.gen.service.GenConfigService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author jie
 * @date 2019-01-14
 */
@RestController
@RequestMapping("adminapi")
@Api(hidden = true, value = "GenConfigController", tags = "GenConfigController", description = "代码生成配置模块")
public class GenConfigController {

    @Autowired
    private GenConfigService genConfigService;

    /**
     * 查询生成器配置
     * @return
     */
    @GetMapping(value = "/genConfig")
    public Result<GenConfig> get(){
        GenConfig genConfig = genConfigService.find();
        return R.success(genConfig);
    }

    @PutMapping(value = "/genConfig")
    public Result<GenConfig> updateConfig(@Validated  GenConfig genConfig){


        this.genConfigService.update(genConfig);
        return R.success(genConfig);
    }
}
