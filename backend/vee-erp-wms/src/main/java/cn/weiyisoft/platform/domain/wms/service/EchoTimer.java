package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.config.ws.CustomWebSocket;
import cn.weiyisoft.platform.base.core.dto.WsMsgDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class EchoTimer {
    public void sendEchoMsg() {
        try {
            WsMsgDto<TaskTodoDto> wsMsgDto = new WsMsgDto<>();
            wsMsgDto.setType(1);
            TaskTodoDto taskTodoDto = new TaskTodoDto();

            taskTodoDto.setUrl("asfasdfa");
            taskTodoDto.setOrderSn("fsdfads");
            taskTodoDto.setUserName("fasdfas");
            taskTodoDto.setRealName("fsdafsdffasd结膜");

            wsMsgDto.setData(taskTodoDto);

            CustomWebSocket.sendInfo(new Gson().toJson(wsMsgDto));
        } catch (IOException e) {
            log.error("发送websocket失败");
        }

    }
}
