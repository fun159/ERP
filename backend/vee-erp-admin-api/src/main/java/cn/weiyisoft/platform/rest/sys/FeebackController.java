package cn.weiyisoft.platform.rest.sys;

import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.domain.sys.dto.FeebackDto;
import cn.weiyisoft.platform.domain.sys.entity.Feeback;
import cn.weiyisoft.platform.domain.sys.service.FeebackService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2019-11-06
*/
@Slf4j
@RestController
@RequestMapping("adminapi/feeback")
@Api(value = "FeebackController", tags = "FeebackController", description = "反馈吐槽模块")
public class FeebackController {

    @Autowired
    private FeebackService feebackService;

    @ApiOperation("我提交的反馈")
    @PostMapping(value = "/myFeeback")
    public Result<List<FeebackDto>> myFeeback(){
        List<FeebackDto> feebackDtoList = this.feebackService.findMyFeeback(AdminSessionHolder.getUserId());

        return R.success(feebackDtoList);
    }


    @ApiOperation("提交反馈")
    @PostMapping(value = "/submitFeeback")
    public Result<String> submitFeeback(@ApiParam(name="content", value = "内容", required = true) @NotBlank(message = "内容不允许为空") @RequestParam String content){


        Feeback feeback = new Feeback();
        feeback.setContent(content);
        feeback.setUserId(AdminSessionHolder.getUserId());
        feeback.setCreateTime(new Timestamp(System.currentTimeMillis()));
        this.feebackService.save(feeback);

        return R.success();

    }


}