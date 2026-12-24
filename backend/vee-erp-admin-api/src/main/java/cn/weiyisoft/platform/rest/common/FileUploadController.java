package cn.weiyisoft.platform.rest.common;

import cn.weiyisoft.platform.base.core.dto.FileInfoDto;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.Image2Binary;
import cn.weiyisoft.platform.domain.tools.service.OssService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.File;

@Slf4j
@RestController
@RequestMapping("adminapi/sys/upload")
@Api(value = "FileUploadController", tags = "FileUploadController", description = "文件上传模块")
public class FileUploadController {

    @Autowired
    private OssService ossService;


    /**
     * 上传图片
     * @param file
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/upload")
    @ApiOperation("上传图片")
    public Result<String> upload(@ApiParam(name="file", value = "file", required = true) @NotNull(message = "请上传文件") @RequestParam MultipartFile file){
        try {
            String url = ossService.upload(file);
            return R.success(url);
        } catch (Exception e) {
            throw new BusException("上传失败");
        }

    }


    @ApiOperation("上传文件(base64格式)")
    @PostMapping("/uploadBase64")
    public Result<String> uploadBase64(
            @ApiParam(name = "base64File", value = "文件内容(文件的base64编码)", required = true) @NotBlank(message = "文件内容不能为空")
            @RequestBody  String base64File) {


        String url = ossService.uploadBase64(base64File);

        return R.success(url);
    }
}
