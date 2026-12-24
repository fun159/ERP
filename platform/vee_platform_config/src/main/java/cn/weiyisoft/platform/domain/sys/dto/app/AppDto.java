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
public class AppDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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
        return  new AppDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param app
    * @return
    */
    public static AppDto convertFrom(App app) {

        AppDto appDto = new AppDtoConvert().reverse().convert(app);

        return appDto;

    }


    private static class AppDtoConvert extends  Converter<AppDto, App> {


        @Override
        protected App doForward(AppDto appDto) {
            App app = new App();
            BeanUtils.copyProperties(appDto, app);
            return app;
        }

        @Override
        protected AppDto doBackward(App app) {
            AppDto appDto = new AppDto();
            BeanUtils.copyProperties(app, appDto);
            return appDto;
        }
    }
}