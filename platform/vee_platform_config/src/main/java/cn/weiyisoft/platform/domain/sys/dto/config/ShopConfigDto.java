package cn.weiyisoft.platform.domain.sys.dto.config;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商店设置
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel
public class ShopConfigDto {

    @ApiModelProperty(value = "超过多少小时未支付，自动取消订单")
    private Long orderPayExpiredHour;

    @ApiModelProperty(value = "发货后，多少天未确认收货，自动收货")
    private Long orderAutoConfirmDay;


}
