package cn.weiyisoft.platform.rest.contract;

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
import cn.weiyisoft.platform.domain.contract.dto.contractRent.ContractRentDto;
import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.contract.service.ContractRentService;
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
@RequestMapping("api/contractRent")
@Api(value = "ContractRentController", tags = "ContractRentController", description = "租金管理模块")
public class ContractRentController {

    @Autowired
    private ContractRentService contractRentService;



}