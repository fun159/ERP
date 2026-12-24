package cn.weiyisoft.platform.domain.sys.dto.config;

import cn.weiyisoft.platform.base.exception.BusException;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel(description = "佣金配置")
public class CommissionConfigDto {

    @ApiModelProperty(value = "佣金发放类型(0：百分比，1：金额)")
    private Integer percentOrAmount;

    @ApiModelProperty(value = "一级佣金（百分比/金额）")
    private BigDecimal firstLevelCommission;

    @ApiModelProperty(value = "二级佣金（百分比/金额）")
    private BigDecimal secondLevelCommission;

    @ApiModelProperty(value = "三级佣金（百分比/金额）")
    private BigDecimal thirdLevelCommission;

    @ApiModelProperty(value = "自己买省多少钱")
    private BigDecimal buyMyselfSaveMoney;

    @ApiModelProperty(value = "自己买省钱类型(0：百分比，1：金额)")
    private Integer buyMyselfSaveMoneyPercentOrAmount;

    public BigDecimal getCommissionByLevel(Integer level) {
        if (Objects.equals(level, 1)) {
            return this.firstLevelCommission;
        } else if (Objects.equals(level, 2)) {
            return this.secondLevelCommission;
        } else if (Objects.equals(level, 3)) {
            return this.thirdLevelCommission;
        } else {
            throw new BusException("输入错误!");
        }
    }


}
