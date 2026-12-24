package cn.weiyisoft.platform.aop.shiro;

import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.Objects;
import java.util.Set;

@Slf4j
public class UserRealm extends AuthorizingRealm {

	@Lazy
	@Autowired
	private UserService userService;




	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection arg0) {
		Long userId = ShiroUtil.getUserId();

		Set<String> perms = this.userService.findPermissionListByUserId(userId);
		if (Objects.equals(ShiroUtil.getUsername(), AdminSessionHolder.SUPER_ADMIN)) {
			perms.add("ADMIN");
		}

		SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
		info.setStringPermissions(perms);
		return info;
	}

	@Override
	protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
		String userName = (String) token.getPrincipal();
		String password = new String((char[]) token.getCredentials());

		// 查询用户信息
		User admin = this.userService.findBy("userName", userName);


		// 账号不存在
		if (Objects.isNull(admin)) {
			throw new UnknownAccountException("账号或密码不正确");
		}

		// 密码错误
		if (!password.equals(admin.getPassword())) {
			throw new IncorrectCredentialsException("账号或密码不正确");
		}

		// 账号锁定
		if (Objects.equals(0, admin.getIsEnabled())) {
			throw new LockedAccountException("账号已被锁定,请联系管理员");
		}

		// 待审核
		if (Objects.equals(3, admin.getIsEnabled())) {
			throw new LockedAccountException("账号待审核,请联系管理员");
		}

		// 审核不通过
		if (Objects.equals(4, admin.getIsEnabled())) {
			throw new LockedAccountException("审核不通过,请联系管理员");
		}
		SimpleAuthenticationInfo info = new SimpleAuthenticationInfo(admin, password, getName());
		return info;
	}

}
