package cn.weiyisoft.platform.domain.sys.service;


import cn.hutool.core.util.StrUtil;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.dao.MenuMapper;
import cn.weiyisoft.platform.domain.sys.dto.MenuDto;
import cn.weiyisoft.platform.domain.sys.dto.vo.MenuMetaVo;
import cn.weiyisoft.platform.domain.sys.dto.vo.MenuVo;
import cn.weiyisoft.platform.domain.sys.entity.Menu;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2019-03-29
*/
@Transactional
@Service
public class MenuService extends AbstractService<Menu> {
    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private RoleService roleService;


//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public List<MenuDto> findByUserId(Long id) {
        return this.menuMapper.findByUserId(id);
    }

//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public Map buildTree(List<MenuDto> menuDtos) {
        List<MenuDto> trees = menuDtos.stream()
                .filter(item -> Objects.equals(item.getPid(), 0L))
                .map(item -> findChildren(item, menuDtos))
                .collect(Collectors.toList());
        Map map = new HashMap();
        map.put("content", trees.size() == 0 ? menuDtos : trees);
        map.put("totalElements", menuDtos.size());
        return map;
    }

    private MenuDto findChildren(MenuDto parent, List<MenuDto> menuDtos) {
        for (MenuDto child : menuDtos) {
            if (Objects.equals(parent.getId(), child.getPid())) {
                if (parent.getChildren() == null) {
                    parent.setChildren(new ArrayList<>());
                }
                parent.getChildren().add(findChildren(child, menuDtos));
            }
        }
        return parent;
    }

//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public Map buildTree2(List<MenuDto> menuDtos) {
        List<MenuDto> trees = Lists.newArrayList();

        for (MenuDto menuDto : menuDtos) {

            if ("0".equals(menuDto.getPid().toString())) {
                trees.add(menuDto);
            }

            for (MenuDto it : menuDtos) {
                if (it.getPid().equals(menuDto.getId())) {
                    if (menuDto.getChildren() == null) {
                        menuDto.setChildren(new ArrayList<>());
                    }
                    menuDto.getChildren().add(it);
                }
            }
        }
        Map map = new HashMap();
        map.put("list", trees.size() == 0 ? menuDtos : trees);
        map.put("total", menuDtos.size());
        return map;
    }

//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public List<MenuVo> buildMenus(List<MenuDto> menuDTOS, List<MenuVo> root) {
        List<MenuVo> list = new LinkedList<>();
        if (root == null) {
            root = list;
        }
        List<MenuVo> finalRoot = root;
        menuDTOS.forEach(menuDTO -> {
                if (menuDTO!=null){
                    List<MenuDto> children = menuDTO.getChildren();
                    MenuVo menuVo = new MenuVo();
                    menuVo.setName(StringUtils.isNoneBlank(menuDTO.getComponentName()) ? menuDTO.getComponentName() : menuDTO.getName());
                    menuVo.setPath(menuDTO.getPath());
                    menuVo.setHidden(menuDTO.getHidden());
                    menuVo.setType(menuDTO.getType());

                    // 如果不是外链
                    if (!Objects.equals(menuDTO.getIsFrame(), 1)) {

                        if (menuDTO.getPid().equals(0L)) {
                            //一级目录需要加斜杠，不然访问 会跳转404页面
                            menuVo.setPath("/" + menuDTO.getPath());
                            menuVo.setComponent(StrUtil.isEmpty(menuDTO.getComponent()) ? "Layout" : menuDTO.getComponent());
                        } else if (!StrUtil.isEmpty(menuDTO.getComponent())) {
                            menuVo.setComponent(menuDTO.getComponent());
                        }
                    }
                    menuVo.setMeta(new MenuMetaVo(menuDTO.getName(), menuDTO.getIcon(), !menuDTO.getCache()));
                    if(CollectionUtils.isNotEmpty(children)){
                        // 有子菜单，区分两种情况，一种是下级菜单是菜单，另一种是按钮
                        if (isButton(children)) {
                            // 如果是按钮，单独一个菜单
                            addButtonMenu(finalRoot, children, menuDTO.getPath());

                        } else {
                            menuVo.setRedirect("noredirect");
                            menuVo.setChildren(buildMenus(children, finalRoot));
                        }
                        menuVo.setAlwaysShow(false);

                    } else if(menuDTO.getPid().equals(0L)){
                        // 处理是一级菜单并且没有子菜单的情况
                        MenuVo menuVo1 = new MenuVo();
                        menuVo1.setMeta(menuVo.getMeta());
                        // 非外链
                        if(!Objects.equals(menuDTO.getIsFrame(), 1)){
                            menuVo1.setPath("index");
                            menuVo1.setName(menuVo.getName());
                            menuVo1.setComponent(menuVo.getComponent());
                        } else {
                            menuVo1.setPath(menuDTO.getPath());
                        }
                        menuVo.setName(null);
                        menuVo.setMeta(null);
                        menuVo.setComponent("Layout");
                        List<MenuVo> list1 = new ArrayList<MenuVo>();
                        list1.add(menuVo1);
                        menuVo.setChildren(list1);
                    }
                    list.add(menuVo);
                }
            }
        );
        return list;
    }

    /**
     * 添加按钮菜单
     *  @param list
     * @param children
     * @param parentPath
     */
    private void addButtonMenu(List<MenuVo> list, List<MenuDto> children, String parentPath) {
        for (MenuDto menuDto : children) {
            MenuVo childrenVo = new MenuVo();
            childrenVo.setPath(menuDto.getPath());
            childrenVo.setComponent(menuDto.getComponent());
            childrenVo.setName(StringUtils.isNoneBlank(menuDto.getComponentName()) ? menuDto.getComponentName() : menuDto.getName());
            childrenVo.setMeta(MenuMetaVo.builder().title(menuDto.getName()).build());

            MenuVo menuVo = new MenuVo();
            menuVo.setPath(String.format("/%sSelf", parentPath));
            menuVo.setComponent("Layout");
            menuVo.setHidden(true);
            menuVo.setType(menuVo.getType());
            menuVo.setRedirect("noredirect");
            menuVo.setName(menuDto.getName());
            menuVo.setChildren(Collections.singletonList(childrenVo));
            list.add(menuVo);
        }



    }

    private boolean isButton(List<MenuDto> children) {
        return children.stream().anyMatch(item -> Objects.equals(item.getType(), 2));
    }

//    private boolean isNotEmptyChildren(List<MenuDto> menuDTOList) {
//
//        Optional<MenuDto> menuDto = menuDTOList.stream().filter(item -> !item.getHidden()).findFirst();
//
//        return menuDto.isPresent();
//    }

    //    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public Object getMenuTree(List<MenuDto> menus, boolean isSupperAdmin, Long tenantId, boolean includeBtn) {
        List<Map<String,Object>> list = new LinkedList<>();
        menus.forEach(menu -> {
                    if (menu!=null){
                        Map<String, Object> parameters = Maps.newHashMap();
                        parameters.put("pid", menu.getId());
                        if (!isSupperAdmin) {
                            // 不是超级管理员,只能看到属于自己的菜单
                            parameters.put("tenantId", tenantId);
                        }
                        if (includeBtn) {
                            parameters.put("includeBtn", "1");
                        }
                        List<MenuDto> menuList = this.findList(parameters);
                        Map<String,Object> map = new HashMap<>();
                        map.put("id",menu.getId());
                        map.put("label",menu.getName());
                        if(menuList!=null && menuList.size()!=0){
                            map.put("children",getMenuTree(menuList, isSupperAdmin, tenantId, includeBtn));
                        }
                        list.add(map);
                    }
                }
        );
        return list;
    }

    @Transactional
    public void deleteCascade(Long id) {
        List<Menu> subMenuList = this.findListBy("pid", id);
        for (Menu menu : subMenuList) {
            // 删除与角色的关联关系
            this.roleService.untiedMenu(menu.getId());


            // 删除menu
            this.deleteById(menu.getId());
        }


        this.roleService.untiedMenu(id);
        this.deleteById(id);

    }

//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public Set<Menu> findMenusByRoleId(Long roleId) {

        return this.menuMapper.findByRoleId(roleId);
    }

//    @Cacheable("menu")
//    @CacheExpire(expire = 300)
    public Set<Menu> findMenusByRoleIdIncludeBtn(Long roleId) {

        return this.menuMapper.findByRoleIdIncludeBtn(roleId);
    }


    public List<MenuDto> findList(Map<String, Object> parameters) {
        return this.menuMapper.findList(parameters);
    }
}