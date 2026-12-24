package cn.weiyisoft.platform.sys.service;

import cn.weiyisoft.platform.base.config.ws.CustomWebSocket;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;

@Slf4j
public class WebsocketTest extends BaseTest {
    @Test
    public void testSendMessage() throws IOException {
        CustomWebSocket.sendInfo("收到信息");

    }

}
