package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseQueryDto;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.wms.entity.StorehouseUser;
import cn.weiyisoft.platform.domain.wms.service.StockpileService;
import cn.weiyisoft.platform.domain.wms.service.StorehouseUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseDto;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/storehouse")
@Api(value = "StorehouseController", tags = "StorehouseController", description = "仓库模块")
public class StorehouseController {

    @Autowired
    private StorehouseService storehouseService;

    @Autowired
    private StorehouseUserService storehouseUserService;

    @Autowired
    private RoleService roleService;


    @Autowired
    private StockpileService stockpileService;

    @AdminLog("查询仓库")
    @GetMapping(value = "/storehouseList")
    @ApiOperation("查询仓库")
    @RequiresPermissions(value = {"ADMIN", "STOREHOUSE_SELECT", "SALESORDER_SELECT", "PURCHASEORDER_SELECT", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<StorehouseDto>> storehouseList(
        @Validated PageParameter pageParameter,
        @Validated StorehouseQueryDto storehouseQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            storehouseQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        // 是否老板层级的角色
        boolean isBoss = this.roleService.isBoss(AdminSessionHolder.getUserId());
        if (!isBoss) {
            // 不是boss级别的人员，只能看到自己的客户以及公共的客户
            storehouseQueryDto.setIsBoss(0);
            storehouseQueryDto.setCurrentUserId(AdminSessionHolder.getUserId());
        }
        List<StorehouseDto> list = this.storehouseService.list(storehouseQueryDto, pageParameter);
        list.forEach(item->{
                List<Long> longs=storehouseUserService.getStorehouseUserByStorehouseId(item.getId());
                item.setStorehouseUserList(longs);

        });

        PageInfo<StorehouseDto> storehousePageInfo = new PageInfo<>(list);

        return R.success(storehousePageInfo);
    }

    @AdminLog("新增仓库")
    @PostMapping(value = "/add")
    @ApiOperation("新增仓库")
    @RequiresPermissions(value = {"ADMIN", "STOREHOUSE_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody StorehouseEditDto storehouseEditDto){
        if (Objects.nonNull(storehouseEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Storehouse storehouse = storehouseEditDto.convertTo();
        storehouse.setCreateTime(MyDateUtil.currentTimestamp());
        storehouse.setCreateUserName(AdminSessionHolder.getUserName());
        storehouse.setFirstPinyin(PinyinUtil.getAllFirstLetter(storehouse.getName()));
        storehouse.setFullPinyin(PinyinUtil.getPinYin(storehouse.getName()));
        storehouse.setTenantId(AdminSessionHolder.getTenantId());


        this.storehouseService.save(storehouse);

        //保存仓库关联绑定人员
        saveStorehouseUser(storehouseEditDto, storehouse);

        return R.success();
    }

    @AdminLog("修改仓库")
    @PutMapping(value = "/edit")
    @ApiOperation("修改仓库")
    @RequiresPermissions(value = {"ADMIN", "STOREHOUSE_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody StorehouseEditDto storehouseEditDto){
        if (Objects.isNull(storehouseEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Storehouse storehouse = storehouseEditDto.convertTo();
        storehouse.setUpdateTime(MyDateUtil.currentTimestamp());
        storehouse.setUpdateUserName(AdminSessionHolder.getUserName());
        storehouse.setFirstPinyin(PinyinUtil.getAllFirstLetter(storehouse.getName()));
        storehouse.setFullPinyin(PinyinUtil.getPinYin(storehouse.getName()));
        storehouseService.update(storehouse);


        this.stockpileService.updateStorehouse(storehouse.getId(), storehouse.getName());

        //先移除
        storehouseUserService.deleteByStorehouseId(storehouse.getId());
        //保存仓库关联绑定人员
        saveStorehouseUser(storehouseEditDto, storehouse);

        return R.success();
    }


    //保存仓库关联绑定人员
    private void saveStorehouseUser(@RequestBody @Validated StorehouseEditDto storehouseEditDto, Storehouse storehouse) {
        if(CollectionUtils.isNotEmpty(storehouseEditDto.getStorehouseUserList())){
            List<StorehouseUser> storehouseUsers = storehouseEditDto.getStorehouseUserList().stream().map(item -> {
                StorehouseUser storehouseUser=new StorehouseUser();
                storehouseUser.setStorehouseId(storehouse.getId());
                storehouseUser.setUserId(item);
                storehouseUser.setUpdateTime(MyDateUtil.currentTimestamp());
                storehouseUser.setUpdateUserName(AdminSessionHolder.getUserName());
                storehouseUser.setCreateTime(MyDateUtil.currentTimestamp());
                storehouseUser.setCreateUserName(AdminSessionHolder.getUserName());
                storehouseUser.setTenantId(AdminSessionHolder.getTenantId());
                storehouseUser.setDeptId(AdminSessionHolder.getDeptId());
                return storehouseUser;
            }).collect(Collectors.toList());

            this.storehouseUserService.save(storehouseUsers);
        }
    }


    @AdminLog("批量删除仓库")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除仓库")
    @RequiresPermissions(value = {"ADMIN", "STOREHOUSE_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        storehouseService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除仓库")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除仓库")
    @RequiresPermissions(value = {"ADMIN", "STOREHOUSE_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "仓库id", required = true, example = "1") @NotNull(message = "仓库id不允许为空") @RequestParam Long id){
        storehouseService.logicalDeleteById(id);
        return R.success();
    }
}
