package cn.weiyisoft.platform.domain.sys.service;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.domain.sys.dao.DeptMapper;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptDto;
import cn.weiyisoft.platform.domain.sys.dto.dept.DeptQueryDto;
import cn.weiyisoft.platform.domain.sys.entity.Dept;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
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
* @date 2020-02-17
*/
@Slf4j
@Service
@Transactional
public class DeptService extends AbstractService<Dept> {

    // 根组织id
    public static Long ROOT_DEPT_ID = 0L;


    @Autowired
    private DeptMapper deptMapper;

    @Transactional(readOnly = true)
    public List<DeptDto> list(DeptQueryDto deptQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.deptMapper.list(deptQueryDto);
    }

    @Transactional(readOnly = true)
    public List<DeptDto> list(DeptQueryDto deptQueryDto) {
        return this.deptMapper.list(deptQueryDto);
    }

    public Set<DeptDto> buildTree(List<DeptDto> deptDtos) {
        Set<DeptDto> trees = new LinkedHashSet<>();
        Set<DeptDto> depts= new LinkedHashSet<>();
        List<String> deptNames = deptDtos.stream().map(DeptDto::getName).collect(Collectors.toList());
        boolean isChild;
        for (DeptDto deptDtoFirst : deptDtos) {
            isChild = false;
            if ("0".equals(deptDtoFirst.getPid().toString())) {
                trees.add(deptDtoFirst);
            }
            for (DeptDto deptDtoSec : deptDtos) {
                if (deptDtoSec.getPid().equals(deptDtoFirst.getId())) {
                    isChild = true;
                    if (deptDtoFirst.getChildren() == null) {
                        deptDtoFirst.setChildren(new ArrayList<>());
                    }
                    deptDtoFirst.getChildren().add(deptDtoSec);
                }
            }
            if(isChild) {
                depts.add(deptDtoFirst);
            } else if(!deptNames.contains(this.findNameById(deptDtoFirst.getPid()))) {
                depts.add(deptDtoFirst);
            }
        }

        if (CollectionUtils.isEmpty(trees)) {
            trees = depts;
        }

        return CollectionUtils.isEmpty(trees) ? new LinkedHashSet<>(deptDtos) : trees;


    }

    private String findNameById(Long id) {
        Dept dept = this.findById(id);
        if (Objects.isNull(dept)) {
            return "";
        }
        return dept.getName();
    }

    public boolean create(Dept dept) {


        Long pid = dept.getPid();
        if (Objects.equals(pid, 0L)) {
            dept.setLevel(1);
        } else {
            setLevenAndCode(dept);
        }

        return this.save(dept) > 0;

    }

    private void setLevenAndCode(Dept dept) {
        Dept pDept = this.findById(dept.getPid());
        if (Objects.isNull(pDept)) {
            throw new BusException("父部门不存在");
        }
        dept.setLevel(pDept.getLevel() + 1);
        Long maxCode = this.maxChildrenCode(dept.getPid());
        if (Objects.isNull(maxCode)) {
            dept.setCode(String.format("%s001", pDept.getCode()));
        } else {
            dept.setCode(String.valueOf(maxCode + 1));
        }
    }

    private Long maxChildrenCode(Long pid) {
        return this.deptMapper.maxChildrenCode(pid);
    }

    public List<Dept> findByTenantIdAndName(String name, Long tenantId) {
        return this.deptMapper.findByTenantIdAndName(name, tenantId);
    }

    public int modify(Dept dept) {
        Dept entity = this.findById(dept.getId());
        if (Objects.isNull(entity)) {
            throw new BusException("部门不存在");
        }
        if (!Objects.equals(entity.getPid(), dept.getPid())) {
            setLevenAndCode(dept);
        }

        return this.update(dept);
    }

    public List<Dept> findChildrenByCode(String code) {
        return this.deptMapper.findChildrenByCode(code);
    }

    public Dept findByCode(String deptCode) {
        return this.findBy("code", deptCode);
    }

    public List<Long> findParentIds(Long deptId) {
        List<Long> ids = Lists.newArrayList();
        ids.add(this.findParentId(ids, deptId));


        return ids;
    }


    private Long findParentId(List<Long> ids, Long deptId) {
        Dept dept = this.findById(deptId);
        if (Objects.nonNull(dept.getPid()) && !Objects.equals(0L, dept.getPid())) {
            ids.add(this.findParentId(ids, dept.getPid()));
        }
        return deptId;
    }

    public Dept creatCompany(Tenant tenant) {

        Dept dept = new Dept();
        dept.setPid(ROOT_DEPT_ID);
        dept.setName(tenant.getName());
        dept.setLevel(1);
        dept.setSortBy(99);
        dept.setRemark("创建商户时自动生成");
        dept.setIsDeleted(YesOrNo.NO.getYesOrNoInt());
        dept.setFirstPinyin(PinyinUtil.getAllFirstLetter(dept.getName()));
        dept.setFullPinyin(PinyinUtil.getPinYin(dept.getName()));
        dept.setCreateTime(MyDateUtil.currentTimestamp());
        dept.setUpdateTime(MyDateUtil.currentTimestamp());
        dept.setCreateUserName("superadmin");
        dept.setTenantId(tenant.getId());



        Long maxCode = this.maxChildrenCode(dept.getPid());
        dept.setCode(String.valueOf(maxCode + 1));


        this.save(dept);

        return dept;

    }
}