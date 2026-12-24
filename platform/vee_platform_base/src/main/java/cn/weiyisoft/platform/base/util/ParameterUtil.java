package cn.weiyisoft.platform.base.util;


import cn.hutool.core.util.StrUtil;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;

import java.util.Map;
import java.util.Objects;

public class ParameterUtil {
    public static String defaultSort = "";
    public static Integer defaultPage = 1;
    public static Integer defaultSize = 10;


    /**
     * 从请求参数中获取排序字段
     *
     * @param parameters
     * @return
     */
    public static String getSort(Map<String, String> parameters) {
        String sort = parameters.get("sort");

        return StringUtils.isNoneBlank(sort) ? StrUtil.toSymbolCase(sort, '_') : defaultSort;

    }


    /**
     * 从请求参数中获取排序字段
     *
     * @param parameters
     * @return
     */
    public static String getSort(PageParameter parameters) {
        String sort = parameters.getSort();

        return StringUtils.isNoneBlank(sort) ? StrUtil.toSymbolCase(sort, '_') : defaultSort;

    }

    /**
     * 从请求参数中获取排序字段
     *
     * @param parameters
     * @return
     */
    public static Integer getPage(Map<String, String> parameters) {
        String page = parameters.get("page");

        return StringUtils.isNoneBlank(page) ? Integer.parseInt(page) : defaultPage;
    }


    /**
     * 从请求参数中获取页码字段
     *
     * @param parameters
     * @return
     */
    public static Integer getPage(PageParameter parameters) {
        Integer page = parameters.getPage();

        return Objects.nonNull(page) ? page : defaultPage;

    }

    /**
     * 从请求参数中获取排序字段
     *
     * @param parameters
     * @return
     */
    public static Integer getSize(Map<String, String> parameters) {
        String size = parameters.get("size");

        return StringUtils.isNoneBlank(size) ? Integer.parseInt(size) : defaultSize;

    }

    /**
     * 从请求参数中获取分页大小字段
     *
     * @param parameters
     * @return
     */
    public static Integer getSize(PageParameter parameters) {
        Integer size = parameters.getSize();

        return Objects.nonNull(size) ? size : defaultSize;

    }
}
