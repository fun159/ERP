package cn.weiyisoft.platform.domain.wf.dto;

import com.google.common.collect.Lists;
import com.google.gson.annotations.SerializedName;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WfPageInfo<T> {

    /**
     * code : 20000
     * totalElements : 4
     * last : false
     * first : true
     */

    private int code;
    private long totalElements;
    private int totalPages;
    private int number;
    private int size;
    private boolean last;
    private boolean first;
    //结果集
    @ApiModelProperty(value = "结果集", required = false)
    private List<T> content = Lists.newArrayList();


}
