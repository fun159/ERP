package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import cn.weiyisoft.platform.domain.maindata.service.CategoryService;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserDto;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.CategoryUser;
import cn.weiyisoft.platform.domain.wms.dao.CategoryUserMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2021-01-21
*/
@Slf4j
@Service
@Transactional
public class CategoryUserService extends AbstractService<CategoryUser> {
    @Autowired
    private CategoryUserMapper categoryUserMapper;

    @Autowired
    private CategoryService categoryService;

    @Transactional(readOnly = true)
    public List<CategoryUserDto> list(CategoryUserQueryDto categoryUserQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.categoryUserMapper.list(categoryUserQueryDto);
    }

    @Transactional(readOnly = true)
    public List<CategoryUserDto> list(CategoryUserQueryDto categoryUserQueryDto) {
        return this.categoryUserMapper.list(categoryUserQueryDto);
    }

    @Transactional(readOnly = true)
    public CategoryUserDto categoryUserInfo(Long id) {
        CategoryUser categoryUser = this.findById(id);
        return CategoryUserDto.convertFrom(categoryUser);
    }

    public void bindUsers(Long categoryId, List<Long> userIds, Long userId, Long tenantId, Boolean isUpdate) {
        if (isUpdate) {
            this.categoryUserMapper.deleteByCategoryId(categoryId);
        }

        if (CollectionUtils.isEmpty(userIds)) {
            return;
        }

        List<Long> childrenIds = this.categoryService.allChildren(categoryId).stream().map(Category::getId).collect(Collectors.toList());
        childrenIds.add(categoryId);


        List<CategoryUser> categoryUsers = userIds.stream().map(item -> childrenIds.stream().map(allCategoryId -> {
            CategoryUser categoryUser = new CategoryUser();
            categoryUser.setCategoryId(allCategoryId);
            categoryUser.setUserId(item);
            categoryUser.setCreateTime(MyDateUtil.currentTimestamp());
            categoryUser.setTenantId(tenantId);
            return categoryUser;

        }).collect(Collectors.toList())).flatMap(Collection::stream).collect(Collectors.toList());

        this.save(categoryUsers);


    }
}