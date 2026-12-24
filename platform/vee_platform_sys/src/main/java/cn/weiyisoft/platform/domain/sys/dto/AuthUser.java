package cn.weiyisoft.platform.domain.sys.dto;

import com.google.common.collect.Maps;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

@Data
@ApiModel
public class AuthUser {


    @ApiModelProperty(value = "token")
    private String token;

    @ApiModelProperty(value = "用户")
    private AuthUserDto user;






}


