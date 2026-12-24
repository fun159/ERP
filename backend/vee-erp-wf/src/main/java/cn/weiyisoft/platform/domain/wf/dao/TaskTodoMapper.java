package cn.weiyisoft.platform.domain.wf.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoQueryDto;
import  cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import org.apache.ibatis.annotations.Delete;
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
public interface TaskTodoMapper extends CommonMapper<TaskTodo> {

    List<TaskTodoDto> list(TaskTodoQueryDto taskTodoQueryDto);

    @Select("select * from wf_task_todo where order_sn = #{orderSn} and user_id = #{userId}")
    TaskTodo findByOrderSn(@Param("orderSn") String orderSn, @Param("userId") Long userId);

    @Delete("delete from wf_task_todo where order_sn = #{orderSn}")
    void deleteAllTodo(@Param("orderSn") String orderSn);


    List<ApprovalCommentDto> findByOrderSnList(@Param("allOrderSns") List<String> allOrderSns);
}