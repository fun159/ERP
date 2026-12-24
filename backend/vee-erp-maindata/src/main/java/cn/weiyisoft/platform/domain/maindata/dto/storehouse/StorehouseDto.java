package cn.weiyisoft.platform.domain.maindata.dto.storehouse;

import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2020-02-19
*/
@Data
@ApiModel
public class StorehouseDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private String name;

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

    @ApiModelProperty(value = "绑定人员")
    private List<Long> storehouseUserList;

    /**
    * 实体转dto
    *
    * @return
    */
    public Storehouse convertTo() {
        return  new StorehouseDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param storehouse
    * @return
    */
    public static StorehouseDto convertFrom(Storehouse storehouse) {

        StorehouseDto storehouseDto = new StorehouseDtoConvert().reverse().convert(storehouse);

        return storehouseDto;

    }


    private static class StorehouseDtoConvert extends  Converter<StorehouseDto, Storehouse> {


        @Override
        protected Storehouse doForward(StorehouseDto storehouseDto) {
            Storehouse storehouse = new Storehouse();
            BeanUtils.copyProperties(storehouseDto, storehouse);
            return storehouse;
        }

        @Override
        protected StorehouseDto doBackward(Storehouse storehouse) {
            StorehouseDto storehouseDto = new StorehouseDto();
            BeanUtils.copyProperties(storehouse, storehouseDto);
            return storehouseDto;
        }
    }
}
