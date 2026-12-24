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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-25
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AppEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "应用名称不允许为空")
    @ApiModelProperty(value = "应用名称, required = true")
    private String name;

    @NotBlank(message = "应用编码不允许为空")
    @ApiModelProperty(value = "应用编码, required = true")
    private String appCode;

    @NotBlank(message = "私钥不允许为空")
    @ApiModelProperty(value = "私钥, required = true")
    private String secret;

    @ApiModelProperty(value = "状态   0：禁用   1：启用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public App convertTo() {
        return  new AppEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param app
    * @return
    */
    public static AppEditDto convertFrom(App app) {

        AppEditDto appEditDto = new AppEditDtoConvert().reverse().convert(app);

        return appEditDto;

    }


    private static class AppEditDtoConvert extends  Converter<AppEditDto, App> {


        @Override
        protected App doForward(AppEditDto appEditDto) {
            App app = new App();
            BeanUtils.copyProperties(appEditDto, app);
            return app;
        }

        @Override
        protected AppEditDto doBackward(App app) {
            AppEditDto appEditDto = new AppEditDto();
            BeanUtils.copyProperties(app, appEditDto);
            return appEditDto;
        }
    }
}