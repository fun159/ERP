package cn.weiyisoft.platform.config.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.ParameterBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Parameter;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

import java.sql.Timestamp;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Configuration
public class SwaggerConfig {

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("为伊软件后台服务系统接口文档").description("为伊软件服务系统接口文档 1.0版本")
                .version("1.0")
                .build();
    }



    @Bean
    public Docket createRestApi() {
        Parameter token = new ParameterBuilder().name("token").description("token")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("")
                .required(false)
                .build();
        Parameter callSource = new ParameterBuilder().name("callSource").description("来源")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("web")
                .required(true)
                .build();
        Parameter sign = new ParameterBuilder().name("sign").description("签名")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("123456")
                .required(true)
                .build();
        Parameter callTimestamp = new ParameterBuilder().name("callTimestamp").description("调用时间")
                .modelRef(new ModelRef("long"))
                .parameterType("header")
                .defaultValue(System.currentTimeMillis() + "")

                .required(true)
                .build();


        List<Parameter> headerParams = Arrays.asList(callSource, callTimestamp, token, sign);



        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("cn.weiyisoft.platform"))
                .paths(PathSelectors.any())
                .build()
                .directModelSubstitute(Timestamp.class, String.class)
                .globalOperationParameters(headerParams);
    }

}
