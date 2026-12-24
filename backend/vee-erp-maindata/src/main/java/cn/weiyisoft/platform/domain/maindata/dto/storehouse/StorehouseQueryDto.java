package cn.weiyisoft.platform.domain.maindata.dto.storehouse;

import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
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
* @date 2020-02-19
*/
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ApiModel
public class StorehouseQueryDto implements Serializable {


    @ApiModelProperty(value = "名称")
    private String name;
    @ApiModelProperty(value = "名称(精确搜索)")
    private String fullName;

    @ApiModelProperty(value = "负责人")
    private String handler;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "状态(0:禁用，1：启用)")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "是否老板级别（0：否，1：是）")
    private Integer isBoss;

    @ApiModelProperty(value = "当前用户id")
    private Long currentUserId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Storehouse convertTo() {
        return  new StorehouseQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param storehouse
    * @return
    */
    public static StorehouseQueryDto convertFrom(Storehouse storehouse) {

        StorehouseQueryDto storehouseQueryDto = new StorehouseQueryDtoConvert().reverse().convert(storehouse);

        return storehouseQueryDto;

    }


    private static class StorehouseQueryDtoConvert extends  Converter<StorehouseQueryDto, Storehouse> {


        @Override
        protected Storehouse doForward(StorehouseQueryDto storehouseQueryDto) {
            Storehouse storehouse = new Storehouse();
            BeanUtils.copyProperties(storehouseQueryDto, storehouse);
            return storehouse;
        }

        @Override
        protected StorehouseQueryDto doBackward(Storehouse storehouse) {
            StorehouseQueryDto storehouseQueryDto = new StorehouseQueryDto();
            BeanUtils.copyProperties(storehouse, storehouseQueryDto);
            return storehouseQueryDto;
        }
    }
}
