package cn.weiyisoft.platform.aop.shiro;

import cn.weiyisoft.platform.domain.sys.entity.User;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;

import java.util.Objects;

/**
 * Created by LAI on 2017/9/17.
 */
public class ShiroUtil {
    public static Subject getSubjct() {
        return SecurityUtils.getSubject();
    }
    public static User getUser() {
        return (User)getSubjct().getPrincipal();
    }
    public static Long getUserId() {
        return getUser().getId();
    }

    public static String getUsername() {
        User user = getUser();
        if (Objects.isNull(user)) {
            return "";
        }
        return user.getUserName();
    }

    public static void logout() {
        getSubjct().logout();
    }
}
