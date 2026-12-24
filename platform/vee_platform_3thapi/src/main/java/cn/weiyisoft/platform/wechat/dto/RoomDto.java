package cn.weiyisoft.platform.wechat.dto;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.sql.Timestamp;
import java.util.List;

/**
 * @author lai
 *
 */
@Data
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {
    @ApiModelProperty(value = "直播房间名")
    private String name;

    @ApiModelProperty(value = "直播房间id")
    private Integer roomid;
    @ApiModelProperty(value = "直播间背景墙")
    private String coverImg;
    @ApiModelProperty(value = "分享卡片封面")
    private String shareImg;
    @ApiModelProperty(value = "live_status 直播状态 101: 直播中, 102: 未开始, 103: 已结束, 104: 禁播, 105: 暂停中, 106: 异常, 107: 已过期")
    private Integer liveStatus;
    @ApiModelProperty(value = " 直播计划开始时间(毫秒数)")
    private Long startTime;
    @ApiModelProperty(value = "直播计划结束时间(毫秒数)")
    private Long endTime;

    @ApiModelProperty(value = " 直播计划开始时间")
    private Timestamp getStartTimeStr() {
        return new Timestamp(startTime);
    }

    @ApiModelProperty(value = "直播计划结束时间")
    private Timestamp getEndTimeStr() {
        return new Timestamp(endTime);
    }

    @ApiModelProperty(value = "主播名")
    private String anchorName;
    @ApiModelProperty(value = "主播图片")
    private String anchorImg;
    @ApiModelProperty(value = "商品列表")
    private List<GoodsDto> goodsList = Lists.newArrayList();



}
