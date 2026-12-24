package cn.weiyisoft.platform.domain.maindata.dto.currencyType;

import cn.weiyisoft.platform.domain.maindata.entity.CurrencyType;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-15 11:09
 **/
@Data
@ApiModel
public class CurrencyTypeDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "货币简写（如：CNY）")
    private String currencyType;


    @ApiModelProperty(value = "币种标记")
    private String currencyFlag;

    @ApiModelProperty(value = "是否默认币种(0否 1 是)")
    private Integer isDefault;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除(0否 1 是)")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    /**
     * 实体转dto
     *
     * @return
     */
    public CurrencyType convertTo() {
        return  new CurrencyTypeDto.CurrencyTypeDtoConvert().convert(this);
    }

    /**
     * dto转实体
     *
     * @param currencyType
     * @return
     */
    public static CurrencyTypeDto convertFrom(CurrencyType currencyType) {

        CurrencyTypeDto currencyTypeDto = new CurrencyTypeDto.CurrencyTypeDtoConvert().reverse().convert(currencyType);

        return currencyTypeDto;

    }


    private static class CurrencyTypeDtoConvert extends Converter<CurrencyTypeDto, CurrencyType> {


        @Override
        protected CurrencyType doForward(CurrencyTypeDto currencyTypeDto) {
            CurrencyType currencyType = new CurrencyType();
            BeanUtils.copyProperties(currencyTypeDto, currencyType);
            return currencyType;
        }

        @Override
        protected CurrencyTypeDto doBackward(CurrencyType currencyType) {
            CurrencyTypeDto currencyTypeDto = new CurrencyTypeDto();
            BeanUtils.copyProperties(currencyType, currencyTypeDto);
            return currencyTypeDto;
        }
    }
}
