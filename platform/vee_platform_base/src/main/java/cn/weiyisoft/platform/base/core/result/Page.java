package cn.weiyisoft.platform.base.core.result;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * Created by LAI on 2017/9/17.
 */
@Data
public class Page<T> implements Serializable {
    //当前页
    @ApiModelProperty(value = "当前页", required = false)
    private int pageNum;
    //每页的数量
    @ApiModelProperty(value = "每页的数量", required = false)
    private int pageSize;
    //当前页的数量
    @ApiModelProperty(value = "当前页的数量", required = false)
    private int size;
    //总记录数
    @ApiModelProperty(value = "总记录数", required = false)
    private long total;
    //总页数
    @ApiModelProperty(value = "总页数", required = false)
    private int pages;
    //结果集
    @ApiModelProperty(value = "结果集", required = false)
    private List<T> list = Lists.newArrayList();
    //前一页
    @ApiModelProperty(value = "前一页", required = false)
    private int prePage;
    //下一页
    @ApiModelProperty(value = "下一页", required = false)
    private int nextPage;
    //是否有前一页
    @ApiModelProperty(value = "是否有前一页", required = false)
    private boolean hasPreviousPage = false;
    //是否有下一页
    @ApiModelProperty(value = "是否有下一页", required = false)
    private boolean hasNextPage = false;



}
