package cn.weiyisoft.platform.domain.maindata.dto.carrier;

import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;

@Data
@ApiModel(description = "承运商列表与详情")
public class CarrierDto implements Serializable {

    @ApiModelProperty("承运商ID")
    private Long id;

    @ApiModelProperty("承运商名称")
    private String name;

    @ApiModelProperty("联系人")
    private String contactPeople;

    @ApiModelProperty("电话")
    private String phone;

    @ApiModelProperty("微信")
    private String weixin;

    @ApiModelProperty("邮箱")
    private String email;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("状态（0 禁用，1 启用）")
    private Integer status;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("排序")
    private Integer sortBy;

    @ApiModelProperty("逻辑删除标记")
    private Integer isDeleted;

    @ApiModelProperty("首字母拼音")
    private String firstPinyin;

    @ApiModelProperty("全拼")
    private String fullPinyin;

    @ApiModelProperty("创建时间")
    private Timestamp createTime;

    @ApiModelProperty("更新时间")
    private Timestamp updateTime;

    @ApiModelProperty("创建人")
    private String createUserName;

    @ApiModelProperty("更新人")
    private String updateUserName;

    @ApiModelProperty("租户ID")
    private Long tenantId;

    @ApiModelProperty("创建部门")
    private String deptId;

    public static CarrierDto convertFrom(Carrier carrier) {
        CarrierDto dto = new CarrierDto();
        BeanUtils.copyProperties(carrier, dto);
        return dto;
    }
}
