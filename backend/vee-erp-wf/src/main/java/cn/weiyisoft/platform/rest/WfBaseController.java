package cn.weiyisoft.platform.rest;

import cn.weiyisoft.platform.base.core.result.Page;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.wf.dto.WfPageInfo;
import cn.weiyisoft.platform.domain.wf.dto.formDef.FormDefDto;
import org.springframework.beans.BeanUtils;

public class WfBaseController {

    public <T> Result<Page<T>> convertPageResult(Result<WfPageInfo<T>> wfPageInfoResult) {
        Result<Page<T>> pageResult = new Result<>();
        BeanUtils.copyProperties(wfPageInfoResult, pageResult);

        WfPageInfo<T> data = wfPageInfoResult.getData();

        Page<T> formDefDtoPage = new Page<>();
        formDefDtoPage.setHasNextPage(!data.isLast());
        formDefDtoPage.setList(data.getContent());
        formDefDtoPage.setHasPreviousPage(!data.isFirst());
        formDefDtoPage.setPageNum(data.getNumber()+1);
        formDefDtoPage.setPages(data.getTotalPages());
        formDefDtoPage.setPageSize(data.getSize());
//        formDefDtoPage.setPrePage();
//        formDefDtoPage.setSize();
        formDefDtoPage.setTotal(data.getTotalElements());
        pageResult.setData(formDefDtoPage);

        return pageResult;
    }
}
