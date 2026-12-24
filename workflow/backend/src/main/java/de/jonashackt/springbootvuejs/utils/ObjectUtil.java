package de.jonashackt.springbootvuejs.utils;

public class ObjectUtil {

    public static boolean nullSafeEquals(Object a, Object b) {
        if (a != null && b != null) {
            return a.equals(b);
        }
        return false;
    }
}
