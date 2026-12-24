package de.jonashackt.springbootvuejs.controller.outside;


import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormData;
import de.jonashackt.springbootvuejs.service.CustomFormDataService;
import de.jonashackt.springbootvuejs.utils.QueryUtils;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController()
@RequestMapping("/api/form/data")
public class FormDataController {
    @Autowired
    private CustomFormDataService customFormDataService;

    @GetMapping(path = "/list/{tenantId}/{formId}")
    @ApiOperation("查询表单实例")
    public R<Page> queryForms(@PathVariable long tenantId,
                              @PathVariable long formId,
                              @RequestParam(required = false, defaultValue = "0") int page,
                              @RequestParam(required = false, defaultValue = "10") int limit
    ) {
        return customFormDataService.queryForm(tenantId, formId, QueryUtils.buildPageable(page, limit));
    }

    @PostMapping(path = "/list/filter/{tenantId}/{formId}")
    @ApiOperation("过滤查询表单实例")
    public R<Page> queryFormsWithFilter(@PathVariable long tenantId,
                                        @PathVariable long formId,
                                        @RequestParam(required = false, defaultValue = "0") int page,
                                        @RequestParam(required = false, defaultValue = "10") int limit,
                                        @RequestBody Map<String, String> filters
    ) {
        return customFormDataService.queryForm(tenantId, formId, filters, QueryUtils.buildPageable(page, limit));
    }

    @DeleteMapping(path = "/{formDataId}")
    @ApiOperation("删除表单实例")
    public R<String> delete(@PathVariable Long formDataId) {
        return customFormDataService.deleteFormData(formDataId);
    }

    @DeleteMapping(path = "/batchDelete")
    @ApiOperation("批量删除表单实例")
    public R<String> batchDelete(@RequestBody Long[] formDataIds) {
        return customFormDataService.deleteFormData(formDataIds);
    }

    @GetMapping(path = "/{formDataId}")
    @ApiOperation("获取表单实例")
    public R<FormData> get(@PathVariable Long formDataId) {
        return customFormDataService.getFormData(formDataId);
    }

    @PostMapping(path = "/create")
    @ApiOperation("保存表单实例")
    public R<FormData> create(@RequestBody FormData formData) {
        return customFormDataService.saveFormData(formData);
    }
}
