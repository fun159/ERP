package cn.weiyisoft.platform.domain.wms.dto.inventory;

import cn.hutool.core.date.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.Objects;

@Data
@ApiModel
public class InventoryReportDto {


    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty("盘点时间")
    private Date inventoryDate;

    private String getInventoryDateStr() {
        String today = DateUtil.format(new Date(), "yyyy-MM-dd");
        if (Objects.equals(today, DateUtil.format(this.inventoryDate, "yyyy-MM-dd"))) {
            return "今天";
        }
        return DateUtil.format(this.inventoryDate, "yyyy-MM-dd");
    }


}


