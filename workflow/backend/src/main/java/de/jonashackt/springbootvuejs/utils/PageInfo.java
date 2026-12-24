package de.jonashackt.springbootvuejs.utils;

import lombok.Data;

@Data
public class PageInfo {
    private int page;
    private int size = 10;
    private String orderBy;
}

