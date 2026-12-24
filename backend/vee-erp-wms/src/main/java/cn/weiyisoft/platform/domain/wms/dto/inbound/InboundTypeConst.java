package cn.weiyisoft.platform.domain.wms.dto.inbound;

/**
 * 入库单类型
 */
public enum InboundTypeConst {
    PURCHASE(1, "采购入库"),
    PRODUCT(2, "生产入库"),
    ;

    private Integer type;

    private String label;


    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    InboundTypeConst(Integer type, String label) {
        this.type = type;
        this.label = label;
    }}
