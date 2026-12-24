package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;


/**
 * 销售订单状态
 */
public enum PurchaseOrderStatusConst {
    DRAFT(0, "草稿"),
    WAIT_MANAGER_AUDIT(10, "待审核"),
    WAIT_CHECK(20, "待检测源材料"),
    WAIT_INBOUND(30, "待入库"),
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

    PurchaseOrderStatusConst(Integer status, String label) {
        this.status = status;
        this.label = label;
    }
}
