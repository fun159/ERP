package cn.weiyisoft.platform.base.util.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.client.support.BasicAuthorizationInterceptor;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.DefaultUriBuilderFactory;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


@Configuration
public class RestTemplateConfig {

    @Value("${wf.baseUrl:http://localhost:8080}")
    private String wfBaseUrl;

    @Bean("RestTemplate")
    public RestTemplate createBasicAuthRestTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        // 设置基本url路径
        restTemplate.setUriTemplateHandler(new DefaultUriBuilderFactory(wfBaseUrl));

        // 解决流不可重复读问题
        restTemplate.setRequestFactory(new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory()));

        // 添加拦截器
        restTemplate.getInterceptors().addAll(Arrays.asList(new LoggingRequestInterceptor(), new HeadClientHttpRequestInterceptor()));

        // 解决中文乱码问题
        RestTemplateConfig.setRestTemplateEncode(restTemplate);

        return restTemplate;
    }

    /**
     * 解决中文乱码问题
     *
     * @param restTemplate
     */
    public static void setRestTemplateEncode(RestTemplate restTemplate) {
        if (Objects.isNull(restTemplate) || ObjectUtils.isEmpty(restTemplate.getMessageConverters())) {
            return;
        }

        List<HttpMessageConverter<?>> messageConverters = restTemplate.getMessageConverters();

        for (int i = 0; i < messageConverters.size(); i++) {
            HttpMessageConverter<?> httpMessageConverter = messageConverters.get(i);
            if (httpMessageConverter.getClass().equals(StringHttpMessageConverter.class)) {
                messageConverters.set(i, new StringHttpMessageConverter(StandardCharsets.UTF_8));
            }
        }
    }

}
