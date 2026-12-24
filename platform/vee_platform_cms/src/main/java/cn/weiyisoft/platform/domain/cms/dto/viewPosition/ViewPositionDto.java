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


/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ViewPositionDto implements Serializable {

    @ApiModelProperty(value = "显示位置id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "类型（0：banner，1：文章）")
    private Integer type;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "租户名")
    private String  tenantName;

    @ApiModelProperty(value = "语言")
    private String lan;

    /**
    * 实体转dto
    *
    * @return
    */
    public ViewPosition convertTo() {
        return  new ViewPositionDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param viewPosition
    * @return
    */
    public static ViewPositionDto convertFrom(ViewPosition viewPosition) {

        ViewPositionDto viewPositionDto = new ViewPositionDtoConvert().reverse().convert(viewPosition);

        return viewPositionDto;

    }


    private static class ViewPositionDtoConvert extends  Converter<ViewPositionDto, ViewPosition> {


        @Override
        protected ViewPosition doForward(ViewPositionDto viewPositionDto) {
            ViewPosition viewPosition = new ViewPosition();
            BeanUtils.copyProperties(viewPositionDto, viewPosition);
            return viewPosition;
        }

        @Override
        protected ViewPositionDto doBackward(ViewPosition viewPosition) {
            ViewPositionDto viewPositionDto = new ViewPositionDto();
            BeanUtils.copyProperties(viewPosition, viewPositionDto);
            return viewPositionDto;
        }
    }
}