package cn.weiyisoft.platform.domain.wms.dto.spu;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.spuAttribute.SpuAttributeDto;
import cn.weiyisoft.platform.domain.wms.entity.Spu;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;


/**
 * @author lai
 * @date 2020-02-20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SpuImportDto implements Serializable {


    @NotBlank(message = "商品名称不允许为空")
    @Excel(name = "商品名称*", width = 30)
    @ApiModelProperty(value = "商品名称")
    private String name;

    @Excel(name = "货号", width = 30)
    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @NotBlank(message = "分类不允许为空")
    @Excel(name = "分类*", width = 30)
    @ApiModelProperty(value = "分类*")
    private String categoryName;



    @NotBlank(message = "单位不允许为空")
    @Excel(name = "单位*", width = 30)
    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @Excel(name = "品牌", width = 30)
    @ApiModelProperty(value = "品牌")
    private String brandName;


    @Excel(name = "商品描述", width = 30)
    @ApiModelProperty(value = "商品描述")
    private String remark;


    @Excel(name = "规格", width = 30)
    @ApiModelProperty(value = "规格")
    private String specification;


    @Excel(name = "条码", width = 30)
    @ApiModelProperty(value = "条码")
    private String barcode;


    @ApiModelProperty(value = "售价")
    @Excel(name = "售价*", width = 30)
    private BigDecimal retailPrice;


    @ApiModelProperty(value = "进价")
    @Excel(name = "进货价*", width = 30)
    private BigDecimal buyPrice;



    @ApiModelProperty(value = "批发价")
    @Excel(name = "批发价*", width = 30)
    private BigDecimal batchPrice;

    @Excel(name="仓库")
    private String storehouseName;


    @Excel(name="库存*")
    private BigDecimal quantity;

    private Long storehouseId;


    private String spuSn;

    private String skuSn;

    private Long tenantId;


    private String errorMsg;


    //类目id
    private Long categoryId;

    //品牌id
    private Long brandId;

    //供货商id
    private Long supplierId;

    /**
     * 实体转dto
     *
     * @return
     */
    public Spu convertTo() {
        return  new SpuImportDtoConvert().convert(this);
    }

    /**
     * dto转实体
     *
     * @param spu
     * @return
     */
    public static SpuImportDto convertFrom(Spu spu) {

        SpuImportDto spuImportDto = new SpuImportDtoConvert().reverse().convert(spu);

        return spuImportDto;

    }


    private static class SpuImportDtoConvert extends  Converter<SpuImportDto, Spu> {


        @Override
        protected Spu doForward(SpuImportDto spuImportDto) {
            Spu spu = new Spu();
            BeanUtils.copyProperties(spuImportDto, spu);
            return spu;
        }

        @Override
        protected SpuImportDto doBackward(Spu spu) {
            SpuImportDto spuImportDto = new SpuImportDto();
            BeanUtils.copyProperties(spu, spuImportDto);
            return spuImportDto;
        }
    }
}