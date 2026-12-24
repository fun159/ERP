package cn.weiyisoft.platform.domain.wms.dto.spu;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuEditDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeDto;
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

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.List;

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
public class SpuDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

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


    @ApiModelProperty(value = "规格列表")
    private List<SkuDto> skudtos = Lists.newArrayList();


    @ApiModelProperty(value = "属性列表")
    private List<SpuAttributeDto> spuAttributeDtos = Lists.newArrayList();


    @ApiModelProperty(value = "类目id列表")
    private List<Long> categorys;

    @ApiModelProperty("总库存")
    private BigDecimal totalStock;


    @ApiModelProperty("总库存")
    public String getTotalStockStr() {
        return BigDecimalUtil.formatMoney(this.totalStock);
    }

    @ApiModelProperty("最低价格")
    private BigDecimal mixPrice;

    @ApiModelProperty("最高价格")
    private BigDecimal maxPrice;

    /**
    * 实体转dto
    *
    * @return
    */
    public Spu convertTo() {
        return  new SpuDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param spu
    * @return
    */
    public static SpuDto convertFrom(Spu spu) {

        SpuDto spuDto = new SpuDtoConvert().reverse().convert(spu);

        return spuDto;

    }


    private static class SpuDtoConvert extends  Converter<SpuDto, Spu> {


        @Override
        protected Spu doForward(SpuDto spuDto) {
            Spu spu = new Spu();
            BeanUtils.copyProperties(spuDto, spu);
            return spu;
        }

        @Override
        protected SpuDto doBackward(Spu spu) {
            SpuDto spuDto = new SpuDto();
            BeanUtils.copyProperties(spu, spuDto);
            return spuDto;
        }
    }
}