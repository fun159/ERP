package de.jonashackt.springbootvuejs.utils;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import de.jonashackt.springbootvuejs.common.R;
import io.micrometer.core.instrument.util.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.security.DigestException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static de.jonashackt.springbootvuejs.common.ResultCode.UN_AUTHORIZED;

public class QueryUtils {
    private static Log LOG = LogFactory.getLog(QueryUtils.class);

    private static Map<String, String> getNormalHeader() {
        Map<String, String> result = new HashMap<>();
        result.put("app", "wf");
        result.put("callSource", "pc");
        result.put("callTimestamp", System.currentTimeMillis() + "");
        return result;
    }

    public static ResponseEntity<String> buildGet(String url, String secret, Map<String, String> uriVariables, String token) throws DigestException {
        return buildRequest(HttpMethod.GET, url, secret, token, uriVariables);
    }

    public static ResponseEntity<String> buildPostFile(String url, String secret, String token, Map<String, String> uriVariables, MultipartFile file) throws DigestException {
        uriVariables.put("token", token);
        HttpHeaders headers = buildSignedHeader(secret, uriVariables);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        if (StringUtils.isNotEmpty(token)) {
            headers.set("token", token);
        }

        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("file", file.getResource());

        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(map, headers);
        RestTemplate restTemplate = new RestTemplate(new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory()));
        List<ClientHttpRequestInterceptor> interceptors = Lists.newArrayList();
        interceptors.add(new LoggingRequestInterceptor());
        restTemplate.setInterceptors(interceptors);
        return restTemplate.postForEntity(url, request, String.class);
    }


    private static ResponseEntity<String> buildRequest(HttpMethod method, String url, String secret, String token, Map<String, String> uriVariables) throws DigestException {
        HttpHeaders headers = buildSignedHeader(secret, uriVariables);
        if (StringUtils.isNotEmpty(token)) {
            headers.set("token", token);
        }
        HttpEntity request = new HttpEntity(headers);
        RestTemplate restTemplate = new RestTemplate(new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory()));
        List<ClientHttpRequestInterceptor> interceptors = Lists.newArrayList();
        interceptors.add(new LoggingRequestInterceptor());
        restTemplate.setInterceptors(interceptors);

        return restTemplate.exchange(url, method, request, String.class, uriVariables);
    }

    private static HttpHeaders buildSignedHeader(String secret, Map<String, String> uriVariables) throws DigestException {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        Map<String, String> normalHeaders = getNormalHeader();
        normalHeaders.forEach(headers::set);

        normalHeaders.putAll(uriVariables);
        headers.set("sign", ShaUtil.SHA1(normalHeaders, secret));
        return headers;
    }

    public static Pageable buildPageable(int page, int limit) {
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        return PageRequest.of(page, limit, sort);
    }

    public static R<Object> handleRemoteResponse(ResponseEntity<String> response) {
        if (response.getStatusCode() == HttpStatus.OK) {
            JSONObject jsonObject = JSONObject.parseObject(response.getBody());
            int code = (int) jsonObject.get("code");
            if (code == HttpStatus.OK.value()) {
                return R.success(jsonObject.get("data"));
            } else {
                return R.fail(code, (String) jsonObject.get("msg"));
            }
        } else {
            LOG.error(response);
            return R.fail(UN_AUTHORIZED, "远程调用错误");
        }
    }
}
