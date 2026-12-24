package cn.weiyisoft.platform.domain.wms.dto.spu;

import cn.weiyisoft.platform.domain.wms.entity.Spu;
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
* @date 2020-02-20
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SpuQueryDto implements Serializable {


    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "名称（精确查询）")
    private String fullName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "类目_id")
    private Long categoryId;

    @ApiModelProperty(value = "类目")
    private String categoryName;

    @ApiModelProperty(value = "品牌id")
    private Long brandId;

    @ApiModelProperty(value = "品牌名称")
    private String brandName;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "渠道")
    private String channel;

    @ApiModelProperty(value = "图片")
    private String imgUrl;

    @ApiModelProperty(value = "备注")
    private String remark;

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


    @ApiModelProperty(value = "搜索条件（品名/货号/品牌/条码）")
    private String searchTxt;


    @ApiModelProperty(value = "是否老板级别（0：否，1：是）")
    private Integer isBoss;

    @ApiModelProperty(value = "当前用户id")
    private Long currentUserId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Spu convertTo() {
        return  new SpuQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param spu
    * @return
    */
    public static SpuQueryDto convertFrom(Spu spu) {

        SpuQueryDto spuQueryDto = new SpuQueryDtoConvert().reverse().convert(spu);

        return spuQueryDto;

    }


    private static class SpuQueryDtoConvert extends  Converter<SpuQueryDto, Spu> {


        @Override
        protected Spu doForward(SpuQueryDto spuQueryDto) {
            Spu spu = new Spu();
            BeanUtils.copyProperties(spuQueryDto, spu);
            return spu;
        }

        @Override
        protected SpuQueryDto doBackward(Spu spu) {
            SpuQueryDto spuQueryDto = new SpuQueryDto();
            BeanUtils.copyProperties(spu, spuQueryDto);
            return spuQueryDto;
        }
    }
}