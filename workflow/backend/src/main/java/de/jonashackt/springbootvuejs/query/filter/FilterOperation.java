package de.jonashackt.springbootvuejs.query.filter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 查询是操作符:数据拼接
 * 数据应该是javascript类型
 *
 * <table border="1">
 * <tr><td> Symbol   </td><td> Operation                 </td><td>Example filter query param</td>
 * <tr><td>eq       </td><td> Equals                     </td><td>city=eq:Sydney	         </td>
 * <tr><td>neq      </td><td> Not Equals                 </td><td>country=neq:uk          </td>
 * <tr><td>gt       </td><td> Greater Than               </td><td>amount=gt:10000         </td>
 * <tr><td>gte      </td><td> Greater Than or equals to  </td><td>amount=gte:10000        </td>
 * <tr><td>lt       </td><td> Less Than                  </td><td>amount=lt:10000         </td>
 * <tr><td>lte      </td><td> Less Than or equals to     </td><td>amount=lte:10000        </td>
 * <tr><td>in       </td><td> IN                         </td><td>country=in:uk, usa, au  </td>
 * <tr><td>nin      </td><td> Not IN                     </td><td>country=nin:fr, de, nz  </td>
 * <tr><td>btn      </td><td> Between                    </td><td>joiningDate=btn:[2018-01-01, 2016-01-01]</td>
 * <tr><td>like     </td><td> Like                       </td><td>firstName=like:John     </td>
 * </tr>
 * </table> *
 *
 * @author Vijjayy
 */
public enum FilterOperation {
    EQUAL("eq") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and form_data->>'" + k + "' = '" + v + "'";
        }
    },
    CONTAINS("like") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and form_data->>'" + k + "' like '%" + v + "%'";
        }
    },
    NOT_EQUAL("neq") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and form_data->>'" + k + "' != '" + v + "'";
        }
    },
    GREATER_THAN("gt") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and (form_data->>'" + k + "')::int > " + v + "";
        }
    },
    GREATER_THAN_OR_EQUAL_TO("gte") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and (form_data->>'" + k + "')::int >= " + v + "";
        }
    },
    LESS_THAN("lt") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and (form_data->>'" + k + "')::int < " + v + "";
        }
    },
    LESSTHAN_OR_EQUAL_TO("lte") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and (form_data->>'" + k + "')::int <= " + v + "";
        }
    },
    IN("in") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            return " and (form_data->>'" + k + "')::jsonb @> '" + v + "'";
        }
    },
    BETWEEN("btn") {
        @Override
        public String addFilterQuery(String k, String v, String itemType) {
            JSONArray array = JSON.parseArray(v);
            StringBuilder result = new StringBuilder(" and form_data->>'" + k + "' != ''");
            if (itemType.equals("datetime")) {
                if (array.size() > 0) {
                    result.append(" and to_date(form_data->>'" + k + "', 'YYYY-MM-dd HH24:MI:SS') >= to_date('" +
                            array.get(0).toString() + "', 'YYYY-MM-dd HH24:MI:SS')");
                }
                if (array.size() > 1) {
                    result.append(" and to_date(form_data->>'" + k + "', 'YYYY-MM-dd HH24:MI:SS') <= to_date('" +
                            array.get(0).toString() + "', 'YYYY-MM-dd HH24:MI:SS')");
                }
            } else {
                if (array.size() > 0) {
                    result.append(GREATER_THAN_OR_EQUAL_TO.addFilterQuery(k, array.get(0).toString(), itemType));
                }
                if (array.size() > 1) {
                    result.append(LESSTHAN_OR_EQUAL_TO.addFilterQuery(k, array.get(1).toString(), itemType));
                }
            }
            return result.toString();
        }
    };

    private String value;

    FilterOperation(String value) {
        this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
        return String.valueOf(value);
    }

    public abstract String addFilterQuery(String k, String v, String itemType);

    public static FilterOperation fromValue(String value) {
        for (FilterOperation op : FilterOperation.values()) {
            if (String.valueOf(op.value).equalsIgnoreCase(value)) {
                return op;
            }
        }
        return null;
    }

}
