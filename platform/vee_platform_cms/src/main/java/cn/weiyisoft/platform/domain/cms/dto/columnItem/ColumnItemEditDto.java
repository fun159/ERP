package cn.weiyisoft.platform.domain.cms.dto.columnItem;

import cn.weiyisoft.platform.domain.cms.entity.ColumnItem;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;


/**
* @author lai
* @date 2020-03-07
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ColumnItemEditDto implements Serializable {

    @ApiModelProperty(value = "文章id")
    private Long id;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "栏目名")
    private String name;



    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "修改时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "是否删除")
    private String isDeleted;

    @ApiModelProperty(value = "语言")
    private String lan;


    @ApiModelProperty(value = "是否推荐")
    private Integer isRecommend;


    @ApiModelProperty(value = "状态（0：草稿, 1：正式）")
    private Integer status;

    @ApiModelProperty(value = "是否允许用户推送（0：不允许, 1：允许）")
    private Integer isUserPush;


    @ApiModelProperty(value = "备注")
    private String remark;
    

    /**
    * 实体转dto
    *
    * @return
    */
    public ColumnItem convertTo() {
        return  new ColumnItemEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param columnItem
    * @return
    */
    public static ColumnItemEditDto convertFrom(ColumnItem columnItem) {

        ColumnItemEditDto columnItemEditDto = new ColumnItemEditDtoConvert().reverse().convert(columnItem);

        return columnItemEditDto;

    }


    private static class ColumnItemEditDtoConvert extends  Converter<ColumnItemEditDto, ColumnItem> {


        @Override
        protected ColumnItem doForward(ColumnItemEditDto columnItemEditDto) {
            ColumnItem columnItem = new ColumnItem();
            BeanUtils.copyProperties(columnItemEditDto, columnItem);
            return columnItem;
        }

        @Override
        protected ColumnItemEditDto doBackward(ColumnItem columnItem) {
            ColumnItemEditDto columnItemEditDto = new ColumnItemEditDto();
            BeanUtils.copyProperties(columnItem, columnItemEditDto);
            return columnItemEditDto;
        }
    }
}