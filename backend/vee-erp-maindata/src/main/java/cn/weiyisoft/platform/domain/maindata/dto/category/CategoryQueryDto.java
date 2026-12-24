package cn.weiyisoft.platform.domain.maindata.dto.category;

import cn.weiyisoft.platform.domain.maindata.entity.Category;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-19
*/
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@ApiModel
public class CategoryQueryDto implements Serializable {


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

    @ApiModelProperty(value = "是否公共类目")
    private Integer isPublic;

    /**
    * 实体转dto
    *
    * @return
    */
    public Category convertTo() {
        return  new CategoryQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param category
    * @return
    */
    public static CategoryQueryDto convertFrom(Category category) {

        CategoryQueryDto categoryQueryDto = new CategoryQueryDtoConvert().reverse().convert(category);

        return categoryQueryDto;

    }


    private static class CategoryQueryDtoConvert extends  Converter<CategoryQueryDto, Category> {


        @Override
        protected Category doForward(CategoryQueryDto categoryQueryDto) {
            Category category = new Category();
            BeanUtils.copyProperties(categoryQueryDto, category);
            return category;
        }

        @Override
        protected CategoryQueryDto doBackward(Category category) {
            CategoryQueryDto categoryQueryDto = new CategoryQueryDto();
            BeanUtils.copyProperties(category, categoryQueryDto);
            return categoryQueryDto;
        }
    }
}