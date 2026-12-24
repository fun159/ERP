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


/**
* @author lai
* @date 2021-01-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class CategoryUserDto implements Serializable {

    @ApiModelProperty(value = "类目人员表id")
    private Long id;

    @ApiModelProperty(value = "类目id")
    private Long categoryId;

    @ApiModelProperty(value = "人员id")
    private Long userId;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public CategoryUser convertTo() {
        return  new CategoryUserDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param categoryUser
    * @return
    */
    public static CategoryUserDto convertFrom(CategoryUser categoryUser) {

        CategoryUserDto categoryUserDto = new CategoryUserDtoConvert().reverse().convert(categoryUser);

        return categoryUserDto;

    }


    private static class CategoryUserDtoConvert extends  Converter<CategoryUserDto, CategoryUser> {


        @Override
        protected CategoryUser doForward(CategoryUserDto categoryUserDto) {
            CategoryUser categoryUser = new CategoryUser();
            BeanUtils.copyProperties(categoryUserDto, categoryUser);
            return categoryUser;
        }

        @Override
        protected CategoryUserDto doBackward(CategoryUser categoryUser) {
            CategoryUserDto categoryUserDto = new CategoryUserDto();
            BeanUtils.copyProperties(categoryUser, categoryUserDto);
            return categoryUserDto;
        }
    }
}