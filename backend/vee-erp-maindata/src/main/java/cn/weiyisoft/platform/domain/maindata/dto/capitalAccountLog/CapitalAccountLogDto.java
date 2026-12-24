package cn.weiyisoft.platform.domain.maindata.dto.capitalAccountLog;

import cn.weiyisoft.platform.domain.maindata.entity.CapitalAccountLog;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class CapitalAccountLogDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "账户id")
    private Long accountId;

    @ApiModelProperty(value = "账户名称")
    private String accountName;

    @ApiModelProperty(value = "账户类型")
    private Integer accountType;

    @ApiModelProperty(value = "变更金额")
    private BigDecimal changeAmount;

    @ApiModelProperty(value = "变更后余额")
    private BigDecimal balance;

    @ApiModelProperty(value = "增加_减少")
    private Integer operateType;

    @ApiModelProperty(value = "操作时间")
    private Timestamp operateTime;

    @ApiModelProperty(value = "关联单据id")
    private Long relateId;

    @ApiModelProperty(value = "备注")
    private String remark;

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
    public CapitalAccountLog convertTo() {
        return  new CapitalAccountLogDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param capitalAccountLog
    * @return
    */
    public static CapitalAccountLogDto convertFrom(CapitalAccountLog capitalAccountLog) {

        CapitalAccountLogDto capitalAccountLogDto = new CapitalAccountLogDtoConvert().reverse().convert(capitalAccountLog);

        return capitalAccountLogDto;

    }


    private static class CapitalAccountLogDtoConvert extends  Converter<CapitalAccountLogDto, CapitalAccountLog> {


        @Override
        protected CapitalAccountLog doForward(CapitalAccountLogDto capitalAccountLogDto) {
            CapitalAccountLog capitalAccountLog = new CapitalAccountLog();
            BeanUtils.copyProperties(capitalAccountLogDto, capitalAccountLog);
            return capitalAccountLog;
        }

        @Override
        protected CapitalAccountLogDto doBackward(CapitalAccountLog capitalAccountLog) {
            CapitalAccountLogDto capitalAccountLogDto = new CapitalAccountLogDto();
            BeanUtils.copyProperties(capitalAccountLog, capitalAccountLogDto);
            return capitalAccountLogDto;
        }
    }
}
