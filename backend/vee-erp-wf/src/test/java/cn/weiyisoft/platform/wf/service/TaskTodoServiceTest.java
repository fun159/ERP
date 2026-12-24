package cn.weiyisoft.platform.wf.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoQueryDto;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Slf4j
public class TaskTodoServiceTest extends BaseTest {
    @Autowired
    private TaskTodoService taskTodoService;

    @Test
    public void testFindAll() {
        List<TaskTodo> all = this.taskTodoService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        TaskTodoQueryDto taskTodoQueryDto = TaskTodoQueryDto.builder().build();
        List<TaskTodoDto> all = this.taskTodoService.list(taskTodoQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testFindByOrderSnList() {
        List<ApprovalCommentDto> approvalCommentDtos = this.taskTodoService.findByOrderSnList(Arrays.asList("SO0000220200508036"));
        log.info(">>>>{}", new Gson().toJson(approvalCommentDtos));
    }

}
