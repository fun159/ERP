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
public class CategoryUserQueryDto implements Serializable {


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
        return  new CategoryUserQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param categoryUser
    * @return
    */
    public static CategoryUserQueryDto convertFrom(CategoryUser categoryUser) {

        CategoryUserQueryDto categoryUserQueryDto = new CategoryUserQueryDtoConvert().reverse().convert(categoryUser);

        return categoryUserQueryDto;

    }


    private static class CategoryUserQueryDtoConvert extends  Converter<CategoryUserQueryDto, CategoryUser> {


        @Override
        protected CategoryUser doForward(CategoryUserQueryDto categoryUserQueryDto) {
            CategoryUser categoryUser = new CategoryUser();
            BeanUtils.copyProperties(categoryUserQueryDto, categoryUser);
            return categoryUser;
        }

        @Override
        protected CategoryUserQueryDto doBackward(CategoryUser categoryUser) {
            CategoryUserQueryDto categoryUserQueryDto = new CategoryUserQueryDto();
            BeanUtils.copyProperties(categoryUser, categoryUserQueryDto);
            return categoryUserQueryDto;
        }
    }
}