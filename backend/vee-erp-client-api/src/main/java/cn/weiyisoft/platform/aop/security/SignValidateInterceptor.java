package cn.weiyisoft.platform.aop.security;


import cn.hutool.crypto.SecureUtil;
import cn.weiyisoft.platform.base.constant.AppEnvConst;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.RequestUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.entity.App;
import cn.weiyisoft.platform.domain.sys.service.AppService;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 签名校验
 */
@Configuration
@Slf4j
public class SignValidateInterceptor implements WebMvcConfigurer {

    @Value("${spring.profiles.active}")
    private String env;//当前激活的配置文件

    @Value("${sign.secret}")
    private String SIGN_SECRET;

    @Autowired
    private RedisService redisService;


    @Autowired
    private AppService appService;


    //添加安全拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // 签名拦截器
        HandlerInterceptorAdapter signInterceptor = new HandlerInterceptorAdapter() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                // 验证时间
                if (!validateTimestamp(request)) {
                    log.warn("签名时间过期，请求接口：{}，请求IP：{}，请求参数：{}",
                            request.getRequestURI(), RequestUtil.getIpAddress(request), JSON.toJSONString(request.getParameterMap()));

                    throw new BusException(ResultCode.TIME_EXPIRED, "签名时间过期,请重新按当前时间签名");
                }
                //验证签名
                if (!validateSign(request)) {
                    log.warn("签名认证失败，请求接口：{}，请求IP：{}，请求参数：{}",
                            request.getRequestURI(), RequestUtil.getIpAddress(request), JSON.toJSONString(request.getParameterMap()));

                    throw new BusException(ResultCode.SIGN_ERROR, "签名认证失败");
                }
                return true;
            }
        };


        // 接口签名认证拦截器，该签名认证比较简单，实际项目中可以使用Json Web Token或其他更好的方式替代。
        if (Objects.equals(env, AppEnvConst.dev.name()) || Objects.equals(env, AppEnvConst.test.name())) {
            // 开发环境忽略签名认证
             return;
        }
        registry.addInterceptor(signInterceptor).addPathPatterns("/**")
                .excludePathPatterns("/swagger-resources/**", "/webjars/**", "/v2/**", "/swagger-ui.html/**", "/", "/error", "/csrf")
                .excludePathPatterns("/adminapi/security/auth/unauth", "/adminapi/picture/upload", "/adminapi/user/updateAvatar", "/**/importExcel")
                .excludePathPatterns("/img/*");
    }


    private boolean validateTimestamp(HttpServletRequest request) {
        String callTimestamp = request.getHeader("callTimestamp");
        if (StringUtils.isBlank(callTimestamp)) {

            log.error(request.getServletPath());
            log.error(request.getRequestURL().toString());
            throw new BusException(ResultCode.PARAM_INVALID, "调用时间不允许为空！");
        }

        long duration = Math.abs(System.currentTimeMillis() - Long.parseLong(callTimestamp));

        return duration < 5 * 60 * 1000;
    }


    /**
     * 一个简单的签名认证，规则：
     * 1. 将请求参数按ascii码排序
     * 2. 拼接为a=value&b=value...这样的字符串（不包含sign）
     * 3. 把拼接出来的字符串+密钥（secret）进行sha1获得签名，与请求的签名进行比较
     */
    private boolean validateSign(HttpServletRequest request) {
        // 来源
        String callSource = request.getHeader("callSource");
        // 签名时间 ms
        String callTimestamp = request.getHeader("callTimestamp");
        // token，可能为空
        String token = request.getHeader("token");
        // 签名
        String requestSign = request.getHeader("sign");

        // 应用
        String app = request.getHeader("app");

        if (StringUtils.isBlank(app)) {
            throw new BusException("请输入应用编码");
        }

        App sysApp = this.appService.findByCode(app);
        if (Objects.isNull(sysApp)) {
            throw new BusException("应用编码不正确，请联系管理员");
        }





        // 组装header参数以及request参数
        Map<String, String> parameterMap = Maps.newHashMap();
        parameterMap.put("callSource", callSource);
        parameterMap.put("callTimestamp", callTimestamp);
        if (StringUtils.isNotBlank(token)) {
            parameterMap.put("token", token);
        }
        parameterMap.put("app", app);


        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String parameterName = parameterNames.nextElement();
            if (!parameterName.matches("^.*\\[.*\\].*$")) {
                // 不处理数组对象
                parameterMap.put(parameterName, request.getParameter(parameterName));
            }
        }

        log.info(">>>>>请求参数" + new Gson().toJson(parameterMap));


        List<String> keys =  Lists.newArrayList(parameterMap.keySet());
        Collections.sort(keys);//排序

        String linkString = keys.stream()
                .filter(Objects::nonNull)
                .map(key -> String.join("=", key, parameterMap.get(key)))
                .collect(Collectors.joining("&"));

        log.debug("签名参数:{}，{}", linkString, requestSign);


        String sign = SecureUtil.sha1(linkString + sysApp.getSecret());
        return StringUtils.equals(sign, requestSign);//比较
    }

}
