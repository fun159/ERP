package cn.weiyisoft.platform.rest.common;


import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.exception.BusException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/common")
@Api(value = "CommonController", tags = "CommonController", description = "通用模块")
public class CommonController {


    @IgnoreAuth
    @PostMapping(value = "/downloadTemplate")
    @ApiOperation("下载EXCEL模板")
    public void downloadTemplate(@ApiParam(name = "templateName", value = "模板名称", required = true) @NotBlank(message = "模板名称不允许为空") @RequestParam String templateName,
                                 HttpServletResponse response) {

        response.setContentType("application/force-download");// 设置强制下载不打开
        response.addHeader("Content-Disposition", "attachment;fileName=" + templateName);// 设置文件名

        ServletOutputStream out = null;
        InputStream in = null;
        try {
            in = this.getClass().getClassLoader().getResourceAsStream(String.join("", "excel/template/", templateName));
            out = response.getOutputStream();
            IOUtils.copy(in, out);
            out.flush();
        } catch (Exception e) {
            log.error("导出模板失败", e);
            throw new BusException("导出模板失败");
        } finally {
            if (Objects.nonNull(out)) {
                try {
                    out.close();
                } catch (IOException e) {
                    log.error("关闭流失败", e);
                }
            }
            if (Objects.nonNull(in)) {
                try {
                    in.close();
                } catch (IOException e) {
                    log.error("关闭输入流失败", e);
                }
            }

        }

    }


}
