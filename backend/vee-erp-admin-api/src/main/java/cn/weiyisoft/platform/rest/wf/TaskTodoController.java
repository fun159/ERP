package cn.weiyisoft.platform.rest.wf;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoEditDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-04-08
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/taskTodo")
@Api(value = "TaskTodoController", tags = "TaskTodoController", description = "待办模块")
public class TaskTodoController {

    @Autowired
    private TaskTodoService taskTodoService;


    @AdminLog("查询待办")
    @GetMapping(value = "/taskTodoList")
    @ApiOperation("查询待办")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<TaskTodoDto>> taskTodoList(
        @Validated PageParameter pageParameter,
        @Validated TaskTodoQueryDto taskTodoQueryDto
    ) {


        if (StringUtils.isBlank(taskTodoQueryDto.getOrderSn())) {
            taskTodoQueryDto.setUserId(AdminSessionHolder.getUserId());
        }

        PageInfo<TaskTodoDto> taskTodoPageInfo = new PageInfo<>(this.taskTodoService.list(taskTodoQueryDto, pageParameter));
        return R.success(taskTodoPageInfo);
    }

    @AdminLog("待办详情信息")
    @GetMapping(value = "/taskTodoInfo")
    @ApiOperation("待办详情信息")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_SELECT"}, logical = Logical.OR)
    public Result<TaskTodoDto> taskTodoInfo(
            @ApiParam(name="id", value = "待办id", required = true, example = "1") @NotNull(message = "待办id不允许为空") @RequestParam Long id
    ) {
        TaskTodoDto taskTodoDto = this.taskTodoService.taskTodoInfo(id);
        return R.success(taskTodoDto);
    }



    @AdminLog("新增待办")
    @PostMapping(value = "/add")
    @ApiOperation("新增待办")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody TaskTodoEditDto taskTodoEditDto){
        if (Objects.nonNull(taskTodoEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        TaskTodo taskTodo = taskTodoEditDto.convertTo();
        taskTodo.setTenantId(AdminSessionHolder.getTenantId());

        this.taskTodoService.save(taskTodo);

        return R.success();
    }

    @AdminLog("修改待办")
    @PutMapping(value = "/edit")
    @ApiOperation("修改待办")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody TaskTodoEditDto taskTodoEditDto){
        if (Objects.isNull(taskTodoEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        TaskTodo taskTodo = taskTodoEditDto.convertTo();
        taskTodoService.update(taskTodo);
        return R.success();
    }

    @AdminLog("批量删除待办")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除待办")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        taskTodoService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除待办")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除待办")
//    @RequiresPermissions(value = {"ADMIN", "TASKTODO_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "待办id", required = true, example = "1") @NotNull(message = "待办id不允许为空") @RequestParam Long id){
        taskTodoService.deleteById(id);
        return R.success();
    }






}