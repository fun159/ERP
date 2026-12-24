package cn.weiyisoft.platform;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * 单元测试继承该类即可
 * Created by LAI on 2017/7/21.
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = WmsApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)

public abstract class BaseTest {

}
