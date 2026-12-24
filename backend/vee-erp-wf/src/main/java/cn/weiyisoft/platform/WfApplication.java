package cn.weiyisoft.platform;

import com.github.lianjiatech.retrofit.spring.boot.annotation.RetrofitScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Created by LAI on 2017/9/12.
 */
@RetrofitScan("cn.weiyisoft.platform.gateway")
@SpringBootApplication
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class WfApplication {
    public static void main(String[] args) {
        SpringApplication.run(WfApplication.class, args);
    }
}
