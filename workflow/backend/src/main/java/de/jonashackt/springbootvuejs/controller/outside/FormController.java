package de.jonashackt.springbootvuejs.controller.outside;


import com.google.gson.Gson;
import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormBean;
import de.jonashackt.springbootvuejs.service.CustomFormService;
import de.jonashackt.springbootvuejs.utils.QueryUtils;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController()
@RequestMapping("/api/forms")
public class FormController {
    @Autowired
    private CustomFormService customFormService;


    @GetMapping(path = "/list/{tenantId}")
    @ApiOperation("查询表单")
    public R<Page> queryForms(@PathVariable long tenantId,
                              @RequestParam(required = false) String name,
                              @RequestParam(required = false) String description,
                              @RequestParam(required = false, defaultValue = "0") int page,
                              @RequestParam(required = false, defaultValue = "10") int limit
    ) {
        R<Page> pageR = customFormService.queryForm(tenantId, name, description, QueryUtils.buildPageable(page, limit));

        log.info(">>>>>{}", new Gson().toJson(pageR));
        return pageR;
    }

    @DeleteMapping(path = "/{formId}")
    @ApiOperation("删除表单")
    public R<String> delete(@PathVariable Long formId) {
        return customFormService.deleteForm(formId);
    }

    @DeleteMapping(path = "/batchDelete")
    @ApiOperation("批量删除表单")
    public R<String> batchDelete(@RequestBody Long[] formIds) {
        return customFormService.deleteForm(formIds);
    }

    @GetMapping(path = "/{formId}")
    @ApiOperation("获取表单元数据")
    public R<FormBean> get(@PathVariable Long formId) {
        return customFormService.getForm(formId);
    }

    @PostMapping(path = "/create")
    @ApiOperation("保存表单")
    public R<FormBean> create(@RequestBody FormBean formBean) {
        return customFormService.saveForm(formBean);
    }
}
