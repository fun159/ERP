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

import java.util.Arrays;
import java.util.List;

@Configuration
public class SwaggerConfig {

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("为伊软件服务系统前端接口文档").description("为伊软件服务系统前端接口文档 1.0版本")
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
        Parameter callSource = new ParameterBuilder().name("callSource").description("来源(pc：PC端，MP：微信小程序，H5：手机wap端)")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("pc")
                .required(true)
                .build();
        Parameter app = new ParameterBuilder().name("app").description("应用编码")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("wf")
                .required(true)
                .build();
        Parameter sign = new ParameterBuilder().name("sign").description("签名")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .defaultValue("123456")
                .required(false)
                .build();
        Parameter callTimestamp = new ParameterBuilder().name("callTimestamp").description("调用时间")
                .modelRef(new ModelRef("long"))
                .parameterType("header")
                .defaultValue(System.currentTimeMillis() + "")
                .build();


        List<Parameter> headerParams = Arrays.asList(callSource, callTimestamp, token, sign, app);



        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("cn.weiyisoft.platform"))
                .paths(PathSelectors.any())
                .build()
                .globalOperationParameters(headerParams);
    }

}
