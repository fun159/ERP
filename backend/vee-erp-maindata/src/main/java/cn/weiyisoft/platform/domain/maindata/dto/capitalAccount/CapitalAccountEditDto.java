package cn.weiyisoft.platform.domain.maindata.dto.capitalAccount;

import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccount;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class CapitalAccountEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "余额")
    private BigDecimal balance;

    @ApiModelProperty(value = "类型（1：微信，2：支付宝，3：银行卡，4：现金）")
    private Integer type;

    @ApiModelProperty(value = "期初余额")
    private BigDecimal initalBalance;

    @ApiModelProperty(value = "银行卡号")
    private String cardNo;

    @ApiModelProperty(value = "开户名称")
    private String cardName;

    @ApiModelProperty(value = "开户行")
    private String cardBank;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    /**
    * 实体转dto
    *
    * @return
    */
    public CapitalAccount convertTo() {
        return  new CapitalAccountEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param capitalAccount
    * @return
    */
    public static CapitalAccountEditDto convertFrom(CapitalAccount capitalAccount) {

        CapitalAccountEditDto capitalAccountEditDto = new CapitalAccountEditDtoConvert().reverse().convert(capitalAccount);

        return capitalAccountEditDto;

    }


    private static class CapitalAccountEditDtoConvert extends  Converter<CapitalAccountEditDto, CapitalAccount> {


        @Override
        protected CapitalAccount doForward(CapitalAccountEditDto capitalAccountEditDto) {
            CapitalAccount capitalAccount = new CapitalAccount();
            BeanUtils.copyProperties(capitalAccountEditDto, capitalAccount);
            return capitalAccount;
        }

        @Override
        protected CapitalAccountEditDto doBackward(CapitalAccount capitalAccount) {
            CapitalAccountEditDto capitalAccountEditDto = new CapitalAccountEditDto();
            BeanUtils.copyProperties(capitalAccount, capitalAccountEditDto);
            return capitalAccountEditDto;
        }
    }
}
