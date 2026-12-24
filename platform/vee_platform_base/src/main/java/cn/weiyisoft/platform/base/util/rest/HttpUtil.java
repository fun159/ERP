package cn.weiyisoft.platform.base.util.rest;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.client.RestTemplate;
import sun.reflect.generics.tree.ClassTypeSignature;

import javax.activation.MimeType;
import javax.annotation.PostConstruct;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Objects;


@Slf4j
@Component
public class HttpUtil {

    private static RestTemplate restTemplate;

    private static  <T, A> T exchange(String url, HttpMethod method, ParameterizedTypeReference<T> responseBodyType, A requestBody, Map<String, ?> uriVariables) {
        HttpEntity<A> entity = null;
        if (Objects.nonNull(requestBody)) {
            entity = new HttpEntity<>(requestBody);
        }

        ResponseEntity<T> resultEntity = restTemplate.exchange(url, method, entity, responseBodyType, uriVariables);

        return resultEntity.getBody();
    }


    /**
     * get 请求，返回值不带泛型
     *
     * @param url
     * @param returnType
     * @param uriVariables
     * @param <T>
     * @return
     */
    public static <T> T get(String url, Class<T> returnType, Map<String, ?> uriVariables) {
        return restTemplate.getForObject(url, returnType, uriVariables);
    }

    /**
     * post 请求，返回值不带泛型
     *
     * @param url
     * @param body
     * @param returnType
     * @param uriVariables
     * @param <T>
     * @return
     */
    public static <T> T post(String url, Object body, Class<T> returnType, Map<String, ?> uriVariables) {
        return restTemplate.postForObject(url, body, returnType, uriVariables);
    }

    /**
     * get请求，返回值带有泛型
     *
     * @param url
     * @param responseBodyType ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>> reference
     *                 = new ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>>() {};
     * @param uriVariables
     * @param <T>
     * @return
     */
    public static <T> T get(String url, ParameterizedTypeReference<T> responseBodyType, Map<String, ?> uriVariables) {
        return exchange(url, HttpMethod.GET, responseBodyType, null, uriVariables);
    }

    /**
     * post 请求，返回值带泛型
     *
     * @param url
     * @param body
     * @param responseBodyType ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>> reference
     *                 = new ParameterizedTypeReference<Result<WfPageInfo<FormDataDto>>>() {};
     * @param uriVariables
     * @param <T>
     * @return
     */
    public static <T> T post(String url, Object body, ParameterizedTypeReference<T> responseBodyType, Map<String, ?> uriVariables) {
        return exchange(url, HttpMethod.POST, responseBodyType, body, uriVariables);
    }


    /**
     * delete请求，返回值带有泛型
     *
     * @param url
     * @param responseBodyType
     * @param uriVariables
     * @param <T>
     * @return
     */
    public static <T> T delete(String url, Object body, ParameterizedTypeReference<T> responseBodyType, Map<String, ?> uriVariables) {
        return exchange(url, HttpMethod.DELETE, responseBodyType, body, uriVariables);
    }





    public RestTemplate getRestTemplate() {
        return restTemplate;
    }

    @Autowired
    public void setRestTemplate(RestTemplate restTemplate) {
        HttpUtil.restTemplate = restTemplate;
    }

}
