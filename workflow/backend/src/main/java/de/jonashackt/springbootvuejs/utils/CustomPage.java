package de.jonashackt.springbootvuejs.utils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class CustomPage<T> extends PageImpl<T> {
    public static final int SUCCESS_CODE = 20000;

    private int code = SUCCESS_CODE;

    public CustomPage(List<T> content, Pageable pageable, long total) {
        super(content, pageable, total);
    }

    public static <T> Page buildFrom(Page<T> page) {
        Page<T> p = new CustomPage<T>(page.getContent(), page.getPageable(), page.getTotalElements());
        return p;
    }

    public CustomPage(List<T> content) {
        super(content);
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
