package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.base.util.ParameterUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import cn.weiyisoft.platform.base.core.result.R;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.AdminLogDto;
import cn.weiyisoft.platform.domain.sys.entity.AdminLog;
import cn.weiyisoft.platform.domain.sys.service.AdminLogService;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.BeanUtils;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;

import java.util.stream.Collectors;

/**
* @author lai
* @date 2019-06-25
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/adminLog")
@Api(value = "AdminLogController", tags = "AdminLogController", description = "adminLog模块")
public class AdminLogController {

    @Autowired
    private AdminLogService adminLogService;


    @GetMapping(value = "/adminLogList")
    @ApiOperation("查询adminLog")
    @RequiresPermissions(value = {"ADMIN", "ADMINLOG_ALL", "ADMINLOG_SELECT"}, logical = Logical.OR)
    public Result<Page<AdminLogDto>> getAdminLogs(@Validated AdminLogDto dto, @Validated PageParameter pageParameter){
        PageHelper.startPage(ParameterUtil.getPage(pageParameter), ParameterUtil.getSize(pageParameter), ParameterUtil.getSort(pageParameter));

        PageInfo<AdminLog> adminLogPageInfo = new PageInfo<>(this.adminLogService.findByExample(dto.convertTo()));
        Page<AdminLogDto> adminLogDtoPage = new Page<>();
        BeanUtils.copyProperties(adminLogPageInfo, adminLogDtoPage);
        adminLogDtoPage.setList(adminLogPageInfo.getList().stream().map(AdminLogDto::convertFrom).collect(Collectors.toList()));

        return R.success(adminLogDtoPage);
    }

    @GetMapping(value = "/selfLogList")
    @ApiOperation("查询当前用户adminLog")
    public Result<Page<AdminLogDto>> selfLogList(@Validated PageParameter pageParameter){
        PageHelper.startPage(ParameterUtil.getPage(pageParameter), ParameterUtil.getSize(pageParameter), ParameterUtil.getSort(pageParameter));

        AdminLog adminLog = new AdminLog();

        adminLog.setCreateUserName(AdminSessionHolder.getUserName());
        PageInfo<AdminLog> adminLogPageInfo = new PageInfo<>(this.adminLogService.findByExample(adminLog));
        Page<AdminLogDto> adminLogDtoPage = new Page<>();
        BeanUtils.copyProperties(adminLogPageInfo, adminLogDtoPage);
        adminLogDtoPage.setList(adminLogPageInfo.getList().stream().map(AdminLogDto::convertFrom).collect(Collectors.toList()));

        return R.success(adminLogDtoPage);
    }

}