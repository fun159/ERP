package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dto.app.AppEditDto;
import cn.weiyisoft.platform.domain.sys.dto.app.AppQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.app.AppDto;
import cn.weiyisoft.platform.domain.sys.entity.App;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-25
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/app")
@Api(value = "AppController", tags = "AppController", description = "应用模块")
public class AppController {

    @Autowired
    private AppService appService;


    @AdminLog("查询应用")
    @GetMapping(value = "/appList")
    @ApiOperation("查询应用")
    @RequiresPermissions(value = {"ADMIN", "APP_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AppDto>> appList(
        @Validated PageParameter pageParameter,
        @Validated AppQueryDto appQueryDto
    ) {

        PageInfo<AppDto> appPageInfo = new PageInfo<>(this.appService.list(appQueryDto, pageParameter));
        return R.success(appPageInfo);
    }

    @AdminLog("新增应用")
    @PostMapping(value = "/add")
    @ApiOperation("新增应用")
    @RequiresPermissions(value = {"ADMIN", "APP_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody AppEditDto appEditDto){
        if (Objects.nonNull(appEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        App app = appEditDto.convertTo();
        app.setCreateTime(MyDateUtil.currentTimestamp());
        app.setCreateUserName(AdminSessionHolder.getUserName());

        this.appService.save(app);

        return R.success();
    }

    @AdminLog("修改应用")
    @PutMapping(value = "/edit")
    @ApiOperation("修改应用")
    @RequiresPermissions(value = {"ADMIN", "APP_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody AppEditDto appEditDto){
        if (Objects.isNull(appEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        App app = appEditDto.convertTo();
        app.setUpdateTime(MyDateUtil.currentTimestamp());
        app.setUpdateUserName(AdminSessionHolder.getUserName());
        appService.update(app);
        return R.success();
    }

    @AdminLog("批量删除应用")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除应用")
    @RequiresPermissions(value = {"ADMIN", "APP_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        appService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除应用")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除应用")
    @RequiresPermissions(value = {"ADMIN", "APP_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "应用id", required = true, example = "1") @NotNull(message = "应用id不允许为空") @RequestParam Long id){
        appService.deleteById(id);
        return R.success();
    }
}