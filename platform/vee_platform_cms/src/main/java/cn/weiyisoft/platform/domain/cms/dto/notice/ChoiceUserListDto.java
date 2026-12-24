package cn.weiyisoft.platform.domain.cms.dto.notice;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author ycq
 * @date 2021/8/23
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ChoiceUserListDto implements Serializable {

    @ApiModelProperty(value = "接收人Id")
    private Long receivedById;

    @ApiModelProperty(value = "接收人名称")
    private String receivedByName;

    @ApiModelProperty(value = "租户id(分销商id)")
    private Long tenantId;

}
