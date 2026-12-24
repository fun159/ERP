package cn.weiyisoft.platform.domain.wf.dto.formData;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormDataDto {

    @ApiModelProperty(value = "表单数据id")
    private Long id;

    @ApiModelProperty(value = "流程实例id")
    private String processInstanceId;

    @ApiModelProperty(value = "任务id")
    private String taskId;

    @ApiModelProperty(value = "表单定义id")
    private Long formId;

    @ApiModelProperty(value = "表单数据")
    private String formData;

}
