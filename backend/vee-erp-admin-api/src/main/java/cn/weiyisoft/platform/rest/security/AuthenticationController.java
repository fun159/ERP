package cn.weiyisoft.platform.rest.security;


import cn.hutool.core.util.IdUtil;
import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.AuthUser;
import cn.weiyisoft.platform.domain.sys.dto.AuthUserDto;
import cn.weiyisoft.platform.domain.sys.dto.ImgResult;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.awt.*;
import java.util.Objects;

@RestController
@RequestMapping("adminapi/security/auth")
@Api(value = "AuthenticationController", tags = "AuthenticationController", description = "安全模块")
@Slf4j
@Validated
public class AuthenticationController {

    @Autowired
    private UserService userService;

    @Autowired
    private RedisService redisService;

    @Value("${spring.profiles.active}")
    private String env;

    /**
     * 登录授权
     * @return
     */
    @IgnoreAuth
    @PostMapping("/login")
    @ApiOperation("管理员账号密码登陆")
    public Result<AuthUser> login(@ApiParam(name="userName", value = "登陆账号", required = true) @NotBlank(message = "登陆账号不允许为空") @RequestParam String userName,
                                  @ApiParam(name = "password", value = "密码",  required = true) @NotBlank(message = "密码不允许为空") @RequestParam String password,
                                  @ApiParam(name = "uuid", value = "唯一标识",  required = true) @NotBlank(message = "唯一标识不允许为空") @RequestParam String uuid,
                                  @ApiParam(name = "validateCode", value = "验证码",  required = true) @NotBlank(message = "验证码不允许为空") @RequestParam String validateCode){


        String cacheCode = this.redisService.getValidateCode(uuid);
        if (Objects.isNull(validateCode)) {
            throw new BusException("验证码已过期");
        }

        if (!Objects.equals(validateCode.toLowerCase(), cacheCode.toLowerCase())) {
            throw new BusException("验证码不正确");
        }

        AuthUser authUser = this.userService.login(userName, password);
        if (Objects.equals(authUser.getUser().getUserName(), AdminSessionHolder.SUPER_ADMIN)) {
            // 超级管理员的权限
            authUser.getUser().getRoles().add("ADMIN");
        }
        return R.success(authUser);
    }


    /**
     * 登录授权
     * @return
     */
    @IgnoreAuth
    @PostMapping("/loginTest")
    @ApiOperation("管理员账号密码登陆（测试用）")
    public Result<AuthUser> loginTest(@ApiParam(name="userName", value = "登陆账号", required = true) @NotBlank(message = "登陆账号不允许为空") @RequestParam String userName,
                                  @ApiParam(name = "password", value = "密码",  required = true) @NotBlank(message = "密码不允许为空") @RequestParam String password){

        if (Objects.equals(env, "pro")) {
            throw new BusException("生产环境不允许调用此接口");
        }

        AuthUser authUser = this.userService.login(userName, password);
        if (Objects.equals(authUser.getUser().getUserName(), AdminSessionHolder.SUPER_ADMIN)) {
            // 超级管理员的权限
            authUser.getUser().getRoles().add("ADMIN");
        }
        return R.success(authUser);
    }


    /**
     * 获取用户信息
     * @return
     */
    @GetMapping(value = "/userInfo")
    @ApiOperation("获取用户信息")
    public Result<AuthUserDto> getUserInfo(){
        UserSession userSession = AdminSessionHolder.getUserSession();
        AuthUserDto dto = this.userService.getUserInfo(userSession.getId());

        if (Objects.equals(dto.getUserName(), AdminSessionHolder.SUPER_ADMIN)) {
            // 超级管理员的权限
            dto.getRoles().add("ADMIN");
        }

        return R.success(dto);
    }


    /**
     * 获取用户信息
     * @return
     */
    @IgnoreAuth
    @GetMapping(value = "/unauth")
    @ApiOperation("未登录")
    public Result<String> unauth(){
        return R.fail(ResultCode.UNAUTHORIZATION, "没有权限");
    }

    @IgnoreAuth
    @ApiOperation("获取验证码")
    @GetMapping(value = "/code")
    public Result<ImgResult> getCode(){
        // 算术类型 https://gitee.com/whvse/EasyCaptcha
//        ArithmeticCaptcha captcha = new ArithmeticCaptcha(111, 36);
//        // 几位数运算，默认是两位
//        captcha.setLen(2);
//        // 获取运算的结果：5


        SpecCaptcha specCaptcha = new SpecCaptcha(111, 36, 4);
        // 设置字体
        specCaptcha.setFont(new Font("Verdana", Font.PLAIN, 32));  // 有默认字体，可以不用设置
        // 设置类型，纯数字、纯字母、字母数字混合
        specCaptcha.setCharType(Captcha.TYPE_ONLY_NUMBER);
        String result = specCaptcha.text();
        String uuid = IdUtil.simpleUUID();
        redisService.setValidateCode(uuid, result);
        return R.success(new ImgResult(specCaptcha.toBase64(), uuid));
    }
}
