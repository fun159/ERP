package cn.weiyisoft.platform.aop.security;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.RequestUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

import static cn.weiyisoft.platform.base.core.result.ResultCode.BUS_TOKEN_INVALID;
import static cn.weiyisoft.platform.base.core.result.ResultCode.PARAM_INVALID;


@Slf4j
@Aspect
@Component
@Order(0)
public class TokenAuthAspect {


    @Autowired
    private RedisService redisService;

    @Pointcut("execution(public * cn.weiyisoft.platform..rest..*Controller.*(..)) && !@annotation(cn.weiyisoft.platform.aop.security.IgnoreAuth)")
    public void pointcut() {

    }

    @Before("pointcut()")
    public void before(JoinPoint joinPoint) {
        AdminSessionHolder.USER_SESSION.remove();

        HttpServletRequest req = RequestUtil.getHttpServletRequest();
        String token = req.getHeader("token");
        if (StringUtils.isBlank(token)) {
            throw new BusException(PARAM_INVALID, "token不能为空");

        }

        UserSession userSession = this.redisService.checkAndGetUser(token);
        if (Objects.isNull(userSession)) {
            throw new BusException(BUS_TOKEN_INVALID, "token验证失败");
        }

        AdminSessionHolder.USER_SESSION.set(userSession);

    }



}
