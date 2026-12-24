package cn.weiyisoft.platform.base.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;

import java.lang.reflect.Field;
import java.util.*;

/**
 * 名称：TreeUtils <br>
 * 描述：<br>
 */
@Slf4j
public class TreeUtil {

    private static String ID_FIELD = "id";
    private static String PID_FIELD = "pid";
    private static String CHILDREN_FIELD = "children";




    /**
     * 包装成树形结构 (全部属性)
     * 必须要有id pid children
     *
     * @param tree
     * @return
     * @throws Exception
     */
    public static <T>List<T> buildTree(List<T> tree) {
        if (CollectionUtils.isEmpty(tree)) {
            return Collections.emptyList();
        }

        List result = new ArrayList();

        try {
            Map map = new LinkedHashMap();
            for (Object o : tree) {
                Class clazz = o.getClass();
                Field id = clazz.getDeclaredField(ID_FIELD);
                if (!id.isAccessible()) {
                    id.setAccessible(true);
                }
                Long lId = (Long) id.get(o);
                map.put(lId, o);
            }
            for (Object o : map.keySet()) {
                Long cId = (Long) o;
                Object obj = map.get(cId);
                Class clazz = obj.getClass();
                Field pId = clazz.getDeclaredField(PID_FIELD);
                if (!pId.isAccessible()) {
                    pId.setAccessible(true);
                }
                Long id = (Long) pId.get(obj);
                if (null == map.get(id)) {
                    result.add(obj);
                } else {
                    Object object = map.get(id);
                    Class clazz1 = object.getClass();
                    Field children = null;
                    try {
                        //没有children属性就到父类查找
                        children = clazz1.getDeclaredField(CHILDREN_FIELD);
                    } catch (Exception e) {
                        children = clazz1.getSuperclass().getDeclaredField(CHILDREN_FIELD);
                    }
                    if (!children.isAccessible()) {
                        children.setAccessible(true);
                    }
                    List list = (List) children.get(object);
                    if (CollectionUtils.isEmpty(list)) {
                        list = new ArrayList();
                    }
                    list.add(obj);
                    children.set(object, list);
                }
            }
            return result;

        } catch (Throwable throwable) {
            log.error("构建树结构失败", throwable);
        }

        return Collections.emptyList();

    }
}
