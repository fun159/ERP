package cn.weiyisoft.platform.domain.wms.dto.income;

public enum IncomeRelateType {
    SALES(0, "销售收入"),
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

    IncomeRelateType(Integer type, String label) {
        this.type = type;
        this.label = label;
    }
}
