package cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail;

import cn.weiyisoft.platform.domain.wms.entity.SalesOrderDetail;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;


/**
* @author lai
* @date 2020-03-04
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOrderDetailDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "销售单id")
    private Long orderId;

    @ApiModelProperty(value = "销售单单号")
    private String orderSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "销售价格")
    private BigDecimal price;

    @ApiModelProperty(value = "销售数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "备注")
    private String remark;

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

    @ApiModelProperty(value = "显示商品名称（给客户看，如打印页面）")
    private String displayGoodsName;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "外币价格")
    private BigDecimal foreignPrice;

    /**
    * 实体转dto
    *
    * @return
    */
    public SalesOrderDetail convertTo() {
        return  new SalesOrderDetailDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param salesOrderDetail
    * @return
    */
    public static SalesOrderDetailDto convertFrom(SalesOrderDetail salesOrderDetail) {

        SalesOrderDetailDto salesOrderDetailDto = new SalesOrderDetailDtoConvert().reverse().convert(salesOrderDetail);

        return salesOrderDetailDto;

    }


    private static class SalesOrderDetailDtoConvert extends  Converter<SalesOrderDetailDto, SalesOrderDetail> {


        @Override
        protected SalesOrderDetail doForward(SalesOrderDetailDto salesOrderDetailDto) {
            SalesOrderDetail salesOrderDetail = new SalesOrderDetail();
            BeanUtils.copyProperties(salesOrderDetailDto, salesOrderDetail);
            return salesOrderDetail;
        }

        @Override
        protected SalesOrderDetailDto doBackward(SalesOrderDetail salesOrderDetail) {
            SalesOrderDetailDto salesOrderDetailDto = new SalesOrderDetailDto();
            BeanUtils.copyProperties(salesOrderDetail, salesOrderDetailDto);
            return salesOrderDetailDto;
        }
    }
}
