package cn.weiyisoft.platform.aop.security;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.RequestUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

import static cn.weiyisoft.platform.base.core.result.ResultCode.*;


@Slf4j
@Aspect
@Component
@Order(0)
public class TokenAuthAspect {


    @Autowired
    private RedisService redisService;


//    @Autowired
//    private MemberService memberService;



    @Pointcut("execution(public * cn.weiyisoft.platform..rest..*Controller.*(..)) && !@annotation(cn.weiyisoft.platform.aop.security.IgnoreAuth)")
    public void pointcut() {

    }

//    @Before("pointcut()")
//    public void before(JoinPoint joinPoint) {
//        SessionHolder.MEMBER_SESSION.remove();
//
//        HttpServletRequest req = RequestUtil.getHttpServletRequest();
//        String token = req.getHeader("token");
//        if (StringUtils.isBlank(token)) {
//            throw new BusException(PARAM_INVALID, "token不能为空");
//        }
//
//        MemberSessionDto memberSessionDto = this.redisService.checkAndGetMember(token);
//        if (Objects.isNull(memberSessionDto)) {
//            throw new BusException(BUS_TOKEN_INVALID, "token验证失败");
//        }
//
//
//        Member member = this.memberService.findById(memberSessionDto.getId());
//        if (Objects.isNull(member)) {
//            throw new BusException(BUS_TOKEN_INVALID, "token验证失败");
//        }
//
//        SessionHolder.MEMBER_SESSION.set(memberSessionDto);
//
//    }
//    @After("pointcut()")
//    public void after(JoinPoint joinPoint) {
//        SessionHolder.MEMBER_SESSION.remove();
//    }



}
