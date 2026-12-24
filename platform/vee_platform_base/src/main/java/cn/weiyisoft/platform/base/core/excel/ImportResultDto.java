package cn.weiyisoft.platform.base.core.excel;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class ImportResultDto<T> {
    @ApiModelProperty(value = "成功列表")
    List<T> success = Lists.newArrayList();

    @ApiModelProperty(value = "失败列表")
    List<T> error = Lists.newArrayList();
}
