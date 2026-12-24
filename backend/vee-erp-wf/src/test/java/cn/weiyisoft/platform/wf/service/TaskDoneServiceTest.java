package cn.weiyisoft.platform.wf.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneQueryDto;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Slf4j
public class TaskDoneServiceTest extends BaseTest {
    @Autowired
    private TaskDoneService taskDoneService;

    @Test
    public void testFindAll() {
        List<TaskDone> all = this.taskDoneService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {
        TaskDoneQueryDto taskDoneQueryDto = TaskDoneQueryDto.builder().orderSn("SO0000220200410055").build();
        List<TaskDoneDto> all = this.taskDoneService.list(taskDoneQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testFindByOrderSnList() {
        List<ApprovalCommentDto> approvalCommentDtos = this.taskDoneService.findByOrderSnList(Arrays.asList("SO0000220200508036"));
        log.info(">>>>{}", new Gson().toJson(approvalCommentDtos));
    }

}
