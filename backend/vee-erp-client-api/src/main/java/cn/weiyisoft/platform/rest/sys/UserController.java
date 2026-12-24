package cn.weiyisoft.platform.rest.sys;


import cn.hutool.crypto.SecureUtil;
import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.aop.security.SessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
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
import com.google.common.collect.Lists;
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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.weiyisoft.platform.base.core.result.ResultCode.BUS_TOKEN_INVALID;

@Slf4j
@Validated
@RestController
@RequestMapping("api/user")
@Api(value = "UserController", tags = "UserController", description = "用户模块")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private DeptService deptService;


    @Autowired
    private RedisService redisService;



    @IgnoreAuth
    @GetMapping(value = "/userList")
    @ApiOperation("查询用户")
    public Result<Page<UserDto>> userList(@ApiParam(name="searchText", value = "搜索关键字") @RequestParam(required = false) String searchText,
                                          @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId,
                                          @Validated PageParameter pageParameter){

        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));

        UserQueryDto queryDto = UserQueryDto.builder().tenantId(tenantId).searchText(searchText).build();

        PageInfo<UserDto> userPageInfo = new PageInfo<>(this.userService.findList(queryDto));


        Page<UserDto> userDtoPage = new Page<>();
        BeanUtils.copyProperties(userPageInfo, userDtoPage);
        return R.success(userDtoPage);
    }

    @IgnoreAuth
    @GetMapping(value = "/findByDeptId")
    @ApiOperation("根据组织编码查询用户")
    public Result<List<UserDto>> findByDeptId(
            @ApiParam(name="deptCode", value = "组织编辑", required = true) @NotBlank(message = "组织编辑不允许为空") @RequestParam String deptCode,
            @ApiParam(name="isCascade", value = "是否级联查询（默认为否）") @RequestParam(required = false) Boolean isCascade,
            @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId
            ){
        UserQueryDto.UserQueryDtoBuilder queryDtoBuilder = UserQueryDto.builder().tenantId(tenantId);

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

    @IgnoreAuth
    @GetMapping(value = "/checkToken")
    @ApiOperation("检查token合法性")
    public Result<UserSession> checkToken(@ApiParam(name="token", value = "token", required = true) @NotNull(message = "token不允许为空") @RequestParam String token){

        UserSession userSession = this.redisService.checkAndGetUser(token);
        if (Objects.isNull(userSession)) {
            throw new BusException(BUS_TOKEN_INVALID, "token验证失败");
        }

        return R.success(userSession);
    }


    @IgnoreAuth
    @GetMapping(value = "/findListByRoleId")
    @ApiOperation("根据角色id获取用户列表")
    public Result<List<UserDto>> findListByRoleId(
                                          @ApiParam(name="roleId", value = "角色id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long roleId,
                                          @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId){


        List<UserDto> userList = this.userService.findListByRoleId(roleId, tenantId);

        return R.success(userList);
    }

}
