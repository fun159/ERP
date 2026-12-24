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

/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class BannerQueryDto implements Serializable {


    @ApiModelProperty(value = "商户id")
    private Long tenantId;

    @ApiModelProperty(value = "显示位置")
    private String positionCode;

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

    /**
    * 实体转dto
    *
    * @return
    */
    public Banner convertTo() {
        return  new BannerQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param banner
    * @return
    */
    public static BannerQueryDto convertFrom(Banner banner) {

        BannerQueryDto bannerQueryDto = new BannerQueryDtoConvert().reverse().convert(banner);

        return bannerQueryDto;

    }


    private static class BannerQueryDtoConvert extends  Converter<BannerQueryDto, Banner> {


        @Override
        protected Banner doForward(BannerQueryDto bannerQueryDto) {
            Banner banner = new Banner();
            BeanUtils.copyProperties(bannerQueryDto, banner);
            return banner;
        }

        @Override
        protected BannerQueryDto doBackward(Banner banner) {
            BannerQueryDto bannerQueryDto = new BannerQueryDto();
            BeanUtils.copyProperties(banner, bannerQueryDto);
            return bannerQueryDto;
        }
    }
}