package cn.weiyisoft.platform.domain.sys.dto;

import lombok.Data;

@Data
public class ResetPassDto {

    private String newPassword;
    private String oldPassword;
}
