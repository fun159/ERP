package cn.weiyisoft.platform.rest.sys;

import cn.hutool.crypto.SecureUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.RequestUtil;
import cn.weiyisoft.platform.domain.sys.dto.ResetPassDto;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.domain.sys.dto.user.UserDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserEditDto;
import cn.weiyisoft.platform.domain.sys.dto.user.UserQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.DeptService;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import cn.weiyisoft.platform.domain.tools.service.OssService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/user")
@Api(value = "UserController", tags = "UserController", description = "用户模块")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private OssService ossService;

    @Value("${spring.profiles.active}")
    private String env;

    @Autowired
    private DeptService deptService;


    @RequiresPermissions(value = {"ADMIN",  "USER_SELECT", "SALESORDER_SELECT", "PURCHASEORDER_SELECT", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    @GetMapping(value = "/userList")
    @ApiOperation("查询用户")
    public Result<Page<UserDto>> getUsers(
            @Validated PageParameter pageParameter,
            @Validated UserQueryDto userQueryDto){

        if (Objects.nonNull(userQueryDto.getDeptId())) {
            Dept dept = this.deptService.findById(userQueryDto.getDeptId());
            if (Objects.nonNull(dept)) {
                List<Dept> depts = this.deptService.findChildrenByCode(dept.getCode());
                userQueryDto.setDeptIds(depts.stream().map(Dept::getId).collect(Collectors.toList()));
            }
            userQueryDto.setDeptId(null);
        }

        if (!AdminSessionHolder.isSuperTenant()) {
            userQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));

        PageInfo<UserDto> userPageInfo = new PageInfo<>(this.userService.findList(userQueryDto));

        Page<UserDto> userDtoPage = new Page<>();
        BeanUtils.copyProperties(userPageInfo, userDtoPage);
        userDtoPage.setList(userPageInfo.getList().stream().map(userDto->{
            List<Role> roles = this.roleService.findByUserId(userDto.getId());
            userDto.setRoles(roles);
            return userDto;
        }).collect(Collectors.toList()));
        return R.success(userDtoPage);
    }


    @RequiresPermissions(value = {"ADMIN", "USER_CREATE"}, logical = Logical.OR)
    @AdminLog("新增用户")
    @PostMapping(value = "/add")
    @ApiOperation("新增用户")
    public Result<String> create(@Validated @RequestBody UserEditDto resources){

        List<User> userList = this.userService.findListBy("userName", resources.getUserName());
        if (!CollectionUtils.isEmpty(userList)) {
            throw new BusException("用户名重复，请改用其它用户名");
        }
        resources.setCreateTime(new Timestamp(System.currentTimeMillis()));


        this.userService.saveUser(resources, AdminSessionHolder.getTenantId());

        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN",  "USER_EDIT"}, logical = Logical.OR)
    @AdminLog("修改用户")
    @PutMapping(value = "/edit")
    @ApiOperation("修改用户")
    public Result<String> update(@Validated @RequestBody UserEditDto resources){
        userService.updateUser(resources, AdminSessionHolder.getTenantId());
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN",  "USER_DELETE"}, logical = Logical.OR)
    @AdminLog("删除用户")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除用户")
    public Result<String> delete(@ApiParam(name="id", value = "id", required = true, example = "1") @NotNull(message = "id不允许为空") @RequestParam Long id){

        userService.deleteUserById(id);
        return R.success();
    }

    /**
     * 验证密码
     * @param user
     * @return
     */
    @PostMapping(value = "/validPass")
    @ApiOperation("验证密码")
    public Result<String> validPass(User user){

        User userEntity = this.userService.findById(AdminSessionHolder.getUserId());
        String shaPassword = SecureUtil.sha256(user.getPassword());

        if (Objects.isNull(userEntity) || !Objects.equals(userEntity.getPassword(), shaPassword)) {
            throw new BusException("用户名或密码不正确");
        }

        return R.success();
    }

    @ApiOperation("账号密码登陆(小程序)")
    @PostMapping("/login")
    @IgnoreAuth
    public Result<String> login(@ApiParam(name="userName", value = "登陆账号", required = true) @NotBlank(message = "登陆账号不允许为空") @RequestParam String userName,
                                @ApiParam(name = "password", value = "密码",  required = true) @NotBlank(message = "密码不允许为空") @RequestParam String password,
                                @ApiParam(name = "code", value = "code") @RequestParam(required = false) String code,
                                @ApiParam(name = "tenantId", value = "商户id") @RequestParam(required = false) Long tenantId
    ) {
        tenantId = Objects.nonNull(tenantId) ? tenantId : AdminSessionHolder.SUPER_TENANT;
        String token = this.userService.login(userName, password, code, tenantId).getToken();

        return R.success(token);
    }

    @ApiOperation("账号密码登陆(小程序)使用Code获取openId自动登陆")
    @PostMapping("/autoLogin")
    @IgnoreAuth
    public Result<String> autoLogin(
            @ApiParam(name = "code", value = "code", required = true) @NotBlank(message = "微信code不允许为空") @RequestParam String code,
            @ApiParam(name = "tenantId", value = "商户id") @RequestParam(required = false) Long tenantId

    ) {

        tenantId = Objects.nonNull(tenantId) ? tenantId : AdminSessionHolder.SUPER_TENANT;

        String token = this.userService.autoLogin(code, tenantId);

        return R.success(token);
    }

    /**
     * 修改密码
     * @param resetPassDto
     * @return
     */
    @PostMapping(value = "/updatePass")
    @ApiOperation("修改密码")
    public Result<String> updatePass(ResetPassDto resetPassDto){

        User userEntity = this.userService.findById(AdminSessionHolder.getUserId());
        String shaPassword = SecureUtil.sha256(resetPassDto.getOldPassword());

        if (Objects.isNull(userEntity) || !Objects.equals(userEntity.getPassword(), shaPassword)) {
            throw new BusException("用户名或密码不正确");
        }

        userEntity.setPassword(SecureUtil.sha256(resetPassDto.getNewPassword()));
        this.userService.update(userEntity);

        return R.success();
    }

    /**
     * 修改头像
     * @param file
     * @return
     */
    @PostMapping(value = "/updateAvatar")
    @ApiOperation("修改头像")
    public Result<String> updateAvatar(@RequestParam MultipartFile file) throws Exception {

        User userEntity = this.userService.findById(AdminSessionHolder.getUserId());

        String url = "";

        url = ossService.upload(file);


        userEntity.setAvatar(url);
        this.userService.update(userEntity);

        return R.success();
    }

    @ApiOperation("退出登陆")
    @GetMapping("/logout")
    public Result<String> logout() {

        HttpServletRequest req = RequestUtil.getHttpServletRequest();
        String token = req.getHeader("token");
        this.userService.logout(token);

        return R.success();
    }

    @ApiOperation("用户信息")
    @GetMapping("/userInfo")
    public Result<UserDto> userInfo() {
        UserSession user = AdminSessionHolder.getUserSession();

        UserDto dto = new UserDto();
        dto.setUserName(user.getUserName());
        dto.setAvatar("");
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getMobile());
        dto.setRealName(user.getRealName());

        List<String> permissionList = this.userService.findPermissions(user.getId());
        dto.setUserPermission(String.join(",", permissionList));

        return R.success(dto);
    }


    @GetMapping(value = "/findByDeptId")
    @ApiOperation("根据组织编码查询用户")
    public Result<List<UserDto>> findByDeptId(
            @ApiParam(name="deptCode", value = "组织编辑", required = true) @NotBlank(message = "组织编辑不允许为空") @RequestParam String deptCode,
            @ApiParam(name="isCascade", value = "是否级联查询（默认为否）") @RequestParam(required = false) Boolean isCascade
    ){
        UserQueryDto.UserQueryDtoBuilder queryDtoBuilder = UserQueryDto.builder().tenantId(AdminSessionHolder.getTenantId());

        if (Objects.nonNull(isCascade) && isCascade) {
            // 需要级联查询
            List<Dept> depts = this.deptService.findChildrenByCode(deptCode);
            queryDtoBuilder.deptIds(depts.stream().map(Dept::getId).collect(Collectors.toList()));
        } else {
            // 只查当前组织下的用户
            Dept dept = this.deptService.findByCode(deptCode);
            if (Objects.isNull(dept)) {
                return R.success(Collections.emptyList());
            }
            queryDtoBuilder.deptId(dept.getId());

        }

        List<UserDto> userDtoList = this.userService.findList(queryDtoBuilder.build());
        return R.success(userDtoList);
    }



}
