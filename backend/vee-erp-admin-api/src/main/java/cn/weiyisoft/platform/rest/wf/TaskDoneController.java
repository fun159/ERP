package cn.weiyisoft.platform.rest.wf;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneEditDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneQueryDto;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import cn.weiyisoft.platform.domain.wms.entity.OrderRelation;
import cn.weiyisoft.platform.domain.wms.service.OrderRelationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.*;

/**
* @author lai
* @date 2020-04-08
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/taskDone")
@Api(value = "TaskDoneController", tags = "TaskDoneController", description = "已办模块")
public class TaskDoneController {

    @Autowired
    private TaskDoneService taskDoneService;


    @Autowired
    private TaskTodoService taskTodoService;


    @Autowired
    private OrderRelationService orderRelationService;


    @AdminLog("查询已办")
    @GetMapping(value = "/taskDoneList")
    @ApiOperation("查询已办")
    public Result<PageInfo<TaskDoneDto>> taskDoneList(
        @Validated PageParameter pageParameter,
        @Validated TaskDoneQueryDto taskDoneQueryDto
    ) {
        if (StringUtils.isBlank(taskDoneQueryDto.getOrderSn())) {
            taskDoneQueryDto.setUserId(AdminSessionHolder.getUserId());
        }

        PageInfo<TaskDoneDto> taskDonePageInfo = new PageInfo<>(this.taskDoneService.list(taskDoneQueryDto, pageParameter));
        return R.success(taskDonePageInfo);
    }

    @AdminLog("已办详情信息")
    @GetMapping(value = "/taskDoneInfo")
    @ApiOperation("已办详情信息")
    public Result<TaskDoneDto> taskDoneInfo(
            @ApiParam(name="id", value = "已办id", required = true, example = "1") @NotNull(message = "已办id不允许为空") @RequestParam Long id
    ) {
        TaskDoneDto taskDoneDto = this.taskDoneService.taskDoneInfo(id);
        return R.success(taskDoneDto);
    }



    @AdminLog("新增已办")
    @PostMapping(value = "/add")
    @ApiOperation("新增已办")
    public Result<String> create(@Validated @RequestBody TaskDoneEditDto taskDoneEditDto){
        if (Objects.nonNull(taskDoneEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        TaskDone taskDone = taskDoneEditDto.convertTo();
        taskDone.setTenantId(AdminSessionHolder.getTenantId());

        this.taskDoneService.save(taskDone);

        return R.success();
    }

    @AdminLog("修改已办")
    @PutMapping(value = "/edit")
    @ApiOperation("修改已办")
    public Result<String> update(@Validated @RequestBody TaskDoneEditDto taskDoneEditDto){
        if (Objects.isNull(taskDoneEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        TaskDone taskDone = taskDoneEditDto.convertTo();
        taskDoneService.update(taskDone);
        return R.success();
    }

    @AdminLog("批量删除已办")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除已办")
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        taskDoneService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除已办")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除已办")
    public Result<String> delete(@ApiParam(name="id", value = "已办id", required = true, example = "1") @NotNull(message = "已办id不允许为空") @RequestParam Long id){
        taskDoneService.deleteById(id);
        return R.success();
    }


    @AdminLog("获取审批意见")
    @GetMapping(value = "/approvalCommentList")
    @ApiOperation("获取审批意见")
    public Result<List<ApprovalCommentDto>> approvalCommentList(
            @ApiParam(name = "orderSn", value = "单号", required = true, example = "SOxxxxx") @NotBlank(message = "单号不允许为空") @RequestParam String orderSn
    ) {

        // 所有与之相关的订单号
        List<String> allOrderSns = new ArrayList<>();
        allOrderSns.add(orderSn);

        // 获取与之关联的订单
        String relateOrderSn1 = this.orderRelationService.findBySourceOrderSn(orderSn);

        if (StringUtils.isNotBlank(relateOrderSn1)) {
            allOrderSns.add(relateOrderSn1);
            String relateOrderSn2 = this.orderRelationService.findBySourceOrderSn(relateOrderSn1);
            if (StringUtils.isNotBlank(relateOrderSn2)) {
                allOrderSns.add(relateOrderSn2);
            }
        }

        OrderRelation sourceOrderSn1 = this.orderRelationService.findByRelateOrderSn(orderSn);

        if (Objects.nonNull(sourceOrderSn1)) {
            allOrderSns.add(sourceOrderSn1.getSourceOrderSn());

            OrderRelation sourceOrderSn2 = this.orderRelationService.findByRelateOrderSn(sourceOrderSn1.getSourceOrderSn());
            if (Objects.nonNull(sourceOrderSn2)) {
                allOrderSns.add(sourceOrderSn2.getSourceOrderSn());
            }
        }


        // 获取已办(按处理时间升序)
        List<ApprovalCommentDto> approvalCommentDtos = this.taskDoneService.findByOrderSnList(allOrderSns);

        // 获取待办(按到达时间升序)
        approvalCommentDtos.addAll(this.taskTodoService.findByOrderSnList(allOrderSns));



        return R.success(approvalCommentDtos);
    }
}