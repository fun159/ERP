package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.SessionHolder;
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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;

/**
* @author lai
* @date 2020-05-22
*/
@Slf4j
@Validated
@RestController
@RequestMapping("api/attachment")
@Api(value = "AttachmentController", tags = "AttachmentController", description = "附件模块")
public class AttachmentController {

    @Autowired
    private AttachmentService attachmentService;



}