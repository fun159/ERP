package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dto.config.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.entity.Config;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-20
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/config")
@Api(value = "ConfigController", tags = "ConfigController", description = "系统配置模块")
public class ConfigController {

    @Autowired
    private ConfigService configService;


    @AdminLog("查询系统配置")
    @GetMapping(value = "/configList")
    @ApiOperation("查询系统配置")
    @RequiresPermissions(value = {"ADMIN", "CONFIG_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<ConfigDto>> configList(
        @Validated PageParameter pageParameter,
        @Validated ConfigQueryDto configQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            configQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<ConfigDto> configPageInfo = new PageInfo<>(this.configService.list(configQueryDto, pageParameter));
        return R.success(configPageInfo);
    }


    @AdminLog("获取自定义商品属性")
    @GetMapping(value = "/getSpuAttributeConfigDto")
    @ApiOperation("获取自定义商品属性")
    public Result<List<SpuAttributeConfigDto>> getSpuAttributeConfigDto() {
        ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.SPU_ATTRIBUTE_COF, AdminSessionHolder.getTenantId());


        return R.success(Objects.isNull(configDto) ? Collections.emptyList() : configDto.getSpuAttributeConfigDtoList());
    }

    @AdminLog("获取个性化属性")
    @GetMapping(value = "/getSpecialConfigDto")
    @ApiOperation("获取个性化属性")
    public Result<SpecialConfigDto> getSpecialConfigDto() {
        ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.SPECIAL_CONF, AdminSessionHolder.getTenantId());

        return R.success(Objects.isNull(configDto) ? SpecialConfigDto.builder().build() : configDto.getSpecialConfigDto());
    }

    @AdminLog("获取商店配置")
    @GetMapping(value = "/getShopConfigDto")
    @ApiOperation("获取商店配置")
    public Result<ShopConfigDto> getShopConfigDto() {
        ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.SHOP_CONF, AdminSessionHolder.getTenantId());

        return R.success(Objects.isNull(configDto) ? ShopConfigDto.builder().build() : configDto.getShopConfigDto());
    }


    @AdminLog("新增系统配置")
    @PostMapping(value = "/add")
    @ApiOperation("新增系统配置")
    @RequiresPermissions(value = {"ADMIN", "CONFIG_ADD"}, logical = Logical.OR)
    public Result<Long> create(@Validated @RequestBody ConfigEditDto configEditDto){
        if (Objects.nonNull(configEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Config config = configEditDto.convertTo();
        config.setCreateTime(MyDateUtil.currentTimestamp());
        config.setCreateUserName(AdminSessionHolder.getUserName());
        if (Objects.isNull(config.getTenantId())) {
            config.setTenantId(AdminSessionHolder.getTenantId());
        }

        this.configService.save(config);

        return R.success(config.getId());
    }

    @AdminLog("修改系统配置")
    @PutMapping(value = "/edit")
    @ApiOperation("修改系统配置")
    @RequiresPermissions(value = {"ADMIN", "CONFIG_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody ConfigEditDto configEditDto){
        if (Objects.isNull(configEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Config config = configEditDto.convertTo();
        config.setUpdateTime(MyDateUtil.currentTimestamp());
        config.setUpdateUserName(AdminSessionHolder.getUserName());
        configService.update(config);
        return R.success();
    }

    @AdminLog("批量删除系统配置")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除系统配置")
    @RequiresPermissions(value = {"ADMIN", "CONFIG_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        configService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除系统配置")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除系统配置")
    @RequiresPermissions(value = {"ADMIN", "CONFIG_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "系统配置id", required = true, example = "1") @NotNull(message = "系统配置id不允许为空") @RequestParam Long id){
        configService.deleteById(id);
        return R.success();
    }
}