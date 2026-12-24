package cn.weiyisoft.platform.domain.sys.service;

import cn.hutool.core.util.PinyinUtil;
import cn.hutool.crypto.SecureUtil;
import cn.weiyisoft.platform.base.config.SystemConfig;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dao.RoleUserMapper;
import cn.weiyisoft.platform.domain.sys.dao.UserMapper;
import cn.weiyisoft.platform.domain.sys.dto.AuthUser;
import cn.weiyisoft.platform.domain.sys.dto.AuthUserDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.dto.tenant.TenantEditDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserEditDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.RoleUser;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.wechat.WechatMaApi;
import cn.weiyisoft.platform.wechat.dto.OpenIdDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2019-04-01
*/
@Slf4j
@Transactional
@Service
public class UserService extends AbstractService<User> {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RoleUserMapper roleUserMapper;

    @Autowired
    private RoleUserService roleUserService;


    @Autowired
    private SystemConfig systemConfig;


    @Autowired
    private RedisService redisService;




    @Autowired
    private WechatMaApi wechatMaApi;

    @Autowired
    private ConfigService configService;

    @Transactional(readOnly = true)
    public AuthUser login(String userName, String password) {
        String shaPassword = SecureUtil.sha256(password);
        UsernamePasswordToken shiroToken = new UsernamePasswordToken(userName, shaPassword);
        Subject subject = SecurityUtils.getSubject();

        try {
            subject.login(shiroToken);

            Serializable token = subject.getSession().getId();
            User user = this.findBy("userName", userName);
            this.redisService.createAndSetUserToken(user, token.toString());
            List<String> permissionList = this.userMapper.findPermissions(user.getId());
            AuthUser authUser = new AuthUser();
            authUser.setToken(token.toString());
            AuthUserDto userDto = AuthUserDto.convertFrom(user);

            userDto.setRoles(permissionList);
            authUser.setUser(userDto);
            return authUser;

        } catch (Throwable throwable) {
            log.error("登陆失败", throwable);
            throw new BusException(throwable.getMessage());
        }



//        User user = this.findBy("userName", userName);
//        if (Objects.isNull(user)) {
//            throw new BusException("用户名或密码不正确");
//        }
//        String shaPassword = SecureUtil.sha256(password);
//        if (!shaPassword.equals(user.getPassword())) {
//            throw new BusException("用户名或密码不正确");
//        }
//
//        String token = this.redisService.createAndSetUserToken(user);
//
//
//        // 查询对应的权限
//        List<Permission> permissionList = this.userMapper.findPermissions(user.getId());
//
//        AuthUser authUser = new AuthUser();
//        authUser.setToken(token);
//
//        AuthUserDto userDto = AuthUserDto.convertFrom(user);
//        userDto.setRoles(permissionList.stream().map(Permission::getName).collect(Collectors.toList()));
//
//
//        authUser.setUser(userDto);
//        return authUser;


    }


    public void updateUser(UserEditDto userDto, Long tenantId) {
        User user = userDto.convertTo();

        user.setFirstPinyin(PinyinUtil.getAllFirstLetter(user.getRealName()));
        user.setFullPinyin(PinyinUtil.getPinYin(user.getRealName()));
        this.update(user);
        // 保存对应的，用户角色关系
        this.roleUserMapper.untieRole(userDto.getId());

        tieRoleUser(userDto, userDto.getId(), tenantId);

        this.redisService.evict("menu");

    }

    public void saveUser(UserEditDto userDto, Long tenantId) {
        User user = userDto.convertTo();
        user.setTenantId(tenantId);
        user.setFirstPinyin(PinyinUtil.getAllFirstLetter(user.getRealName()));
        user.setFullPinyin(PinyinUtil.getPinYin(StringUtils.trimToEmpty(user.getRealName())));

        // 设置默认密码
        user.setPassword(systemConfig.getDefaultPassword());
        this.save(user);
        tieRoleUser(userDto, user.getId(), tenantId);

    }

    private void tieRoleUser(UserEditDto userDto, Long id, Long tenantId) {

        if (CollectionUtils.isEmpty(userDto.getRoleIds())) {
            return;
        }
        List<RoleUser> roleUsers = userDto.getRoleIds().stream().map(item -> {
            RoleUser roleUser = new RoleUser();
            roleUser.setRoleId(item);
            roleUser.setUserId(id);
            roleUser.setTenantId(tenantId);
            return roleUser;
        }).collect(Collectors.toList());
        this.roleUserService.save(roleUsers);
    }

    public AuthUserDto getUserInfo(Long id) {
        // 查询对应的权限
        List<String> permissionList = this.userMapper.findPermissions(id);

        AuthUserDto userDto = AuthUserDto.convertFrom(this.findById(id));
        userDto.setRoles(permissionList);

        return userDto;

    }

    public List<UserDto> findList(UserQueryDto userQueryDto) {
        return this.userMapper.findList(userQueryDto);
    }

    public Set<String> findPermissionListByUserId(Long userId) {

        List<String> permissions = this.userMapper.findPermissions(userId);
        return new HashSet<>(permissions);
    }

    public void approve(Long tenantId) {
        this.userMapper.approve(tenantId);
    }

    public void deny(Long tenantId) {
        this.userMapper.deny(tenantId);
    }

    public User findByUsername(String userName) {
        return this.findBy("userName", userName);
    }

    public void deleteUserById(Long id) {
        this.deleteById(id);

        // 删除角色人员关系
        this.roleUserService.deleteByUserId(id);
    }

    public AuthUser login(String userName, String password, String code, Long tenantId) {

        String shaPassword = SecureUtil.sha256(password);
        UsernamePasswordToken shiroToken = new UsernamePasswordToken(userName, shaPassword);
        Subject subject = SecurityUtils.getSubject();

        try {
            subject.login(shiroToken);

            Serializable token = subject.getSession().getId();
            User user = this.findBy("userName", userName);
            this.redisService.createAndSetUserToken(user, token.toString());
            List<String> permissionList = this.userMapper.findPermissions(user.getId());
            AuthUser authUser = new AuthUser();
            authUser.setToken(token.toString());
            AuthUserDto userDto = AuthUserDto.convertFrom(user);

            userDto.setRoles(permissionList);
            authUser.setUser(userDto);


            if (StringUtils.isNotBlank(code)) {
                ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.MA_CONF, tenantId);
                if (Objects.isNull(configDto) || Objects.isNull(configDto.getMaConfigDto())) {
                    throw new BusException("请先配置好微信小程序相关参数！");
                }
                OpenIdDto openIdDto = wechatMaApi.getOpenId(configDto.getMaConfigDto().getAppId(), code);


                if (Objects.isNull(openIdDto) || cn.weiyisoft.platform.base.util.StringUtils.isBlank(openIdDto.getOpenid())) {
                    throw new BusException("获取openid不成功，请检查参数配置");
                }
//                String openId = this.weixinService.getOpenId(code);


                user.setOpenId(openIdDto.getOpenid());

                //删除其他openId绑定, 也就是说openId只同时绑定一个user
                this.userMapper.removeOpenIdBinding(openIdDto.getOpenid());
            }

            this.update(user);

            return authUser;

        } catch (Throwable throwable) {
            log.error("登陆失败", throwable);
            throw new BusException(throwable.getMessage());
        }


//        User user = this.findBy("username", userName);
//        if (Objects.isNull(user)) {
//            throw new BusException("用户名或密码不正确");
//        }
//        String shaPassword = SecureUtil.sha256(password);
//        if (!shaPassword.equals(user.getPassword())) {
//            throw new BusException("用户名或密码不正确");
//        }



//        return this.redisService.createAndSetUserToken(user);
    }

    public String autoLogin(String code, Long tenantId) {

        ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.MA_CONF, tenantId);
        if (Objects.isNull(configDto) || Objects.isNull(configDto.getMaConfigDto())) {
            throw new BusException("请先配置好微信小程序相关参数！");
        }
        OpenIdDto openIdDto = wechatMaApi.getOpenId(configDto.getMaConfigDto().getAppId(), code);

        if (Objects.isNull(openIdDto) || cn.weiyisoft.platform.base.util.StringUtils.isBlank(openIdDto.getOpenid())) {
            throw new BusException("获取openid不成功，请检查参数配置");
        }

//        String openId = this.weixinService.getOpenId(code);

        User user = this.userMapper.getUserByOpenId(openIdDto.getOpenid());

        if (Objects.isNull(user)) {
            throw new BusException(ResultCode.BUS_OPEN_ID_NOT_BINDED,"未绑定微信");
        }

        return this.redisService.createAndSetUserToken(user);
    }

    public void logout(String token) {
        if (StringUtils.isBlank(token)) {
            return;
        }
        this.redisService.logout(token);
    }

    @Transactional(readOnly = true)
    public List<String> findPermissions(Long id) {
        return this.userMapper.findPermissions(id);
    }


    public List<Long> filterUserByDept(List<Long> userIds, List<String> deptCodeArr) {
        return this.userMapper.filterUserByDept(userIds, deptCodeArr);

    }


    public List<UserDto> findListByRoleId(Long roleId, Long tenantId) {
        return this.userMapper.findListByRoleId(roleId, tenantId);
    }

    public User createAdmin(Tenant tenant, TenantEditDto tenantEditDto, Long deptId) {

        if (StringUtils.isNoneBlank(tenantEditDto.getLogin())) {
            User existsUser = this.findByUsername(tenantEditDto.getLogin());
            if (Objects.nonNull(existsUser)) {
                // 已存在了账号，不允许新增
                throw new BusException("您好，该登陆账号已存在，请重新输入");
            }
        }

        User user = new User();
        user.setUserName(tenantEditDto.getLogin());

        user.setPassword(SecureUtil.sha256(tenantEditDto.getPassword()));
        user.setEmail("");
        user.setPhone("");
        user.setIsEnabled(YesOrNo.YES.getYesOrNoInt());
        user.setCreateTime(MyDateUtil.currentTimestamp());
        user.setTenantId(tenant.getId());
        user.setTenantName(tenant.getName());
//        user.setFirstPinyin();
//        user.setFullPinyin();
        user.setSortBy(99);
        user.setDeptId(deptId);
        user.setRealName(String.join("", tenant.getName(), "管理员"));




        this.save(user);

        return user;


    }

    public List<UserDto> findListByRoleName(String name) {
        return this.userMapper.findListByRoleName(name);
    }
}
