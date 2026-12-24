package cn.weiyisoft.platform.base.util;

import cn.weiyisoft.platform.base.exception.BusException;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Objects;

public class BigDecimalUtil {

    public static final int MONEY_POINT = 2; // 货币保留两位小数

    /**
     * 格式化精度
     *
     * @param v
     * @param point
     *            小数位数
     * @return double
     */
    public static Double format(double v, int point) {
        BigDecimal b = new BigDecimal(v);
        return b.setScale(point, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     *
     * @param v
     * @param point
     * @return
     */
    public static Double formatRoundUp(double v, int point) {
        NumberFormat nf = NumberFormat.getInstance();
        nf.setRoundingMode(RoundingMode.HALF_UP);//设置四舍五入
        nf.setMinimumFractionDigits(point);//设置最小保留几位小数
        nf.setMaximumFractionDigits(point);//设置最大保留几位小数
        return Double.valueOf(nf.format(v));
    }

    /**
     * 格式化金额。带千位符
     *
     * @param v
     * @return
     */
    public static String moneyFormat(Double v) {
        DecimalFormat formater = new DecimalFormat();
        formater.setMaximumFractionDigits(2);
        formater.setGroupingSize(3);
        formater.setRoundingMode(RoundingMode.FLOOR);
        return formater.format(v.doubleValue());
    }


    /**
     * 格式化金额。带千位符
     *
     * @param v
     * @return
     */
    public static String formatMoney(BigDecimal v) {
        if (Objects.isNull(v)) {
            return "0.00";
        }

        DecimalFormat df = new DecimalFormat("###,##0.00");
        return df.format(v.setScale(2, BigDecimal.ROUND_HALF_UP));


//        return v.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }


    /**
     * 格式化金额。带千位符
     *
     * @param v
     * @return
     */
    public static String formatMoneyForEdit(BigDecimal v) {
        if (Objects.isNull(v)) {
            return "0.00";
        }

        DecimalFormat df = new DecimalFormat("##0.00");
        return df.format(v.setScale(2, BigDecimal.ROUND_HALF_UP));


//        return v.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }

    /**
     * 带小数的显示小数。不带小数的显示整数
     * @param d
     * @return
     */
    public static String doubleTrans(Double d) {
        if (Math.round(d) - d == 0) {
            return String.valueOf((long) d.doubleValue());
        }
        return String.valueOf(d);
    }

    /**
     * BigDecimal 相加
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static Double add(double v1, double v2) {
        BigDecimal n1 = new BigDecimal(Double.toString(v1));
        BigDecimal n2 = new BigDecimal(Double.toString(v2));
        return n1.add(n2).doubleValue();
    }

    /**
     * BigDecimal 相加
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static BigDecimal add(BigDecimal v1, BigDecimal v2) {
        if (Objects.isNull(v1)) {
            v1 = BigDecimal.ZERO;
        }

        if (Objects.isNull(v2)) {
            v2 = BigDecimal.ZERO;
        }
        return v1.add(v2);
    }


    /**
     * BigDecimal 相减
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static Double subtract(double v1, double v2) {
        BigDecimal n1 = new BigDecimal(Double.toString(v1));
        BigDecimal n2 = new BigDecimal(Double.toString(v2));
        return n1.subtract(n2).doubleValue();
    }

    /**
     * BigDecimal 相减
     *
     * @param n1
     * @param n2
     * @return double
     */
    public static BigDecimal subtract(BigDecimal n1, BigDecimal n2) {
        n1 = Objects.nonNull(n1) ? n1 : BigDecimal.ZERO;
        n2 = Objects.nonNull(n2) ? n2 : BigDecimal.ZERO;
        return n1.subtract(n2);
    }

    /**
     * BigDecimal 相乘
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static Double multiply(double v1, double v2) {
        BigDecimal n1 = new BigDecimal(Double.toString(v1));
        BigDecimal n2 = new BigDecimal(Double.toString(v2));
        return n1.multiply(n2).doubleValue();
    }

    /**
     * BigDecimal 相乘
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static BigDecimal multiply(BigDecimal v1, BigDecimal v2) {
        v1 = Objects.nonNull(v1) ? v1 : BigDecimal.ZERO;
        v2 = Objects.nonNull(v2) ? v2 : BigDecimal.ZERO;

        return v1.multiply(v2);
    }

    /**
     * BigDecimal 相除
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static Double divide(double v1, double v2) {
        BigDecimal n1 = new BigDecimal(Double.toString(v1));
        BigDecimal n2 = new BigDecimal(Double.toString(v2));
        return n1.divide(n2, 10, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
    /**
     * BigDecimal 相除
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static Double divide(BigDecimal v1, BigDecimal v2) {
        if (Objects.isNull(v1)) {
            v1 = BigDecimal.ZERO;
        }
        if (Objects.isNull(v2)) {
            v2 = BigDecimal.ZERO;
        }
        if (BigDecimalUtil.compareBigDecimal(v2, BigDecimal.ZERO) == 0) {
            throw new BusException("被除数不能为0");
        }

        return v1.divide(v2, 2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * BigDecimal 相除
     *
     * @param v1
     * @param v2
     * @return double
     */
    public static BigDecimal divideBigDecimal(BigDecimal v1, BigDecimal v2) {
        if (Objects.isNull(v1)) {
            v1 = BigDecimal.ZERO;
        }
        if (Objects.isNull(v2)) {
            v2 = BigDecimal.ZERO;
        }
        if (BigDecimalUtil.compareBigDecimal(v2, BigDecimal.ZERO) == 0) {
            throw new BusException("被除数不能为0");
        }

        return v1.divide(v2, 2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * 比较大小 小于0：v1 < v2 大于0：v1 > v2 等于0：v1 = v2
     *
     * @param v1
     * @param v2
     * @return
     */
    public static int compare(double v1, double v2) {
        BigDecimal n1 = new BigDecimal(Double.toString(v1));
        BigDecimal n2 = new BigDecimal(Double.toString(v2));
        return n1.compareTo(n2);
    }

    /**
     * 取最小值
     *
     * @param v1
     * @param v2
     * @return
     */
    public static BigDecimal min(BigDecimal v1, BigDecimal v2) {

        return v1.compareTo(v2) < 0 ? v1 : v2;
    }

    public static boolean equal(BigDecimal v1, BigDecimal v2) {
        if (v1 == null && v2 == null) {
            return true;
        }
        if (v1 == null || v2 == null) {
            return false;
        }
        return v1.setScale(4, BigDecimal.ROUND_HALF_UP).compareTo(v2.setScale(4, BigDecimal.ROUND_HALF_UP)) == 0 ;
    }

    /**
     * 取最大值
     *
     * @param v1
     * @param v2
     * @return
     */
    public static BigDecimal max(BigDecimal v1, BigDecimal v2) {
        return v1.compareTo(v2) < 0 ? v2 : v1;
    }




    /**
     * 元转成分
     *
     * @param v1
     * @return
     */
    public static Integer convertToFen(BigDecimal v1) {
        if (Objects.isNull(v1)) {
            return 0;
        }

        return v1.multiply(new BigDecimal(100)).intValue();
    }

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        // System.out.println(divide(1, 8));
        // System.out.println(format(multiply(3.55, 2.44),2));
        // System.out.println(divide(1.0, 3.0));
        // System.out.println(add(2.79, -3.0));

//        String s = new BigDecimal("3.1425454").setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
//        System.out.println(s);

        String s = BigDecimalUtil.formatMoneyForEdit(new BigDecimal(.00732));
        System.out.println(s);

//        String s = BigDecimalUtil.formatMoney(new BigDecimal(012132131230.03232));
//        System.out.println(s);
//
//        int i = Calendar.getInstance().get(Calendar.YEAR);
//
//        System.out.println(i);
    }

    public static int compareBigDecimal(BigDecimal v1, BigDecimal v2) {
        if (Objects.isNull(v2) && Objects.isNull(v1)) {
            return 0;
        }
        v1 = Objects.isNull(v1) ? BigDecimal.ZERO : v1;
        v2 = Objects.isNull(v2) ? BigDecimal.ZERO : v2;

        return v1.setScale(4, BigDecimal.ROUND_HALF_UP).compareTo(v2.setScale(4, BigDecimal.ROUND_HALF_UP));


    }
}
