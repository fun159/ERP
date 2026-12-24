package cn.weiyisoft.platform.domain.wf.dto.formDef;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormMetaDto {


    /**
     * key : 6a981843-143a-9c2e-722d-4375ffa84762
     * code : code_d1e4a39d
     * icon : danhangwenben
     * type : input
     * rules : []
     * title : 单行文本
     * value :
     */

    private String key;
    private String code;
    private String icon;
    private String type;
    private String title;
    // private String value;
    private List<?> rules;

    FormMetaOptionDto options;


}
