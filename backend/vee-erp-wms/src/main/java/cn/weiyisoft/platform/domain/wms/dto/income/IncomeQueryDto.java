package cn.weiyisoft.platform.domain.wms.dto.income;

import cn.weiyisoft.platform.domain.wms.entity.Income;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class IncomeQueryDto implements Serializable {


    @ApiModelProperty(value = "业务单id")
    private Long relateId;

    @ApiModelProperty(value = "业务单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "业务单类型")
    private Integer relateType;

    @ApiModelProperty(value = "资金账户id")
    private Long accountId;

    @ApiModelProperty(value = "资金账户名称")
    private String accountName;

    @ApiModelProperty(value = "收入金额")
    private BigDecimal occurAmount;

    @ApiModelProperty(value = "收入时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Income convertTo() {
        return  new IncomeQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param income
    * @return
    */
    public static IncomeQueryDto convertFrom(Income income) {

        IncomeQueryDto incomeQueryDto = new IncomeQueryDtoConvert().reverse().convert(income);

        return incomeQueryDto;

    }


    private static class IncomeQueryDtoConvert extends  Converter<IncomeQueryDto, Income> {


        @Override
        protected Income doForward(IncomeQueryDto incomeQueryDto) {
            Income income = new Income();
            BeanUtils.copyProperties(incomeQueryDto, income);
            return income;
        }

        @Override
        protected IncomeQueryDto doBackward(Income income) {
            IncomeQueryDto incomeQueryDto = new IncomeQueryDto();
            BeanUtils.copyProperties(income, incomeQueryDto);
            return incomeQueryDto;
        }
    }
}