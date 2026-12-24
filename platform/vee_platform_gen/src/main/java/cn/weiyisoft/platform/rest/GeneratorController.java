package cn.weiyisoft.platform.rest;


import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.util.PageUtil;
import cn.weiyisoft.platform.domain.cache.dao.RedisRepository;
import cn.weiyisoft.platform.domain.gen.dto.vo.ColumnInfo;
import cn.weiyisoft.platform.domain.gen.dto.vo.GenFlag;
import cn.weiyisoft.platform.domain.gen.service.GenConfigService;
import cn.weiyisoft.platform.domain.gen.service.GeneratorService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.swagger.annotations.Api;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.repository.support.RedisRepositoryFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * @author jie
 * @date 2019-01-02
 */
@RestController
@RequestMapping("adminapi")
@Api(hidden = true, value = "GeneratorController", tags = "GeneratorController", description = "代码生成模块")
public class GeneratorController {

    @Autowired
    private GeneratorService generatorService;

    @Autowired
    private GenConfigService genConfigService;


    @Autowired
    private RedisRepository redisRepository;

    @Value("${system.name}")
    private String sysName;




//    @Value("${generator.enabled}")
//    private Boolean generatorEnabled;

    /**
     * 查询数据库元数据
     * @param name
     * @param page
     * @param size
     * @return
     */
    @GetMapping(value = "/generator/tables")
    public Result<Object> getTables(@RequestParam(defaultValue = "") String name,
                                    @RequestParam(defaultValue = "1")Integer page,
                                    @RequestParam(defaultValue = "10")Integer size){
        int[] startEnd = PageUtil.transToStartEnd(page, size);

        Object tables = generatorService.getTables(name, startEnd);
        return R.success(tables);
    }

    /**
     * 查询表内元数据
     * @param tableName
     * @return
     */
    @GetMapping(value = "/generator/columns")
    public Result<Object> getColumns(@RequestParam String tableName){
        List<ColumnInfo> columnInfos = this.redisRepository.get(String.join(":", sysName, tableName));

        if (CollectionUtils.isNotEmpty(columnInfos)) {
            return R.success(PageUtil.toPage(columnInfos, columnInfos.size()));
        }
        return R.success(generatorService.getColumns(tableName));
    }

    /**
     * 清除缓存
     *
     * @param tableName
     * @return
     */
    @PostMapping(value = "/generator/refresh")
    public Result<String> refresh(@RequestParam String tableName) {
        // 清除缓存
        this.redisRepository.remove(String.join(":", sysName, tableName));

        return R.success();
    }
    /**
     * 生成代码
     *
     * @param columnInfoStr
     * @return
     */
    @PostMapping(value = "/generator/genCode")
    public Result<Object> genCode(@RequestParam String columnInfoStr, @RequestParam String tableName, GenFlag genFlag) {

        List<ColumnInfo> columnInfos = new Gson().fromJson(columnInfoStr, new TypeToken<List<ColumnInfo>>() {}.getType());
        generatorService.generator(columnInfos, genConfigService.find(), tableName, genFlag);

        // 更新缓存
        this.redisRepository.set(String.join(":", sysName, tableName), columnInfos);

        return R.success();
    }
}
