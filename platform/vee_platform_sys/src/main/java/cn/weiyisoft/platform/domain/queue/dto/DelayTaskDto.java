package cn.weiyisoft.platform.domain.queue.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 延时任务
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DelayTaskDto<T> {

    // 任务类型
    private String type;

    // 任务数据
    private T data;
}
