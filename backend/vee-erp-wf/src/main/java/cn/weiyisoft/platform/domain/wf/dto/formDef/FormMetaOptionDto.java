package cn.weiyisoft.platform.domain.wf.dto.formDef;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormMetaOptionDto {


    /**
     * width : 100%
     * disabled : false
     * required : false
     * labelWidth : 100
     * isShowInRow : true
     * isLabelWidth : false
     */

    private String width;
    private boolean disabled;
    private boolean required;
    private int labelWidth;
    private boolean isShowInRow;
    private boolean isLabelWidth;


}
