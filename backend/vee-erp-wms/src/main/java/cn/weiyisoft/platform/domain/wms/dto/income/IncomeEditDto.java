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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class IncomeEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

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


    /**
    * 实体转dto
    *
    * @return
    */
    public Income convertTo() {
        return  new IncomeEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param income
    * @return
    */
    public static IncomeEditDto convertFrom(Income income) {

        IncomeEditDto incomeEditDto = new IncomeEditDtoConvert().reverse().convert(income);

        return incomeEditDto;

    }


    private static class IncomeEditDtoConvert extends  Converter<IncomeEditDto, Income> {


        @Override
        protected Income doForward(IncomeEditDto incomeEditDto) {
            Income income = new Income();
            BeanUtils.copyProperties(incomeEditDto, income);
            return income;
        }

        @Override
        protected IncomeEditDto doBackward(Income income) {
            IncomeEditDto incomeEditDto = new IncomeEditDto();
            BeanUtils.copyProperties(income, incomeEditDto);
            return incomeEditDto;
        }
    }
}