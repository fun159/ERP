package cn.weiyisoft.platform.domain.sys.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class CustomerGroupReportDto {


    @ApiModelProperty(value = "分组id")
    private Long groupId;


    @ApiModelProperty(value = "分组名")
    private String groupName;


    @ApiModelProperty(value = "数量")
    private Integer customerCount;


    @ApiModelProperty(value = "下级分组")
    private List<CustomerGroupReportDto> children ;


}
