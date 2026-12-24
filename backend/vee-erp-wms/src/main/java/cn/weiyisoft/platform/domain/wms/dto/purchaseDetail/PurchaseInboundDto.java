package cn.weiyisoft.platform.domain.wms.dto.purchaseDetail;

import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;


/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PurchaseInboundDto implements Serializable {

    @NotNull(message = "采购单id不允许为空")
    @ApiModelProperty(value = "采购单id", required = true)
    private Long orderId;

    @NotNull(message = "请选择仓库")
    @ApiModelProperty(value = "仓库id", required = true)
    private Long storehouseId;

    @NotNull(message = "入库时间不允许为空")
    @ApiModelProperty(value = "入库时间(yyyy-MM-dd HH:mm:ss)", required = true)
    private Timestamp inboundTime;

    @Valid
    @NotEmpty(message = "入库明细列表不允许为空")
    @ApiModelProperty(value = "入库明细列表", required = true)
    List<InboundDetail> inboundDetailList = Lists.newArrayList();


}