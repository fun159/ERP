package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dao.TenantMenuMapper;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuEditDto;
import cn.weiyisoft.platform.domain.sys.dto.tenantMenu.TenantMenuQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-04-28
*/
@Slf4j
@Service
@Transactional
public class TenantMenuService extends AbstractService<TenantMenu> {

    // 商户初始化权限
    public static List<Long> INIT_MENU_LIST = Arrays.asList(
            1L, 2L, 3L, 6L, 7L, 78L, 79L, 80L, 81L, 82L, 83L, 173L, 174L, 175L, 176L, 177L,
            309L, 315L, 316L, 317L, 318L, 319L, 320L, 321L,
            322L, 323L, 324L, 325L, 326L, 327L, 328L, 329L,
            330L, 331L, 332L, 333L, 334L, 335L, 336L, 337L,
            338L, 339L, 340L, 341L, 342L, 343L, 344L, 345L,
            348L, 349L, 350L, 351L, 352L, 353L, 354L, 355L,
            356L, 357L, 360L, 361L, 362L, 363L, 364L, 365L,
            366L, 367L, 368L, 369L, 370L, 371L, 372L, 373L,
            374L, 375L, 381L, 383L, 384L, 385L, 386L, 387L,
            388L, 394L, 401L, 402L, 403L, 404L, 405L, 406L,
            407L, 408L, 409L, 410L, 411L, 412L, 413L, 418L,
            424L, 425L, 426L, 427L, 428L, 429L, 444L, 445L, 452L, 453L);

    @Autowired
    private TenantMenuMapper tenantMenuMapper;

    @Transactional(readOnly = true)
    public List<TenantMenuDto> list(TenantMenuQueryDto tenantMenuQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.tenantMenuMapper.list(tenantMenuQueryDto);
    }

    @Transactional(readOnly = true)
    public List<TenantMenuDto> list(TenantMenuQueryDto tenantMenuQueryDto) {
        return this.tenantMenuMapper.list(tenantMenuQueryDto);
    }

    @Transactional(readOnly = true)
    public TenantMenuDto tenantMenuInfo(Long id) {
        TenantMenu tenantMenu = this.findById(id);
        return TenantMenuDto.convertFrom(tenantMenu);
    }

    public void saveMenu(TenantMenuEditDto tenantMenuEditDto) {
        this.tenantMenuMapper.deleteByTenantId(tenantMenuEditDto.getTenantId());

        List<TenantMenu> tenantMenus = tenantMenuEditDto.getMenuIds().stream().map(item -> {
            TenantMenu tenantMenu = new TenantMenu();
            tenantMenu.setMenuId(item);
            tenantMenu.setTenantId(tenantMenuEditDto.getTenantId());
            return tenantMenu;
        }).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(tenantMenus)) {
            this.save(tenantMenus);
        }

    }

    public Set<Long> findMenuIdsByTenantId(Long tenantId) {
        return this.tenantMenuMapper.findMenuIdsByTenantId(tenantId);
    }


    public void deleteByTenantId(Long tenantId) {
        this.tenantMenuMapper.deleteByTenantId(tenantId);
    }

    /**
     * 初始化商户权限
     *
     * @param tenant
     */
    public void initTenantMenus(Tenant tenant) {
        List<TenantMenu> tenantMenus = INIT_MENU_LIST.stream().map(item -> {
            TenantMenu tenantMenu = new TenantMenu();
            tenantMenu.setMenuId(item);
            tenantMenu.setTenantId(tenant.getId());
            return tenantMenu;
        }).collect(Collectors.toList());

        this.save(tenantMenus);

    }


    /**
     * 初始化商户权限
     *
     * @param tenantId
     * @param menuList
     */
    public void initTenantMenus(Long tenantId, List<Long> menuList) {
        List<TenantMenu> tenantMenus = menuList.stream().map(item -> {
            TenantMenu tenantMenu = new TenantMenu();
            tenantMenu.setMenuId(item);
            tenantMenu.setTenantId(tenantId);
            return tenantMenu;
        }).collect(Collectors.toList());

        this.save(tenantMenus);

    }
}