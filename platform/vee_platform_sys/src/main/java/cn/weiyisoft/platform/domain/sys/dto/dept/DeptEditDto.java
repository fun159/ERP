package cn.weiyisoft.platform.domain.sys.dto.dept;

import cn.weiyisoft.platform.domain.sys.entity.Dept;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class DeptEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "部门编码")
    private String code;

    @NotNull(message = "请选择父部门")
    @ApiModelProperty(value = "父部门id")
    private Long pid;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "层级")
    private Integer level;

    @NotNull(message = "排序不允许为空")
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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public Dept convertTo() {
        return  new DeptEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param dept
    * @return
    */
    public static DeptEditDto convertFrom(Dept dept) {

        DeptEditDto deptEditDto = new DeptEditDtoConvert().reverse().convert(dept);

        return deptEditDto;

    }


    private static class DeptEditDtoConvert extends  Converter<DeptEditDto, Dept> {


        @Override
        protected Dept doForward(DeptEditDto deptEditDto) {
            Dept dept = new Dept();
            BeanUtils.copyProperties(deptEditDto, dept);
            return dept;
        }

        @Override
        protected DeptEditDto doBackward(Dept dept) {
            DeptEditDto deptEditDto = new DeptEditDto();
            BeanUtils.copyProperties(dept, deptEditDto);
            return deptEditDto;
        }
    }
}