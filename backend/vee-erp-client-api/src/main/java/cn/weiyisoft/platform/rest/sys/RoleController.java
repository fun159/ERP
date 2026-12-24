package cn.weiyisoft.platform.rest.sys;


import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.aop.security.SessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.service.MenuService;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tk.mybatis.mapper.entity.Condition;
import tk.mybatis.mapper.entity.Example;

import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("api/role")
@Api(value = "RoleController", tags = "RoleController", description = "角色模块")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private MenuService menuService;


    @Autowired
    private RedisService redisService;


    @IgnoreAuth
    @GetMapping(value = "/roleList")
    @ApiOperation("查询角色")
    public Result<List<RoleDto>> roleList(@ApiParam(name="searchText", value = "搜索关键字") @RequestParam(required = false) String searchText,
                                          @ApiParam(name="tenantId", value = "商户id", required = true) @NotNull(message = "商户id不允许为空") @RequestParam Long tenantId){

        List<RoleDto> roleDtos = this.roleService.searchRoleList(searchText, tenantId);
        return R.success(roleDtos);

    }


}
