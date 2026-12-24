package cn.weiyisoft.platform.domain.wms.dto.spu;

import cn.weiyisoft.platform.domain.wms.dto.sku.SkuEditDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeEditDto;
import cn.weiyisoft.platform.domain.wms.entity.Spu;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.List;

import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-20
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SpuEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "类目id列表")
    private List<Long> categorys;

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

    @ApiModelProperty(value = "渠道(0：国内，1：国外)")
    private String channel;

    @ApiModelProperty(value = "图片")
    private String imgUrl;

    @ApiModelProperty(value = "备注")
    private String remark;


    @ApiModelProperty(value = "规格列表")
    private List<SkuEditDto> skuEditDtoList = Lists.newArrayList();


    @ApiModelProperty(value = "属性列表")
    private List<SpuAttributeEditDto> spuAttributeEditDtos = Lists.newArrayList();










    /**
    * 实体转dto
    *
    * @return
    */
    public Spu convertTo() {
        return  new SpuEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param spu
    * @return
    */
    public static SpuEditDto convertFrom(Spu spu) {

        SpuEditDto spuEditDto = new SpuEditDtoConvert().reverse().convert(spu);

        return spuEditDto;

    }


    private static class SpuEditDtoConvert extends  Converter<SpuEditDto, Spu> {


        @Override
        protected Spu doForward(SpuEditDto spuEditDto) {
            Spu spu = new Spu();
            BeanUtils.copyProperties(spuEditDto, spu);
            return spu;
        }

        @Override
        protected SpuEditDto doBackward(Spu spu) {
            SpuEditDto spuEditDto = new SpuEditDto();
            BeanUtils.copyProperties(spu, spuEditDto);
            return spuEditDto;
        }
    }
}