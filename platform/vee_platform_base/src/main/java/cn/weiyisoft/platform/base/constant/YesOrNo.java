package cn.weiyisoft.platform.base.constant;

public enum YesOrNo {
    YES(1, "1"),
    NO(0, "0"),
    ;

    private int yesOrNoInt;

    private String yesOrNoStr;

    public int getYesOrNoInt() {
        return yesOrNoInt;
    }

    public void setYesOrNoInt(int yesOrNoInt) {
        this.yesOrNoInt = yesOrNoInt;
    }

    public String getYesOrNoStr() {
        return yesOrNoStr;
    }

    public void setYesOrNoStr(String yesOrNoStr) {
        this.yesOrNoStr = yesOrNoStr;
    }

    YesOrNo(int yesOrNoInt, String yesOrNoStr) {
        this.yesOrNoInt = yesOrNoInt;
        this.yesOrNoStr = yesOrNoStr;
    }
}
