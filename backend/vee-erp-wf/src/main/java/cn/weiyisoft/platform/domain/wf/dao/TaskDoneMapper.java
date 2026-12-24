package cn.weiyisoft.platform.domain.wf.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneDto;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneQueryDto;
import  cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-04-08
*/
@Mapper
public interface TaskDoneMapper extends CommonMapper<TaskDone> {

    List<TaskDoneDto> list(TaskDoneQueryDto taskDoneQueryDto);

    List<ApprovalCommentDto> findByOrderSnList(@Param("allOrderSns") List<String> allOrderSns);

    @Select("select * from wf_task_done where order_sn = #{orderSn} order by id")
    List<TaskDone> findByOrderSn(@Param("orderSn") String orderSn);
}