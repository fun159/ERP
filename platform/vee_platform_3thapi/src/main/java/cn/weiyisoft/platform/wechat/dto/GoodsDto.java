package cn.weiyisoft.platform.wechat.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author lai
 *
 */
@Data
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class GoodsDto {

    @ApiModelProperty(value = "商品图片")
    private String coverImg;
    @ApiModelProperty(value = "商品详情小程序连接")
    private String url;
    @ApiModelProperty(value = "商品价格")
    private String price;
    @ApiModelProperty(value = "商品名称")
    private String name;

}
