package cn.weiyisoft.platform.domain.sys.dto.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
* @author lai
* @date 2019-04-01
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class UserQueryDto implements Serializable {


    @ApiModelProperty(value = "商户id")
    private Long tenantId;

    @ApiModelProperty(value = "登陆账号")
    private String userName;

    @ApiModelProperty(value = "真实姓名")
    private String realName;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "状态  0：禁用   1：正常")
    private Integer isEnabled;


    @ApiModelProperty(value = "部门id")
    private Long deptId;

    @ApiModelProperty(value = "部门id列表")
    private List<Long> deptIds;


    @ApiModelProperty(value = "查询关键字")
    private String searchText;

    @ApiModelProperty(value = "角色名称")
    private String roleName;



}
