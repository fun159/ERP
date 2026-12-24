package cn.weiyisoft.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Created by LAI on 2017/9/12.
 */
@SpringBootApplication
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class ThirdPartApplication {
    public static void main(String[] args) {
        SpringApplication.run(ThirdPartApplication.class, args);
    }

}
