package cn.weiyisoft.platform.domain.maindata.dto.category;

import cn.weiyisoft.platform.domain.maindata.entity.Category;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.List;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class CategoryEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "父id")
    private Long pid;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "是否公共类目")
    private Integer isPublic;


    @ApiModelProperty(value = "绑定人员")
    private List<Long> userIds;





    /**
    * 实体转dto
    *
    * @return
    */
    public Category convertTo() {
        return  new CategoryEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param category
    * @return
    */
    public static CategoryEditDto convertFrom(Category category) {

        CategoryEditDto categoryEditDto = new CategoryEditDtoConvert().reverse().convert(category);

        return categoryEditDto;

    }


    private static class CategoryEditDtoConvert extends  Converter<CategoryEditDto, Category> {


        @Override
        protected Category doForward(CategoryEditDto categoryEditDto) {
            Category category = new Category();
            BeanUtils.copyProperties(categoryEditDto, category);
            return category;
        }

        @Override
        protected CategoryEditDto doBackward(Category category) {
            CategoryEditDto categoryEditDto = new CategoryEditDto();
            BeanUtils.copyProperties(category, categoryEditDto);
            return categoryEditDto;
        }
    }
}