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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class BannerEditDto implements Serializable {
    @ApiModelProperty(value = "bannerid")
    private Long id;

    @NotBlank(message = "显示位置不允许为空")
    @ApiModelProperty(value = "显示位置", required = true)
    private String positionCode;

    @NotBlank(message = "banner名称不允许为空")
    @ApiModelProperty(value = "banner名称", required = true)
    private String name;

    @ApiModelProperty(value = "跳转连接")
    private String url;

    @ApiModelProperty(value = "图片")
    private String img;

    @NotNull(message = "排序不允许为空")
    @ApiModelProperty(value = "排序", required = true)
    private Integer sortBy;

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


    /**
    * 实体转dto
    *
    * @return
    */
    public Banner convertTo() {
        return  new BannerEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param banner
    * @return
    */
    public static BannerEditDto convertFrom(Banner banner) {

        BannerEditDto bannerEditDto = new BannerEditDtoConvert().reverse().convert(banner);

        return bannerEditDto;

    }


    private static class BannerEditDtoConvert extends  Converter<BannerEditDto, Banner> {


        @Override
        protected Banner doForward(BannerEditDto bannerEditDto) {
            Banner banner = new Banner();
            BeanUtils.copyProperties(bannerEditDto, banner);
            return banner;
        }

        @Override
        protected BannerEditDto doBackward(Banner banner) {
            BannerEditDto bannerEditDto = new BannerEditDto();
            BeanUtils.copyProperties(banner, bannerEditDto);
            return bannerEditDto;
        }
    }
}