package cn.weiyisoft.platform.domain.wms.dto.productPlan;

public enum ProductPlanStatusConst {
    DRAFT(0, "草稿"),
    PURCHASE_MATERIAL_ING(10, "采购原料中"),
    WAIT_PICK_MATERIAL(20, "待领料"),
    WAIT_MATERIAL_OUTBOUND(25, "领料待仓库确认"),
    WAIT_DELIVERY(30, "待入库"),
    FINISH(90, "完成"),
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

    ProductPlanStatusConst(Integer status, String label) {
        this.status = status;
        this.label = label;
    }
}
