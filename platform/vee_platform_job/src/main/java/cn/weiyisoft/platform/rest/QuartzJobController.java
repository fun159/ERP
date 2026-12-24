package cn.weiyisoft.platform.rest;

import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.QuartzJob;
import cn.weiyisoft.platform.sys.service.QuartzJobService;
import cn.weiyisoft.platform.sys.service.dto.JobQueryCriteria;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author Zheng Jie
 * @date 2019-01-07
 */
@Slf4j
@RestController
@Api(tags = "系统:定时任务管理")
@RequestMapping("/adminapi/jobs")
public class QuartzJobController {

    private static final String ENTITY_NAME = "quartzJob";

    private final QuartzJobService quartzJobService;

    public QuartzJobController(QuartzJobService quartzJobService) {
        this.quartzJobService = quartzJobService;
    }

    @ApiOperation("查询定时任务")
    @GetMapping
    @RequiresPermissions(value = {"ADMIN", "JOB_SELECT"}, logical = Logical.OR)
    public Result<Object> getJobs(JobQueryCriteria criteria, Pageable pageable){
        Object o = quartzJobService.queryAll(criteria, pageable);
        return R.success(o);
    }

    @ApiOperation("导出任务数据")
    @GetMapping(value = "/download")
    @RequiresPermissions(value = {"ADMIN", "JOB_SELECT"}, logical = Logical.OR)
    public void download(HttpServletResponse response, JobQueryCriteria criteria) throws IOException {
        quartzJobService.download(quartzJobService.queryAll(criteria), response);
    }

    @ApiOperation("导出日志数据")
    @GetMapping(value = "/download/log")
    @RequiresPermissions(value = {"ADMIN", "JOB_SELECT"}, logical = Logical.OR)
    public void downloadLog(HttpServletResponse response, JobQueryCriteria criteria) throws IOException {
        quartzJobService.downloadLog(quartzJobService.queryAllLog(criteria), response);
    }

    @ApiOperation("查询任务执行日志")
    @GetMapping(value = "/logs")
    @RequiresPermissions(value = {"ADMIN", "JOB_SELECT"}, logical = Logical.OR)
    public Result<Object> getJobLogs(JobQueryCriteria criteria, Pageable pageable){
        return R.success(quartzJobService.queryAllLog(criteria,pageable));
    }

    @ApiOperation("新增定时任务")
    @PostMapping
    @RequiresPermissions(value = {"ADMIN", "JOB_ADD"}, logical = Logical.OR)
    public Result<Object> create(@Validated @RequestBody QuartzJob resources){
        if (resources.getId() != null) {
            throw new BusException("A new "+ ENTITY_NAME +" cannot already have an ID");
        }
        return R.success(quartzJobService.create(resources));
    }

    @ApiOperation("修改定时任务")
    @PutMapping
    @RequiresPermissions(value = {"ADMIN", "JOB_EDIT"}, logical = Logical.OR)
    public Result<Object> update(@Validated(QuartzJob.Update.class) @RequestBody QuartzJob resources){
        quartzJobService.update(resources);
        return R.success();
    }

    @ApiOperation("更改定时任务状态")
    @PutMapping(value = "/{id}")
    @RequiresPermissions(value = {"ADMIN", "JOB_EDIT"}, logical = Logical.OR)
    public Result<Object> updateIsPause(@PathVariable Long id){
        quartzJobService.updateIsPause(quartzJobService.findById(id));
        return R.success();
    }

    @ApiOperation("执行定时任务")
    @PutMapping(value = "/exec/{id}")
    @RequiresPermissions(value = {"ADMIN", "JOB_EDIT"}, logical = Logical.OR)
    public Result<Object> execution(@PathVariable Long id){
        quartzJobService.execution(quartzJobService.findById(id));
        return R.success();
    }

    @ApiOperation("删除定时任务")
    @DeleteMapping(value = "/{id}")
    @RequiresPermissions(value = {"ADMIN", "JOB_DELETE"}, logical = Logical.OR)
    public Result<Object> delete(@PathVariable Long id){
        quartzJobService.delete(quartzJobService.findById(id));
        return R.success();
    }
}
