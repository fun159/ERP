package de.jonashackt.springbootvuejs.utils;

import de.jonashackt.springbootvuejs.query.filter.FilterOperation;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import java.util.Map;
import java.util.stream.Collectors;

public class FormDataQueryBuilder {
    private static Log LOG = LogFactory.getLog(FormDataQueryBuilder.class);

    public static String buildSQL(Map<String, String> queryParams) {
        StringBuilder SQL = new StringBuilder("");
        if (queryParams != null) {
            for (String prop : queryParams.keySet()) {
                String v = queryParams.get(prop);
                if (StringUtils.isNotEmpty(v)) {
                    String[] operationAndValue = v.split(":");
                    if (operationAndValue.length > 2) {
                        String operationV = operationAndValue[0];
                        String itemTypeV = operationAndValue[1];
                        String filterV = java.util.Arrays.stream(operationAndValue, 2, operationAndValue.length).collect(Collectors.joining(":"));

                        FilterOperation operation = FilterOperation.fromValue(operationV);
                        if (operation != null && StringUtils.isNotEmpty(filterV)) {
                            SQL.append(operation.addFilterQuery(prop, filterV, itemTypeV));
                        } else {
                            LOG.warn(operationAndValue[0] + ": 无效的查询操作符号或空的数据: " + operationAndValue[1]);
                        }
                    } else {
                        LOG.warn(prop + ": 查询格式不正确");
                    }
                }
            }
        }
        String result = SQL.toString();
        LOG.info(result);
        return result;
    }
}
