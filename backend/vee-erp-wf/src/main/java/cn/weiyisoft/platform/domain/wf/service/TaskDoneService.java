package cn.weiyisoft.platform.domain.wf.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneQueryDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.dao.TaskDoneMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-04-08
*/
@Slf4j
@Service
@Transactional
public class TaskDoneService extends AbstractService<TaskDone> {
    @Autowired
    private TaskDoneMapper taskDoneMapper;

    @Transactional(readOnly = true)
    public List<TaskDoneDto> list(TaskDoneQueryDto taskDoneQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.taskDoneMapper.list(taskDoneQueryDto);
    }

    @Transactional(readOnly = true)
    public List<TaskDoneDto> list(TaskDoneQueryDto taskDoneQueryDto) {
        return this.taskDoneMapper.list(taskDoneQueryDto);
    }

    @Transactional(readOnly = true)
    public TaskDoneDto taskDoneInfo(Long id) {
        TaskDone taskDone = this.findById(id);
        return TaskDoneDto.convertFrom(taskDone);
    }

    public List<ApprovalCommentDto> findByOrderSnList(List<String> allOrderSns) {
        return this.taskDoneMapper.findByOrderSnList(allOrderSns);
    }

    public List<TaskDone> findByOrderSn(String orderSn) {
        return this.taskDoneMapper.findByOrderSn(orderSn);
    }
}