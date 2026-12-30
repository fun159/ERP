package cn.weiyisoft.platform.aop.security;

import cn.hutool.crypto.SecureUtil;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Configuration
@Slf4j
public class SecurityConfig implements WebMvcConfigurer {
    private static final long REQUEST_WINDOW_MS = TimeUnit.MINUTES.toMillis(5);

    @Value("${sign.secret}")
    private String signSecret;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        HandlerInterceptorAdapter signInterceptor = new HandlerInterceptorAdapter() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                if ("OPTIONS".equals(request.getMethod())) {
                    return true;
                }
                if (!validateTimestamp(request.getHeader("callTimestamp"))) {
                    throw new BusException(ResultCode.TIME_EXPIRED, "签名时间无效，请检查本机时间后重试");
                }
                if (!validateSign(request)) {
                    log.warn("签名认证失败，请求接口：{}", request.getRequestURI());
                    throw new BusException(ResultCode.SIGN_ERROR, "签名认证失败");
                }
                return true;
            }
        };

        registry.addInterceptor(signInterceptor).addPathPatterns("/adminapi/**")
                .excludePathPatterns("/adminapi/security/auth/unauth", "/adminapi/picture/upload",
                        "/adminapi/user/updateAvatar", "/**/importExcel");
    }

    private boolean validateTimestamp(String header) {
        try {
            long timestamp = Long.parseLong(header);
            long now = System.currentTimeMillis();
            return timestamp > now - REQUEST_WINDOW_MS && timestamp < now + REQUEST_WINDOW_MS;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    // The browser signature checks the request format; Shiro enforces login and role permissions.
    private boolean validateSign(HttpServletRequest request) {
        String provided = request.getHeader("sign");
        String source = request.getHeader("callSource");
        if (StringUtils.isBlank(provided) || StringUtils.isBlank(source)) {
            return false;
        }

        Map<String, String> parameters = new TreeMap<>();
        request.getParameterMap().forEach((name, values) -> {
            if (name.indexOf('[') < 0 && values.length != 0) {
                parameters.put(name, values[0]);
            }
        });
        parameters.put("callSource", source);
        parameters.put("callTimestamp", request.getHeader("callTimestamp"));
        String token = request.getHeader("token");
        if (StringUtils.isNotBlank(token)) {
            parameters.put("token", token);
        }
        String signedParameters = parameters.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .collect(Collectors.joining("&"));
        String expected = SecureUtil.sha1(signedParameters + signSecret);
        return MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8),
                provided.getBytes(StandardCharsets.UTF_8));
    }
}
