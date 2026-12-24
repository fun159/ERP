package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentEditDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentQueryDto;
import cn.weiyisoft.platform.domain.tools.service.OssService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.entity.Attachment;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.sys.service.AttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-05-22
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/attachment")
@Api(value = "AttachmentController", tags = "AttachmentController", description = "附件模块")
public class AttachmentController {

    @Autowired
    private AttachmentService attachmentService;



    @AdminLog("查询附件")
    @GetMapping(value = "/attachmentList")
    @ApiOperation("查询附件")
    @RequiresPermissions(value = {"ADMIN", "ATTACHMENT_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<AttachmentDto>> attachmentList(
        @Validated PageParameter pageParameter,
        @Validated AttachmentQueryDto attachmentQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            attachmentQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }

        PageInfo<AttachmentDto> attachmentPageInfo = new PageInfo<>(this.attachmentService.list(attachmentQueryDto, pageParameter));
        return R.success(attachmentPageInfo);
    }

    @AdminLog("附件详情信息")
    @GetMapping(value = "/attachmentInfo")
    @ApiOperation("附件详情信息")
    @RequiresPermissions(value = {"ADMIN", "ATTACHMENT_SELECT"}, logical = Logical.OR)
    public Result<AttachmentDto> attachmentInfo(
            @ApiParam(name="id", value = "附件id", required = true, example = "1") @NotNull(message = "附件id不允许为空") @RequestParam Long id
    ) {
        AttachmentDto attachmentDto = this.attachmentService.attachmentInfo(id);
        return R.success(attachmentDto);
    }






    @AdminLog("批量删除附件")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除附件")
    @RequiresPermissions(value = {"ADMIN", "ATTACHMENT_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        attachmentService.deleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除附件")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除附件")
    @RequiresPermissions(value = {"ADMIN", "ATTACHMENT_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "附件id", required = true, example = "1") @NotNull(message = "附件id不允许为空") @RequestParam Long id){
        attachmentService.deleteById(id);
        return R.success();
    }
}