package cn.weiyisoft.platform.domain.wms.dto.outbound;

import cn.weiyisoft.platform.domain.wms.entity.Outbound;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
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
public class OutboundQueryDto implements Serializable {


    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "业务单id")
    private Long relateId;

    @ApiModelProperty(value = "业务单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "业务单类型（1：销售出库）")
    private Integer relateType;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @ApiModelProperty(value = "入库时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occourTime;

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

    @ApiModelProperty(value = "创建部门")
    private Long deptId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Outbound convertTo() {
        return  new OutboundQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param outbound
    * @return
    */
    public static OutboundQueryDto convertFrom(Outbound outbound) {

        OutboundQueryDto outboundQueryDto = new OutboundQueryDtoConvert().reverse().convert(outbound);

        return outboundQueryDto;

    }


    private static class OutboundQueryDtoConvert extends  Converter<OutboundQueryDto, Outbound> {


        @Override
        protected Outbound doForward(OutboundQueryDto outboundQueryDto) {
            Outbound outbound = new Outbound();
            BeanUtils.copyProperties(outboundQueryDto, outbound);
            return outbound;
        }

        @Override
        protected OutboundQueryDto doBackward(Outbound outbound) {
            OutboundQueryDto outboundQueryDto = new OutboundQueryDto();
            BeanUtils.copyProperties(outbound, outboundQueryDto);
            return outboundQueryDto;
        }
    }
}