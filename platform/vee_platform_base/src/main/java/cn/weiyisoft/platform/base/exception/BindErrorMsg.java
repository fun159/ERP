package cn.weiyisoft.platform.base.exception;

import lombok.Data;

/**
 * Created by LAI on 2017/9/29.
 */
@Data
public class BindErrorMsg {
    private String field;
    private String defaultMessage;
}

