package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserDto;
import cn.weiyisoft.platform.domain.wms.dto.categoryUser.CategoryUserQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.CategoryUser;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2021-01-21
*/
@Mapper
public interface CategoryUserMapper extends CommonMapper<CategoryUser> {

    List<CategoryUserDto> list(CategoryUserQueryDto categoryUserQueryDto);

    @Delete("delete from wms_category_user where category_id = #{categoryId}")
    void deleteByCategoryId(@Param("categoryId") Long categoryId);

}