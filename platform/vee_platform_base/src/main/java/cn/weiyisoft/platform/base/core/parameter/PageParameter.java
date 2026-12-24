package cn.weiyisoft.platform.base.core.parameter;

import cn.weiyisoft.platform.base.util.ParameterUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.Min;

@Data
@ApiModel(value = "PageParameter")
public class PageParameter {
    @Min(value = 1, message = "页数不能小于1")
    @ApiModelProperty(value = "页数，以1开始，默认是1", example = "1")
    private Integer page = 1;


    @Range(min = 1, max = 9999, message = "每页条数需要在1到9999之间")
    @ApiModelProperty(value = "每页条数，不能超过1000，默认是10", example = "10")
    private Integer size = 10;


    @ApiModelProperty(value = "排序", example = "t.id desc")
    private String sort = " t.id desc ";

    public PageParameter(@Min(value = 1, message = "页数不能小于1") Integer page, @Range(min = 1, max = 9999, message = "每页条数需要在1到9999之间") Integer size, String sort) {
        this.page = page !=null ? page : ParameterUtil.defaultPage;
        this.size = size !=null ? size: ParameterUtil.defaultSize;
        this.sort = sort;
    }

    public PageParameter() {
        sort = "";
    }





    public static PageParameter defaultPage() {
        return new PageParameter(1, 10, "id desc");
    }
}
