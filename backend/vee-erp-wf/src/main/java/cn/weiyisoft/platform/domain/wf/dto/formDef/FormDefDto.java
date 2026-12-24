package cn.weiyisoft.platform.domain.wf.dto.formDef;

import cn.weiyisoft.platform.base.util.StringUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.sql.Timestamp;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormDefDto {


    /**
     * tenantId : 2
     * enabled : false
     * deleted : false
     * createDate : 2020-03-05T06:24:20.452+0000
     * updateDate : 2020-03-05T06:24:20.452+0000
     * id : 9
     * name : 22
     * description :
     * inside : false
     * metadata : [{"key": "82e3c325-14e9-57fb-775b-4c2eef14301a", "code": "code_bd5fe9b4", "icon": "organization", "type": "organization", "title": "组织选择器", "value": "", "options": {"width": "100%", "disabled": false, "required": false, "labelWidth": 100, "isLabelWidth": false}}, {"key": "b2fc9bec-8ee4-8770-6b04-1f3dd94e3570", "code": "code_456a95c6", "icon": "shijianxuanzeqi", "type": "datetime", "title": "时间选择器", "value": "", "options": {"width": "100%", "format": ["ymd", "yyyy-MM-dd"], "disabled": false, "required": false, "labelWidth": 100, "placeholder": "", "defaultValue": "", "isLabelWidth": false}, "dateTimeTypeOptions": [{"label": "年", "value": "y", "children": [{"label": "yyyy", "value": "yyyy"}, {"label": "yyyy年", "value": "yyyy年"}]}, {"label": "年月", "value": "ym", "children": [{"label": "yyyy-MM", "value": "yyyy-MM"}, {"label": "yyyy/MM", "value": "yyyy/MM"}, {"label": "yyyy年MM月", "value": "yyyy年MM月"}]}, {"label": "年月日", "value": "ymd", "children": [{"label": "yyyy-MM-dd", "value": "yyyy-MM-dd"}, {"label": "yyyy/MM/dd", "value": "yyyy/MM/dd"}, {"label": "yyyy年MM月dd日", "value": "yyyy年MM月dd日"}]}, {"label": "时分", "value": "hm", "children": [{"label": "HH:mm", "value": "HH:mm"}, {"label": "HH时mm分", "value": "HH时mm分"}]}, {"label": "时分秒", "value": "hms", "children": [{"label": "HH:mm:ss", "value": "HH:mm:ss"}, {"label": "HH时mm分ss秒", "value": "HH时mm分ss秒"}]}, {"label": "年月日时分", "value": "ymdhm", "children": [{"label": "yyyy-MM-dd HH:mm", "value": "yyyy-MM-dd HH:mm"}, {"label": "yyyy/MM/dd HH:mm", "value": "yyyy/MM/dd HH:mm"}, {"label": "yyyy年MM月dd日 HH时mm分", "value": "yyyy年MM月dd日 HH时mm分"}]}, {"label": "年月日时分秒", "value": "ymdhms", "children": [{"label": "yyyy-MM-dd HH:mm:ss", "value": "yyyy-MM-dd HH:mm:ss"}, {"label": "yyyy/MM/dd HH:mm:ss", "value": "yyyy/MM/dd HH:mm:ss"}, {"label": "yyyy年MM月dd日 HH时mm分ss秒", "value": "yyyy年MM月dd日 HH时mm分ss秒"}]}]}, {"key": "a7435530-3c48-b9c6-f26a-718fa8422051", "code": "code_ed105c38", "cols": [{"list": [{"key": "d7af605c-866a-2000-f70c-a6a28a860c18", "code": "code_60485875", "icon": "danhangwenben", "type": "input", "rules": [], "title": "单行文本", "value": "", "options": {"regEx": "", "width": "100%", "option": [{"label": "字符串", "value": "string"}, {"label": "布尔值", "value": "boolean"}, {"label": "数字", "value": "number"}, {"label": "整数", "value": "integer"}, {"label": "浮点数", "value": "float"}, {"label": "URL地址", "value": "url"}, {"label": "邮箱地址", "value": "email"}], "visible": true, "dataType": "string", "disabled": false, "required": false, "labelWidth": 100, "placeholder": "", "defaultValue": "", "isLabelWidth": false}}], "span": 24}, {"list": [], "span": 12}], "icon": "ai211", "type": "grid", "title": "栅格布局", "options": {}}]
     */

    private Long tenantId;
    private boolean enabled;
    private boolean deleted;
    private Timestamp createDate;
    private Timestamp updateDate;
    private Long id;
    private String name;
    private String description;
    private boolean inside;
    private String metadata;

    //表单显示属性
    private String formAttr;

    public List<FormMetaDto> getFormMetaDtos() {
        if (StringUtils.isNotBlank(metadata)) {
            return new Gson().fromJson(metadata, new TypeToken<List<FormMetaDto>>(){}.getType());
        }
        return null;
    }

}
