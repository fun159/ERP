package cn.weiyisoft.platform.aop.security;


import cn.weiyisoft.platform.base.exception.BusException;

import java.util.Objects;

public class SessionHolder {

    // 当前用户信息(线程级)
//    public static ThreadLocal<MemberSessionDto> MEMBER_SESSION = new ThreadLocal<>();


//    public static Long getMemberId() {
//        MemberSessionDto userSession = MEMBER_SESSION.get();
//        if (Objects.isNull(userSession)) {
//            throw new BusException("用户未登陆!");
//        }
//
//        return userSession.getId();
//    }
//
//
//    public static MemberSessionDto getMemberSession() {
//        return MEMBER_SESSION.get();
//    }
//    public static Long getTenantId() {
//        MemberSessionDto memberSessionDto = MEMBER_SESSION.get();
//        if (Objects.isNull(memberSessionDto)) {
//            throw new BusException("用户未登陆!");
//        }
//        return memberSessionDto.getTenantId();
//    }

}
