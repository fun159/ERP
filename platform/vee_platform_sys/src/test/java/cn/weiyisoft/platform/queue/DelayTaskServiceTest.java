package cn.weiyisoft.platform.queue;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.queue.dto.DelayTaskDto;
import cn.weiyisoft.platform.domain.queue.service.DelayTaskService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Set;

@Slf4j
public class DelayTaskServiceTest extends BaseTest {

    @Autowired
    private DelayTaskService delayTaskService;

    @Test
    public void testProduct() {

        DelayTaskDto<Object> delayTaskDto = DelayTaskDto.builder().type("SEC").data("os2142366").build();

        this.delayTaskService.product(System.currentTimeMillis(), delayTaskDto);

    }

    @Test
    public void testConsume() {
        Set<DelayTaskDto> consume = this.delayTaskService.consume();
        log.info(">>>>{}", new Gson().toJson(consume));
    }
    @Test
    public void testRemoveTask() {
        Set<DelayTaskDto> delayTaskDtos = this.delayTaskService.consume();
        Long count = this.delayTaskService.removeTask(delayTaskDtos.iterator().next());
        log.info(">>>>{}", new Gson().toJson(count));
    }
}
