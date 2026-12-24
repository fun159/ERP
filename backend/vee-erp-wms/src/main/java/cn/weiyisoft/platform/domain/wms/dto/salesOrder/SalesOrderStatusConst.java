package cn.weiyisoft.platform.domain.wms.dto.salesOrder;


/**
 * 销售订单状态
 */
public enum SalesOrderStatusConst {
    DRAFT(0, "草稿"),
    WAIT_MANAGER_AUDIT(10, "待销售经理审核"),
    WAIT_FINANCE_AUDIT(11, "待财务审核"),
    WAIT_DELIVERY(20, "待出库"),
    PURCHASING(30, "生产/采购中"),
    FINISH(90, "完成"),
    REJECT(-1, "审核不通过"),
    ;

    private Integer status;
    private String label;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    SalesOrderStatusConst(Integer status, String label) {
        this.status = status;
        this.label = label;
    }
}
