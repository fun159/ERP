package cn.weiyisoft.platform.domain.maindata.dto.brand;

import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class BrandEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @NotNull(message = "排序不允许为空")
    @ApiModelProperty(value = "排序")
    private Integer sortBy;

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


    /**
    * 实体转dto
    *
    * @return
    */
    public Brand convertTo() {
        return  new BrandEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param brand
    * @return
    */
    public static BrandEditDto convertFrom(Brand brand) {

        BrandEditDto brandEditDto = new BrandEditDtoConvert().reverse().convert(brand);

        return brandEditDto;

    }


    private static class BrandEditDtoConvert extends  Converter<BrandEditDto, Brand> {


        @Override
        protected Brand doForward(BrandEditDto brandEditDto) {
            Brand brand = new Brand();
            BeanUtils.copyProperties(brandEditDto, brand);
            return brand;
        }

        @Override
        protected BrandEditDto doBackward(Brand brand) {
            BrandEditDto brandEditDto = new BrandEditDto();
            BeanUtils.copyProperties(brand, brandEditDto);
            return brandEditDto;
        }
    }
}