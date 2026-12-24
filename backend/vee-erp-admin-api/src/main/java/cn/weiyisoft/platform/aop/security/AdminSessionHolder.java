package cn.weiyisoft.platform.aop.security;


import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;

import java.util.Objects;

public class AdminSessionHolder {

    // 当前用户信息(线程级)
    public static ThreadLocal<UserSession> USER_SESSION = new ThreadLocal<>();

    public static String SUPER_ADMIN = "superadmin";
    public static Long SUPER_TENANT = 1L;

    public static Long COMPANY_ROLE_ID = 20L;


    // 商户老板角色id
    public static Long TENANT_BOSS_ROLE_ID = 18L;


    public static Long getUserId() {
        UserSession userSession = USER_SESSION.get();
        if (Objects.isNull(userSession)) {
            throw new BusException("用户未登陆!");
        }

        return userSession.getId();
    }
    public static Long getDeptId() {
        UserSession userSession = USER_SESSION.get();
        if (Objects.nonNull(userSession)) {
            return userSession.getDeptId();
        }
        return null;
    }

    public static Long getTenantId() {
        UserSession userSession = USER_SESSION.get();
        if (Objects.isNull(userSession)) {
            throw new BusException("用户未登陆!");
        }

        return userSession.getTenantId();
    }

    public static String getUserName() {

        UserSession userSession = USER_SESSION.get();
        if (Objects.isNull(userSession)) {
            throw new BusException("用户未登陆!");
        }

        return userSession.getUserName();
    }


    public static UserSession getUserSession() {
        return USER_SESSION.get();
    }

    /**
     * 是否超级管理员
     *
     * @return
     */
    public static boolean isSuperAdmin() {
        return SUPER_ADMIN.equals(getUserName());
    }

    /**
     * 是否平台管理员
     *
     * @return
     */
    public static boolean isSuperTenant() {
        return Objects.equals(getTenantId(), SUPER_TENANT);
    }



}
