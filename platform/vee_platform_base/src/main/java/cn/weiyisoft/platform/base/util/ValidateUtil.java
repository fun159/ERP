package cn.weiyisoft.platform.base.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class ValidateUtil {
    /**
     * 手机号验证
     *
     * @param str
     * @return 验证通过返回true
     */
    public static boolean isMobile(final String str) {
        Pattern p = Pattern.compile("^1[0-9]{10}$"); // 验证手机号
        Matcher m = p.matcher(str);
        return m.matches();
    }


    public static void main(String[] args) {
        System.out.println(isMobile("17130853380"));
    }
}
