package cn.weiyisoft.platform.domain.cms.dto.viewPosition;

import cn.weiyisoft.platform.domain.cms.entity.ViewPosition;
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
public class ViewPositionEditDto implements Serializable {
    @ApiModelProperty(value = "显示位置id")
    private Long id;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @NotBlank(message = "编码不允许为空")
    @ApiModelProperty(value = "编码")
    private String code;

    @NotNull(message = "类型不允许为空")
    @ApiModelProperty(value = "类型（0：banner，1：文章）")
    private Integer type;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "语言")
    private String lan;

    @NotNull(message = "商户id不允许为空")
    @ApiModelProperty(value = "商户id")
    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public ViewPosition convertTo() {
        return  new ViewPositionEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param viewPosition
    * @return
    */
    public static ViewPositionEditDto convertFrom(ViewPosition viewPosition) {

        ViewPositionEditDto viewPositionEditDto = new ViewPositionEditDtoConvert().reverse().convert(viewPosition);

        return viewPositionEditDto;

    }


    private static class ViewPositionEditDtoConvert extends  Converter<ViewPositionEditDto, ViewPosition> {


        @Override
        protected ViewPosition doForward(ViewPositionEditDto viewPositionEditDto) {
            ViewPosition viewPosition = new ViewPosition();
            BeanUtils.copyProperties(viewPositionEditDto, viewPosition);
            return viewPosition;
        }

        @Override
        protected ViewPositionEditDto doBackward(ViewPosition viewPosition) {
            ViewPositionEditDto viewPositionEditDto = new ViewPositionEditDto();
            BeanUtils.copyProperties(viewPosition, viewPositionEditDto);
            return viewPositionEditDto;
        }
    }
}