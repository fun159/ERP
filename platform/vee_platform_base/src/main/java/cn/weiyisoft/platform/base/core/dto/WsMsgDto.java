package cn.weiyisoft.platform.base.core.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class WsMsgDto<T> {


    @ApiModelProperty(value = "消息类型(1:待办，2：公告，3：告警，4：通知)", required = false)
    private int type;
    @ApiModelProperty(value = "业务信息", required = false)
    private T data;
}
