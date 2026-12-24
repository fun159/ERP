package cn.weiyisoft.platform.domain.maindata.dto.carrier;

import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Data
@ApiModel(description = "新增或修改承运商")
public class CarrierEditDto implements Serializable {

    @ApiModelProperty("承运商ID，新增时留空，修改时必填")
    private Long id;

    @ApiModelProperty(value = "承运商名称", required = true)
    @NotBlank(message = "承运商名称不能为空")
    @Size(max = 128, message = "承运商名称不能超过128个字符")
    private String name;

    @ApiModelProperty(value = "联系人", required = true)
    @NotBlank(message = "联系人不能为空")
    @Size(max = 128, message = "联系人不能超过128个字符")
    private String contactPeople;

    @ApiModelProperty(value = "电话", required = true)
    @NotBlank(message = "电话不能为空")
    @Size(max = 50, message = "电话不能超过50个字符")
    @Pattern(regexp = "[+]?(?=.*[0-9])[0-9() -]+", message = "电话格式不正确")
    private String phone;

    @ApiModelProperty("微信")
    @Size(max = 128, message = "微信不能超过128个字符")
    private String weixin;

    @ApiModelProperty("邮箱")
    @Email(message = "邮箱格式不正确")
    @Size(max = 128, message = "邮箱不能超过128个字符")
    private String email;

    @ApiModelProperty("地址")
    @Size(max = 512, message = "地址不能超过512个字符")
    private String address;

    @ApiModelProperty("状态（0 禁用，1 启用）")
    @Min(value = 0, message = "状态只能为0或1")
    @Max(value = 1, message = "状态只能为0或1")
    private Integer status;

    @ApiModelProperty("备注")
    @Size(max = 128, message = "备注不能超过128个字符")
    private String remark;

    @ApiModelProperty("排序")
    private Integer sortBy;

    public Carrier convertTo() {
        Carrier carrier = new Carrier();
        BeanUtils.copyProperties(this, carrier);
        return carrier;
    }
}
