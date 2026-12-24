package cn.weiyisoft.platform.domain.sys.dto.dept;

import cn.weiyisoft.platform.domain.sys.entity.Dept;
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
* @date 2020-02-17
*/
@Data
@ApiModel
public class DeptDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    @ApiModelProperty(value = "子部分列表")
    private List<DeptDto> children;

    @ApiModelProperty(value = "label（用于树结构显示）")
    public String getLabel() {
        return name;
    }

    /**
    * 实体转dto
    *
    * @return
    */
    public Dept convertTo() {
        return  new DeptDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param dept
    * @return
    */
    public static DeptDto convertFrom(Dept dept) {

        DeptDto deptDto = new DeptDtoConvert().reverse().convert(dept);

        return deptDto;

    }


    private static class DeptDtoConvert extends  Converter<DeptDto, Dept> {


        @Override
        protected Dept doForward(DeptDto deptDto) {
            Dept dept = new Dept();
            BeanUtils.copyProperties(deptDto, dept);
            return dept;
        }

        @Override
        protected DeptDto doBackward(Dept dept) {
            DeptDto deptDto = new DeptDto();
            BeanUtils.copyProperties(dept, deptDto);
            return deptDto;
        }
    }
}