package cn.weiyisoft.platform.domain.sys.dto.dept;

import cn.weiyisoft.platform.domain.sys.entity.Dept;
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
* @date 2020-02-17
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel
public class DeptQueryDto implements Serializable {


    @ApiModelProperty(value = "部门编码")
    private String code;

    @ApiModelProperty(value = "父部门id")
    private Long pid;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "层级")
    private Integer level;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "是否删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "查询开始时间")
    private Timestamp startTime;

    @ApiModelProperty(value = "查询结束时间")
    private Timestamp endTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Dept convertTo() {
        return  new DeptQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param dept
    * @return
    */
    public static DeptQueryDto convertFrom(Dept dept) {

        DeptQueryDto deptQueryDto = new DeptQueryDtoConvert().reverse().convert(dept);

        return deptQueryDto;

    }


    private static class DeptQueryDtoConvert extends  Converter<DeptQueryDto, Dept> {


        @Override
        protected Dept doForward(DeptQueryDto deptQueryDto) {
            Dept dept = new Dept();
            BeanUtils.copyProperties(deptQueryDto, dept);
            return dept;
        }

        @Override
        protected DeptQueryDto doBackward(Dept dept) {
            DeptQueryDto deptQueryDto = new DeptQueryDto();
            BeanUtils.copyProperties(dept, deptQueryDto);
            return deptQueryDto;
        }
    }
}