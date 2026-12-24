package cn.weiyisoft.platform.rest.sys;


import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.sys.dto.MenuDto;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.domain.sys.dto.vo.MenuVo;
import cn.weiyisoft.platform.domain.sys.entity.Menu;
import cn.weiyisoft.platform.domain.sys.service.MenuService;
import com.google.common.collect.Maps;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.hibernate.id.IdentifierGenerator.ENTITY_NAME;

@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/menu")
@Api(value = "MenuController", tags = "MenuController", description = "菜单模块")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @Autowired
    private RedisService redisService;


    /**
     * 构建前端路由所需要的菜单
     *
     * @return
     */
    @GetMapping(value = "/build")
    @ApiOperation("获取菜单")
    public Result<List<MenuVo>> buildMenus(){

        UserSession userSession = AdminSessionHolder.USER_SESSION.get();
        List<MenuDto> menuList = this.menuService.findByUserId(userSession.getId());

        List<MenuDto> menuDTOTree = (List<MenuDto>)menuService.buildTree(menuList).get("content");
        List<MenuVo> menuVos = menuService.buildMenus(menuDTOTree, null);
        return R.success(menuVos);
    }


    /**
     * 返回全部的菜单
     *
     * @return
     */
    @GetMapping(value = "/tree")
    @ApiOperation("返回全部菜单")
    public Result<Object> getMenuTree(){
        Map<String, Object> parameters = Maps.newHashMap();
        parameters.put("pid", 0L);
        if (!AdminSessionHolder.isSuperAdmin()) {
            // 不是超级管理员,只能看到属于自己的菜单
            parameters.put("tenantId", AdminSessionHolder.getTenantId());
        }

        List<MenuDto> menuList = this.menuService.findList(parameters);
        return R.success(menuService.getMenuTree(menuList, AdminSessionHolder.isSuperAdmin(), AdminSessionHolder.getUserId(), false));
    }

    /**
     * 返回全部的菜单及按钮
     * @return
     */
    @GetMapping(value = "/treeMenuAndBtn")
    @ApiOperation("返回全部菜单")
    public Result<Object> getMenuTreeAndBtn(){
        Map<String, Object> parameters = Maps.newHashMap();
        parameters.put("pid", 0L);
        if (!AdminSessionHolder.isSuperAdmin()) {
            // 不是超级管理员,只能看到属于自己商户的菜单
            // parameters.put("userId", AdminSessionHolder.getUserId());
            parameters.put("tenantId", AdminSessionHolder.getTenantId());
        }

        parameters.put("includeBtn", "1");

        List<MenuDto> menuList = this.menuService.findList(parameters);
        return R.success(menuService.getMenuTree(menuList, AdminSessionHolder.isSuperAdmin(), AdminSessionHolder.getTenantId(), true));
    }


    @GetMapping(value = "/menuList")
    @ApiOperation("查询菜单")
    public Result<Map> menuList(@RequestParam(required = false) String name){

        Map<String, Object> parameters = Maps.newHashMap();
        parameters.put("name", name);
        if (!AdminSessionHolder.isSuperAdmin()) {
            // 不是超级管理员,只能看到属于自己的菜单
            parameters.put("tenantId", AdminSessionHolder.getTenantId());
        }

        parameters.put("includeBtn", "1");

        List<MenuDto> menuDtoList = this.menuService.findList(parameters);

//        List<Menu> menuList = menuService.findListBy("name", name);

        return R.success(menuService.buildTree2(menuDtoList));
    }


    @RequiresPermissions(value = {"ADMIN",  "MENU_ADD"}, logical = Logical.OR)
    @AdminLog("新增菜单")
    @PostMapping(value = "/add")
    @ApiOperation("新增菜单")
    public Result<String> create(@Validated @ModelAttribute MenuDto resources){
        if (resources.getId() != null) {
            throw new BusException("A new "+ ENTITY_NAME +" cannot already have an ID");
        }

        if (StringUtils.isNotBlank(resources.getPath())) {
            List<Menu> exists = this.menuService.findListBy("path", resources.getPath());
            if (CollectionUtils.isNotEmpty(exists)) {
                throw new BusException("路由路径重复，请重新配置");
            }
        }
        Menu menu = resources.convertTo();
        menu.setCreateUserName(AdminSessionHolder.getUserName());
        this.menuService.save(menu);
        this.redisService.evict("menu");
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN", "MENU_EDIT"}, logical = Logical.OR)
    @AdminLog("修改菜单")
    @PutMapping(value = "/edit")
    @ApiOperation("修改菜单")
    public Result<String> edit(@Validated(MenuDto.Update.class) @ModelAttribute MenuDto resources){
        if (StringUtils.isNotBlank(resources.getPath())) {
            List<Menu> exists = this.menuService.findListBy("path", resources.getPath());
            if (CollectionUtils.isNotEmpty(exists)) {
                if (exists.size() >=2) {
                    throw new BusException("路由路径重复，请重新配置");
                }
                Menu menu = exists.get(0);
                if (!Objects.equals(menu.getId(), resources.getId())) {
                    throw new BusException("路由路径重复，请重新配置");
                }
            }
        }
        menuService.update(resources.convertTo());
        this.redisService.evict("menu");
        return R.success();
    }

    @RequiresPermissions(value = {"ADMIN",  "MENU_DELETE"}, logical = Logical.OR)
    @AdminLog("删除菜单")
    @ApiOperation("删除菜单")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@ApiParam(name="id", value = "菜单id", required = true, example = "1") @NotNull(message = "id不允许为空") @RequestParam Long id){
        this.menuService.deleteCascade(id);
        this.redisService.evict("menu");
        return R.success();
    }

}
