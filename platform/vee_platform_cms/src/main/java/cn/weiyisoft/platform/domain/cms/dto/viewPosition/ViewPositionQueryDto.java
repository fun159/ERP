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
public class ViewPositionQueryDto implements Serializable {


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

    @ApiModelProperty(value = "语言")
    private String lan;

    /**
    * 实体转dto
    *
    * @return
    */
    public ViewPosition convertTo() {
        return  new ViewPositionQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param viewPosition
    * @return
    */
    public static ViewPositionQueryDto convertFrom(ViewPosition viewPosition) {

        ViewPositionQueryDto viewPositionQueryDto = new ViewPositionQueryDtoConvert().reverse().convert(viewPosition);

        return viewPositionQueryDto;

    }


    private static class ViewPositionQueryDtoConvert extends  Converter<ViewPositionQueryDto, ViewPosition> {


        @Override
        protected ViewPosition doForward(ViewPositionQueryDto viewPositionQueryDto) {
            ViewPosition viewPosition = new ViewPosition();
            BeanUtils.copyProperties(viewPositionQueryDto, viewPosition);
            return viewPosition;
        }

        @Override
        protected ViewPositionQueryDto doBackward(ViewPosition viewPosition) {
            ViewPositionQueryDto viewPositionQueryDto = new ViewPositionQueryDto();
            BeanUtils.copyProperties(viewPosition, viewPositionQueryDto);
            return viewPositionQueryDto;
        }
    }
}