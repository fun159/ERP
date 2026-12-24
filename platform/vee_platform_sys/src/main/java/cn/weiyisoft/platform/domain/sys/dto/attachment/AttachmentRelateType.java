package cn.weiyisoft.platform.domain.sys.dto.attachment;

/**
 * @author lai
 *
 */
public enum AttachmentRelateType {
    RENT(0, "租金附件"),
    CONTACT(10, "合同附件"),
    SALES_ORDER(20, "销售单附件"),
    PURCHASE_ORDER(30, "采购单附件"),
    SALES_MICROSCOPE(21, "显微镜配置清单附件"),
    SALES_OFFSHORE_PURCHASE(22, "外采清单附件"),
    CHAPTER_ACCESSORY(40,"用章附件"),
    UOTATION_ATTACHMENT(50,"报价附件"),
    INQUIRY_ACCESSORY(60, "询盘附件"),
    CLEARANCE_OF_GOODS__ACCESSORY(65, "报关附件"),
    SALES_ACCESSORY(70, "销售附件"),
    ISUPPLIER_ACCESSORY(75, "供应商附件"),
    COMMODITY_ACCESSORY(5, "商品附件"),
    CLIENT_ACCESSORY(15, "客户附件"),
    PROFIT_ACCESSORY(19, "利润报表附件"),


    ;

    private int type;
    private String label;

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    AttachmentRelateType(int type, String label) {
        this.type = type;
        this.label = label;
    }}
