package cn.weiyisoft.platform.rest.maindata;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryQueryDto;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserDto;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserQueryDto;
import cn.weiyisoft.platform.domain.wms.service.CategoryUserService;
import com.google.common.collect.ImmutableMap;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.maindata.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotNull;
import java.util.Map;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/category")
@Api(value = "CategoryController", tags = "CategoryController", description = "类目模块")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryUserService categoryUserService;


    @AdminLog("查询类目")
    @GetMapping(value = "/categoryList")
    @ApiOperation("查询类目")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<CategoryDto>> categoryList(
        @Validated PageParameter pageParameter,
        @Validated CategoryQueryDto categoryQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            categoryQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        List<CategoryDto> list = this.categoryService.list(categoryQueryDto, pageParameter);

        /*list.stream().forEach(item->{
            List<Long> userIds = categoryUserService.list(CategoryUserQueryDto.builder().categoryId(item.getId()).build())
                    .stream().map(CategoryUserDto::getUserId).collect(Collectors.toList());
            item.setUserIds(userIds);
        });*/
        PageInfo<CategoryDto> categoryPageInfo = new PageInfo<>(list);
        return R.success(categoryPageInfo);
    }

    @AdminLog("类目树")
    @GetMapping(value = "/tree")
    @ApiOperation("类目树")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_SELECT"}, logical = Logical.OR)
    public Result<Map<String, Set<CategoryDto>>> tree(
            @Validated CategoryQueryDto categoryQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            categoryQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        List<CategoryDto> list = this.categoryService.list(categoryQueryDto);


        Set<CategoryDto> deptTree = this.categoryService.buildTree(list);

        deptTree.forEach(item->{
            List<Long> userIds = categoryUserService.list(CategoryUserQueryDto.builder().categoryId(item.getId()).build())
                    .stream().map(CategoryUserDto::getUserId).collect(Collectors.toList());
            item.setUserIds(userIds);
        });


        return R.success(ImmutableMap.of("list", deptTree));
    }

    @AdminLog("新增类目")
    @PostMapping(value = "/add")
    @ApiOperation("新增类目")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_ADD"}, logical = Logical.OR)
    public Result<String> create(@Validated @RequestBody CategoryEditDto categoryEditDto){
        if (Objects.nonNull(categoryEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Category category = categoryEditDto.convertTo();
        category.setCreateTime(MyDateUtil.currentTimestamp());
        category.setCreateUserName(AdminSessionHolder.getUserName());
        category.setFirstPinyin(PinyinUtil.getAllFirstLetter(category.getName()));
        category.setFullPinyin(PinyinUtil.getPinYin(category.getName()));
        category.setTenantId(AdminSessionHolder.getTenantId());

        this.categoryService.create(category, categoryEditDto);

        this.categoryUserService.bindUsers(category.getId(), categoryEditDto.getUserIds(), AdminSessionHolder.getUserId(), AdminSessionHolder.getTenantId(), false);


        return R.success();
    }

    @AdminLog("修改类目")
    @PutMapping(value = "/edit")
    @ApiOperation("修改类目")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody CategoryEditDto categoryEditDto){
        if (Objects.isNull(categoryEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Category category = categoryEditDto.convertTo();
        category.setUpdateTime(MyDateUtil.currentTimestamp());
        category.setUpdateUserName(AdminSessionHolder.getUserName());
        category.setFirstPinyin(PinyinUtil.getAllFirstLetter(category.getName()));
        category.setFullPinyin(PinyinUtil.getPinYin(category.getName()));

        if (Objects.equals(category.getPid(), category.getId())) {
            throw new BusException("父级类目不允许选择自己！");
        }

        categoryService.updateIncludeChildren(category, categoryEditDto);

        this.categoryUserService.bindUsers(category.getId(), categoryEditDto.getUserIds(), AdminSessionHolder.getUserId(), AdminSessionHolder.getTenantId(), true);
        return R.success();
    }

    @AdminLog("批量删除类目")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除类目")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        categoryService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除类目")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除类目")
    @RequiresPermissions(value = {"ADMIN", "CATEGORY_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "类目id", required = true, example = "1") @NotNull(message = "类目id不允许为空") @RequestParam Long id){
        categoryService.logicalDeleteById(id);
        return R.success();
    }
}