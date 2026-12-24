package cn.weiyisoft.platform.domain.cms.dto.banner;

import cn.weiyisoft.platform.domain.cms.entity.Banner;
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

import javax.persistence.Column;


/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class BannerDto implements Serializable {

    @ApiModelProperty(value = "bannerid")
    private Long id;
    @ApiModelProperty(value = "商户id")
    private Long tenantId;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;

    @ApiModelProperty(value = "位置")
    private String positionName;

    @ApiModelProperty(value = "banner名称")
    private String name;

    @ApiModelProperty(value = "跳转连接")
    private String url;

    @ApiModelProperty(value = "图片")
    private String img;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "修改时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "是否删除")
    private String isDeleted;

    @ApiModelProperty(value = "备注")
    private String remarks;

    @ApiModelProperty(value = "语言")
    private String lan;


    @ApiModelProperty(value = "媒体类型(img,video,audio)")
    private String mediaType;


    @ApiModelProperty(value = "视频展示图片")
    private String videoPreviewImg;


    @ApiModelProperty(value = "商户名称")
    private String tenantName;

    /**
    * 实体转dto
    *
    * @return
    */
    public Banner convertTo() {
        return  new BannerDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param banner
    * @return
    */
    public static BannerDto convertFrom(Banner banner) {

        BannerDto bannerDto = new BannerDtoConvert().reverse().convert(banner);

        return bannerDto;

    }


    private static class BannerDtoConvert extends  Converter<BannerDto, Banner> {


        @Override
        protected Banner doForward(BannerDto bannerDto) {
            Banner banner = new Banner();
            BeanUtils.copyProperties(bannerDto, banner);
            return banner;
        }

        @Override
        protected BannerDto doBackward(Banner banner) {
            BannerDto bannerDto = new BannerDto();
            BeanUtils.copyProperties(banner, bannerDto);
            return bannerDto;
        }
    }
}