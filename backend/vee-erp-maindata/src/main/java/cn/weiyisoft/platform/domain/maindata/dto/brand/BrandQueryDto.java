package cn.weiyisoft.platform.domain.maindata.dto.brand;

import cn.weiyisoft.platform.domain.maindata.entity.Brand;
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
 * @date 2020-02-18
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class BrandQueryDto implements Serializable {


    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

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

    /**
     * 实体转dto
     *
     * @return
     */
    public Brand convertTo() {
        return new BrandQueryDtoConvert().convert(this);
    }

    /**
     * dto转实体
     *
     * @param brand
     * @return
     */
    public static BrandQueryDto convertFrom(Brand brand) {

        BrandQueryDto brandQueryDto = new BrandQueryDtoConvert().reverse().convert(brand);

        return brandQueryDto;

    }


    private static class BrandQueryDtoConvert extends Converter<BrandQueryDto, Brand> {


        @Override
        protected Brand doForward(BrandQueryDto brandQueryDto) {
            Brand brand = new Brand();
            BeanUtils.copyProperties(brandQueryDto, brand);
            return brand;
        }

        @Override
        protected BrandQueryDto doBackward(Brand brand) {
            BrandQueryDto brandQueryDto = new BrandQueryDto();
            BeanUtils.copyProperties(brand, brandQueryDto);
            return brandQueryDto;
        }
    }
}