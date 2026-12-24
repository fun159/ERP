package cn.weiyisoft.platform.domain.gen.dto.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 列的数据信息
 * @author jie
 * @date 2019-01-02
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ColumnInfo {

    /** 数据库字段名称 **/
    private Object columnName;

    /** 允许空值 **/
    private Object isNullable;

    /** 数据库字段类型 **/
    private Object columnType;

    /** 数据库字段注释 **/
    private Object columnComment;

    /** 数据库字段注释 **/
    private Object originColumnComment;

    /** 数据库字段键类型 **/
    private Object columnKey;

    /** 查询 1:模糊 2：精确 **/
    private String columnQuery;

    /** 是否在列表显示 **/
    private String columnShow;

    /** 排序 1:asc 2: desc **/
    private String columnSort;

    /** 是否校验必填 true/false**/
    private String columnCheck;

    /** 表单类型 1：文本，2：整数，3：金额， 4：日期, 5：textarea，6：单图片，7：图片列表，8：单选，9：下拉选择, 10：富文本 **/
    private String formType = "1";

    /** 数据字典 **/
    private String dictName;

    // 是否在表单中显示 true/fals
    private String isFormShow;



}
