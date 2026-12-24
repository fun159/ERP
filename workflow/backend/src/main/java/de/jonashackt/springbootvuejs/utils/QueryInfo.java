package de.jonashackt.springbootvuejs.utils;

import io.micrometer.core.instrument.util.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.HashMap;

public class QueryInfo<K, V> extends HashMap<K, V> {
    public static final int PAGE_SIZE = 10;

    /**
     * based of 1
     * @return
     */
    public int getPage() {
        Object v = get("page");
        if (v != null) {
            return (Integer) v;
        }
        return 1;
    }

    public int getSize() {
        Object v = get("size");
        if (v != null) {
            return (Integer) v;
        }
        return PAGE_SIZE;
    }

    public String getStringValue(String key) {
        Object v = get(key);
        if (v != null) {
            return (String) v;
        }
        return null;
    }

    public Pageable getPageable() {
        String orderBy = getStringValue("orderBy");
        Sort sort = Sort.by(Sort.Direction.DESC, StringUtils.isNotEmpty(orderBy) ? orderBy : "id");
        return PageRequest.of(getPage() - 1, getSize(), sort);
    }
}
