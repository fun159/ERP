package cn.weiyisoft.platform.domain.wms.dto.categoryUser;

import cn.weiyisoft.platform.domain.wms.entity.CategoryUser;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2021-01-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CategoryUserEditDto implements Serializable {
    @ApiModelProperty(value = "类目人员表id")
    private Long id;

    @NotNull(message = "类目id不允许为空")
    @ApiModelProperty(value = "类目id", required = true)
    private Long categoryId;

    @NotNull(message = "人员id不允许为空")
    @ApiModelProperty(value = "人员id", required = true)
    private Long userId;


    /**
    * 实体转dto
    *
    * @return
    */
    public CategoryUser convertTo() {
        return  new CategoryUserEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param categoryUser
    * @return
    */
    public static CategoryUserEditDto convertFrom(CategoryUser categoryUser) {

        CategoryUserEditDto categoryUserEditDto = new CategoryUserEditDtoConvert().reverse().convert(categoryUser);

        return categoryUserEditDto;

    }


    private static class CategoryUserEditDtoConvert extends  Converter<CategoryUserEditDto, CategoryUser> {


        @Override
        protected CategoryUser doForward(CategoryUserEditDto categoryUserEditDto) {
            CategoryUser categoryUser = new CategoryUser();
            BeanUtils.copyProperties(categoryUserEditDto, categoryUser);
            return categoryUser;
        }

        @Override
        protected CategoryUserEditDto doBackward(CategoryUser categoryUser) {
            CategoryUserEditDto categoryUserEditDto = new CategoryUserEditDto();
            BeanUtils.copyProperties(categoryUser, categoryUserEditDto);
            return categoryUserEditDto;
        }
    }
}