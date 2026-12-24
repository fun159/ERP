package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryDto;
import cn.weiyisoft.platform.domain.maindata.dto.category.CategoryQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
* @author lai
* @date 2020-02-19
*/
@Mapper
public interface CategoryMapper extends CommonMapper<Category> {

    List<CategoryDto> list(CategoryQueryDto categoryQueryDto);

    @Select("select * from maindata_category where name =#{name}")
    List<Category> findByName(@Param("name") String name);

    @Select("select * from maindata_category where pid = #{pid}")
    List<Category> findByPid(@Param("pid") Long pid);

    void batchUpdateIsPublic(@Param("categoryIds") List<Long> categoryIds,@Param("isPublic") int isPublic);
}