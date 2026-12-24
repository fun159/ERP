package cn.weiyisoft.platform.domain.maindata.service;

import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.maindata.dao.CategoryMapper;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryDto;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-19
*/
@Slf4j
@Service
@Transactional
public class CategoryService extends AbstractService<Category> {
    @Autowired
    private CategoryMapper categoryMapper;



    @Transactional(readOnly = true)
    public List<CategoryDto> list(CategoryQueryDto categoryQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        List<CategoryDto> list = this.categoryMapper.list(categoryQueryDto);

        return list;
    }

    @Transactional(readOnly = true)
    public List<CategoryDto> list(CategoryQueryDto categoryQueryDto) {
        return this.categoryMapper.list(categoryQueryDto);
    }

    public Set<CategoryDto> buildTree(List<CategoryDto> list) {
        Set<CategoryDto> trees = new LinkedHashSet<>();
        Set<CategoryDto> depts= new LinkedHashSet<>();
        List<String> deptNames = list.stream().map(CategoryDto::getName).collect(Collectors.toList());
        boolean isChild;
        for (CategoryDto catetoryDtoFirst : list) {
            isChild = false;
            if ("0".equals(catetoryDtoFirst.getPid().toString())) {
                trees.add(catetoryDtoFirst);
            }
            for (CategoryDto catetoryDtoSec : list) {
                if (catetoryDtoSec.getPid().equals(catetoryDtoFirst.getId())) {
                    isChild = true;
                    if (catetoryDtoFirst.getChildren() == null) {
                        catetoryDtoFirst.setChildren(new ArrayList<>());
                    }
                    catetoryDtoFirst.getChildren().add(catetoryDtoSec);
                }
            }
            if(isChild) {
                depts.add(catetoryDtoFirst);
            } else if(!deptNames.contains(this.findNameById(catetoryDtoFirst.getPid()))) {
                depts.add(catetoryDtoFirst);
            }
        }

        if (CollectionUtils.isEmpty(trees)) {
            trees = depts;
        }

        return CollectionUtils.isEmpty(trees) ? new LinkedHashSet<>(list) : trees;

    }

    private String findNameById(Long pid) {
        Category category = this.findById(pid);
        if (Objects.nonNull(category)) {
            return category.getName();
        }
        return null;
    }


    /**
     * 按顺序返回类目三级id
     *
     * @param categoryId
     * @return
     */
    public List<Long> getCategoryIds(Long categoryId) {
        List<Long> categoryIds = Lists.newArrayList();

        categoryIds.add(this.recursionParentId(categoryIds, categoryId));
        return categoryIds;
    }

    /**
     * 递归查询上级类目
     *
     * @param categoryIds
     * @param categoryId
     * @return
     */
    private Long recursionParentId(List<Long> categoryIds, Long categoryId) {
        Category category = this.findById(categoryId);
        if (Objects.isNull(category)) {
            return categoryId;

        }
        if (Objects.nonNull(category.getPid()) && !Objects.equals(category.getPid(), 0L)) {
            categoryIds.add(this.recursionParentId(categoryIds, category.getPid()));
        }

        return categoryId;
    }


    /**
     * 获取所有后代节点
     *
     * @param pid
     * @return
     */
    public List<Category> allChildren(Long pid) {
        List<Category> children = Lists.newArrayList();
        List<Category> nextLevelChildren = this.findByPid(pid);
        if (!CollectionUtils.isEmpty(nextLevelChildren)) {
            nextLevelChildren.forEach(item->{
                children.addAll(this.allChildren(item.getId()));
            });
        }

        children.addAll(nextLevelChildren);
        return children;
    }

    private List<Category> findByPid(Long pid) {

        return this.categoryMapper.findByPid(pid);
    }

    public List<Category> findByName(String categoryName) {

        return this.categoryMapper.findByName(categoryName);
    }

    public void create(Category category, CategoryEditDto categoryEditDto) {

        int isPublic = YesOrNo.YES.getYesOrNoInt();

        if (!CollectionUtils.isEmpty(categoryEditDto.getUserIds())) {
            isPublic = YesOrNo.NO.getYesOrNoInt();
        }

        category.setIsPublic(isPublic);

        this.save(category);





    }

    public void updateIncludeChildren(Category category, CategoryEditDto categoryEditDto) {


        int isPublic = YesOrNo.YES.getYesOrNoInt();

        if (!CollectionUtils.isEmpty(categoryEditDto.getUserIds())) {
            isPublic = YesOrNo.NO.getYesOrNoInt();
        }
        category.setIsPublic(isPublic);
        this.update(category);

        List<Long> categoryIds = this.allChildren(category.getId()).stream().map(Category::getId).collect(Collectors.toList());


        if (!CollectionUtils.isEmpty(categoryIds)) {
            this.categoryMapper.batchUpdateIsPublic(categoryIds, isPublic);
        }



    }
}