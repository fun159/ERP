package cn.weiyisoft.platform.domain.maindata.dto.category;

import cn.weiyisoft.platform.domain.maindata.entity.Category;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class CategoryDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "父id")
    private Long pid;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;


    @ApiModelProperty(value = "子类目列表")
    private List<CategoryDto> children;

    @ApiModelProperty(value = "label")
    public String getLabel() {
        return name;
    }



    @ApiModelProperty(value = "绑定人员")
    private List<Long> userIds;


    @ApiModelProperty(value = "是否公共类目")
    private Integer isPublic;

    /**
    * 实体转dto
    *
    * @return
    */
    public Category convertTo() {
        return  new CategoryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param category
    * @return
    */
    public static CategoryDto convertFrom(Category category) {

        CategoryDto categoryDto = new CategoryDtoConvert().reverse().convert(category);

        return categoryDto;

    }


    private static class CategoryDtoConvert extends  Converter<CategoryDto, Category> {


        @Override
        protected Category doForward(CategoryDto categoryDto) {
            Category category = new Category();
            BeanUtils.copyProperties(categoryDto, category);
            return category;
        }

        @Override
        protected CategoryDto doBackward(Category category) {
            CategoryDto categoryDto = new CategoryDto();
            BeanUtils.copyProperties(category, categoryDto);
            return categoryDto;
        }
    }
}