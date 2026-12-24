package cn.weiyisoft.platform.aop.log;

import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.util.RequestUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.service.AdminLogService;
import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import cn.weiyisoft.platform.domain.sys.entity.AdminLog;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Objects;

/**
 * @author jie
 * @date 2018-11-24
 */
@Component
@Aspect
@Slf4j
@Order(99)
public class AdminLogAspect {

    @Autowired
    private AdminLogService adminLogService;

    private long currentTime = 0L;

    /**
     * 配置切入点
     */
    @Pointcut("@annotation(cn.weiyisoft.platform.aop.log.AdminLog)")
    public void logPointcut() {
        // 该方法无方法体,主要为了让同类中其他方法使用此切入点
    }

    /**
     * 配置环绕通知,使用在方法logPointcut()上注册的切入点
     *
     * @param joinPoint join point for advice
     */
    @Around("logPointcut()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = null;
        currentTime = System.currentTimeMillis();
        result = joinPoint.proceed();


        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            cn.weiyisoft.platform.aop.log.AdminLog aopLog = method.getAnnotation(cn.weiyisoft.platform.aop.log.AdminLog.class);


            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = attributes.getRequest();
            String ip = RequestUtil.getIpAddress(request);


            StringBuilder params = new StringBuilder("{");
            //参数值
            Object[] argValues = joinPoint.getArgs();
            //参数名称
            String[] argNames = ((MethodSignature) joinPoint.getSignature()).getParameterNames();
            if (argValues != null) {
                for (int i = 0; i < argValues.length; i++) {
                    params.append(" ").append(argNames[i]).append(": ").append(argValues[i]);
                }
            }

            AdminLog adminLog = new AdminLog();
            adminLog.setCreateTime(new Date());
            if (Objects.nonNull(aopLog)) {
                adminLog.setDescription(aopLog.value());

            }
            adminLog.setLogType("INFO");
            adminLog.setMethod(joinPoint.getTarget().getClass().getName() + "." + signature.getName() + "()");
            adminLog.setParams(params + " }");
            adminLog.setRequestIp(ip);
            adminLog.setTime(System.currentTimeMillis() - currentTime);
            adminLog.setCreateUserName(AdminSessionHolder.getUserName());
            adminLog.setTenantId(AdminSessionHolder.getTenantId());

            if (StringUtils.isNotBlank(adminLog.getParams()) && adminLog.getParams().length() > 1000) {
                adminLog.setParams(adminLog.getParams().substring(0, 1000));
            }
            this.adminLogService.save(adminLog);

        } catch (Throwable throwable) {
            log.error("记录日志异常", throwable);
        }


        return result;
    }

    /**
     * 配置异常通知
     *
     * @param joinPoint join point for advice
     * @param e exception
     */
    @AfterThrowing(pointcut = "logPointcut()", throwing = "e")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable e) {

    }

}
