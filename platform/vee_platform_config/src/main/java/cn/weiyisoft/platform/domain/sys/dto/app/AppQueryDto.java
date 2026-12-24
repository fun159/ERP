package cn.weiyisoft.platform.domain.sys.dto.app;

import cn.weiyisoft.platform.domain.sys.entity.App;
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
* @date 2020-02-25
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AppQueryDto implements Serializable {


    @ApiModelProperty(value = "应用名称")
    private String name;

    @ApiModelProperty(value = "应用编码")
    private String appCode;

    @ApiModelProperty(value = "私钥")
    private String secret;

    @ApiModelProperty(value = "状态   0：禁用   1：启用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    /**
    * 实体转dto
    *
    * @return
    */
    public App convertTo() {
        return  new AppQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param app
    * @return
    */
    public static AppQueryDto convertFrom(App app) {

        AppQueryDto appQueryDto = new AppQueryDtoConvert().reverse().convert(app);

        return appQueryDto;

    }


    private static class AppQueryDtoConvert extends  Converter<AppQueryDto, App> {


        @Override
        protected App doForward(AppQueryDto appQueryDto) {
            App app = new App();
            BeanUtils.copyProperties(appQueryDto, app);
            return app;
        }

        @Override
        protected AppQueryDto doBackward(App app) {
            AppQueryDto appQueryDto = new AppQueryDto();
            BeanUtils.copyProperties(app, appQueryDto);
            return appQueryDto;
        }
    }
}