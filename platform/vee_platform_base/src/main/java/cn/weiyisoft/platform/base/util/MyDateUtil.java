package cn.weiyisoft.platform.base.util;

import java.sql.Timestamp;

public class MyDateUtil {
    
    public static Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
