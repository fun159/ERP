package cn.weiyisoft.platform.domain.sys.dto.tenant;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ycq
 * @date 2021/9/1
 */
@Data
@ApiModel
public class CentreReportTenantDto implements Serializable {

    @ApiModelProperty(value = "年月（如：2021-01 2021-02...）")
    private String yearMonth;


    @ApiModelProperty(value = "租户数量")
    private Integer tenantQuantity;


}
