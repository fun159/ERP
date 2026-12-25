package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * 销售单关联单据
 * 用于订单详情页展示由本销售单派生的生产计划与销售出库单
 */
@Data
public class RelatedBillDto {

    /**
     * 单据类型：PLAN 生产计划，OUTBOUND 销售出库
     */
    private String billType;

    /**
     * 单据编号
     */
    private String orderSn;

    /**
     * 单据状态（生产计划状态）
     */
    private Integer status;

    /**
     * 出库数量
     */
    private BigDecimal quantity;

    /**
     * 创建时间
     */
    private Timestamp createTime;
}
